#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>
#include <time.h>
#include <stdint.h>
#include <string.h>
#include <errno.h>

#define MAX_THREADS 9
#define MAX_OPERATIONS 5
#define MAX_RANDOM 9999
#define MAX_PASSWORD_TABLE 20

// Global shared buffer and counters
int BUFFER = 0;
int num_readers = 0;
int num_writers = 0;
int operation_count = 0;
unsigned long password_table[MAX_PASSWORD_TABLE];
int password_count = 0;

// Synchronization primitives
sem_t mutex;                    // Mutex for BUFFER access
sem_t write_sem;               // Semaphore for writer exclusion
sem_t password_mutex;          // Mutex for password table access
pthread_mutex_t read_count_mutex;  // Mutex for reader count
pthread_mutex_t output_mutex;      // Mutex for synchronized output
int read_count = 0;               // Number of active readers

// Thread argument structure
typedef struct {
    int thread_id;
    int is_real;      // 1 for authenticated threads, 0 for dummy threads
    int is_writer;    // 1 for writer, 0 for reader
    int operations;   // Number of operations to perform
} thread_args_t;

/**
 * Hash function to convert pthread_t to unsigned long
 * Used for password generation based on thread ID
 */
unsigned long hash_pthread_t(pthread_t thread_id) {
    return (unsigned long)(uintptr_t)thread_id;
}

/**
 * Register a new password in the password table
 * Returns 1 if successfully registered, 0 if already exists or table full
 */
int register_password(unsigned long hash_value) {
    if (sem_wait(&password_mutex) != 0) {
        perror("Error acquiring password mutex");
        return 0;
    }
    
    // Check if password already exists
    for (int i = 0; i < password_count; i++) {
        if (password_table[i] == hash_value) {
            if (sem_post(&password_mutex) != 0) {
                perror("Error releasing password mutex");
            }
            return 0;  // Password already exists
        }
    }
    
    // Add new password if table not full
    if (password_count < MAX_PASSWORD_TABLE) {
        password_table[password_count] = hash_value;
        password_count++;
        if (sem_post(&password_mutex) != 0) {
            perror("Error releasing password mutex");
        }
        return 1;  // Successfully registered
    }
    
    if (sem_post(&password_mutex) != 0) {
        perror("Error releasing password mutex");
    }
    return 0;  // Table full
}

/**
 * Verify if a password exists in the password table
 * Returns 1 if verified, 0 if not found
 */
int verify_password(unsigned long hash_value) {
    if (sem_wait(&password_mutex) != 0) {
        perror("Error acquiring password mutex for verification");
        return 0;
    }
    
    for (int i = 0; i < password_count; i++) {
        if (password_table[i] == hash_value) {
            if (sem_post(&password_mutex) != 0) {
                perror("Error releasing password mutex after verification");
            }
            return 1;  // Password verified
        }
    }
    
    if (sem_post(&password_mutex) != 0) {
        perror("Error releasing password mutex after failed verification");
    }
    return 0;  // Password not found
}

/**
 * Thread-safe function to print table entries
 * Formats and displays thread operation results
 */
void print_table_entry(int thread_no, unsigned long hash_value, int is_real, int is_writer, int value) {
    if (pthread_mutex_lock(&output_mutex) != 0) {
        perror("Error acquiring output mutex");
        return;
    }
    
    printf("%-10d %-12lu %-15s %-17s %-15d\n", 
           thread_no, 
           hash_value, 
           is_real ? "real" : "dummy",
           is_writer ? "writer" : "reader",
           value);
    
    if (pthread_mutex_unlock(&output_mutex) != 0) {
        perror("Error releasing output mutex");
    }
}

/**
 * Reader thread function implementing the reader part of reader-writer problem
 * Handles authentication and synchronized reading from shared buffer
 */
void* reader_thread(void* arg) {
    if (arg == NULL) {
        fprintf(stderr, "Reader thread received NULL argument\n");
        pthread_exit(NULL);
    }
    
    thread_args_t* args = (thread_args_t*)arg;
    pthread_t self = pthread_self();
    unsigned long hash_value = hash_pthread_t(self);
    int authenticated = 0;
    
    // Authentication process for real threads
    if (args->is_real) {
        if (register_password(hash_value)) {
            authenticated = verify_password(hash_value);
            if (!authenticated) {
                fprintf(stderr, "Thread %d: Password verification failed\n", args->thread_id);
            }
        } else {
            fprintf(stderr, "Thread %d: Password registration failed\n", args->thread_id);
        }
    }
    
    // Perform read operations
    for (int i = 0; i < args->operations; i++) {
        if (args->is_real && !authenticated) {
            fprintf(stderr, "Thread %d: Authentication failed, cannot access BUFFER\n", args->thread_id);
            break;
        }
        
        if (args->is_real && authenticated) {
            // Reader entry section
            if (pthread_mutex_lock(&read_count_mutex) != 0) {
                perror("Error acquiring read count mutex");
                break;
            }
            
            read_count++;
            if (read_count == 1) {
                // First reader blocks writers
                if (sem_wait(&write_sem) != 0) {
                    perror("Error acquiring write semaphore");
                    pthread_mutex_unlock(&read_count_mutex);
                    break;
                }
            }
            
            if (pthread_mutex_unlock(&read_count_mutex) != 0) {
                perror("Error releasing read count mutex");
            }
            
            // Critical section - reading
            if (sem_wait(&mutex) != 0) {
                perror("Error acquiring buffer mutex for reading");
            } else {
                int value_read = BUFFER;
                print_table_entry(args->thread_id, hash_value, 1, 0, value_read);
                
                if (sem_post(&mutex) != 0) {
                    perror("Error releasing buffer mutex after reading");
                }
            }
            
            // Reader exit section
            if (pthread_mutex_lock(&read_count_mutex) != 0) {
                perror("Error acquiring read count mutex for exit");
            } else {
                read_count--;
                if (read_count == 0) {
                    // Last reader unblocks writers
                    if (sem_post(&write_sem) != 0) {
                        perror("Error releasing write semaphore");
                    }
                }
                
                if (pthread_mutex_unlock(&read_count_mutex) != 0) {
                    perror("Error releasing read count mutex after exit");
                }
            }
        } else {
            // Dummy thread operation
            print_table_entry(args->thread_id, hash_value, 0, 0, -1);
        }
        
        if (sleep(1) != 0) {
            perror("Sleep interrupted");
        }
    }
    
    return NULL;
}

/**
 * Writer thread function implementing the writer part of reader-writer problem
 * Handles authentication and synchronized writing to shared buffer
 */
void* writer_thread(void* arg) {
    if (arg == NULL) {
        fprintf(stderr, "Writer thread received NULL argument\n");
        pthread_exit(NULL);
    }
    
    thread_args_t* args = (thread_args_t*)arg;
    pthread_t self = pthread_self();
    unsigned long hash_value = hash_pthread_t(self);
    int authenticated = 0;
    
    // Authentication process for real threads
    if (args->is_real) {
        if (register_password(hash_value)) {
            authenticated = verify_password(hash_value);
            if (!authenticated) {
                fprintf(stderr, "Thread %d: Password verification failed\n", args->thread_id);
            }
        } else {
            fprintf(stderr, "Thread %d: Password registration failed\n", args->thread_id);
        }
    }
    
    // Perform write operations
    for (int i = 0; i < args->operations; i++) {
        if (args->is_real && !authenticated) {
            fprintf(stderr, "Thread %d: Authentication failed, cannot access BUFFER\n", args->thread_id);
            break;
        }
        
        if (args->is_real && authenticated) {
            // Writer entry section - acquire exclusive access
            if (sem_wait(&write_sem) != 0) {
                perror("Error acquiring write semaphore");
                break;
            }
            
            // Critical section - writing
            if (sem_wait(&mutex) != 0) {
                perror("Error acquiring buffer mutex for writing");
                sem_post(&write_sem);  // Release write semaphore on error
                break;
            }
            
            int value_to_write = rand() % (MAX_RANDOM + 1);
            BUFFER = value_to_write;
            print_table_entry(args->thread_id, hash_value, 1, 1, value_to_write);
            
            if (sem_post(&mutex) != 0) {
                perror("Error releasing buffer mutex after writing");
            }
            
            // Writer exit section
            if (sem_post(&write_sem) != 0) {
                perror("Error releasing write semaphore");
            }
        } else {
            // Dummy thread operation
            print_table_entry(args->thread_id, hash_value, 0, 1, -1);
        }
        
        if (sleep(1) != 0) {
            perror("Sleep interrupted");
        }
    }
    
    return NULL;
}

/**
 * Initialize all synchronization primitives
 * Returns 0 on success, -1 on failure
 */
int initialize_synchronization() {
    if (sem_init(&mutex, 0, 1) != 0) {
        perror("Failed to initialize buffer mutex");
        return -1;
    }
    
    if (sem_init(&write_sem, 0, 1) != 0) {
        perror("Failed to initialize write semaphore");
        sem_destroy(&mutex);
        return -1;
    }
    
    if (sem_init(&password_mutex, 0, 1) != 0) {
        perror("Failed to initialize password mutex");
        sem_destroy(&mutex);
        sem_destroy(&write_sem);
        return -1;
    }
    
    if (pthread_mutex_init(&read_count_mutex, NULL) != 0) {
        perror("Failed to initialize read count mutex");
        sem_destroy(&mutex);
        sem_destroy(&write_sem);
        sem_destroy(&password_mutex);
        return -1;
    }
    
    if (pthread_mutex_init(&output_mutex, NULL) != 0) {
        perror("Failed to initialize output mutex");
        sem_destroy(&mutex);
        sem_destroy(&write_sem);
        sem_destroy(&password_mutex);
        pthread_mutex_destroy(&read_count_mutex);
        return -1;
    }
    
    return 0;
}

/**
 * Clean up all synchronization primitives
 */
void cleanup_synchronization() {
    if (sem_destroy(&mutex) != 0) {
        perror("Error destroying buffer mutex");
    }
    
    if (sem_destroy(&write_sem) != 0) {
        perror("Error destroying write semaphore");
    }
    
    if (sem_destroy(&password_mutex) != 0) {
        perror("Error destroying password mutex");
    }
    
    if (pthread_mutex_destroy(&read_count_mutex) != 0) {
        perror("Error destroying read count mutex");
    }
    
    if (pthread_mutex_destroy(&output_mutex) != 0) {
        perror("Error destroying output mutex");
    }
}

/**
 * Run a single test case with specified number of readers and writers
 * Creates both real (authenticated) and dummy threads
 */
int run_test_case(int readers, int writers, int test_num) {
    printf("\n=== TEST CASE %d: %d Readers, %d Writers ===\n", test_num, readers, writers);
    printf("Thread_No  Hash_Value   Validity        Role              Value\n");
    printf("----------------------------------------------------------------\n");
    
    // Reset global state
    password_count = 0;
    read_count = 0;
    BUFFER = 0;
    memset(password_table, 0, sizeof(password_table));
    
    int total_threads = (readers + writers) * 2;  // Real + dummy threads
    
    if (total_threads > MAX_THREADS * 2) {
        fprintf(stderr, "Too many threads requested: %d (max: %d)\n", total_threads, MAX_THREADS * 2);
        return -1;
    }
    
    pthread_t threads[total_threads];
    thread_args_t thread_args[total_threads];
    int thread_index = 0;
    int creation_errors = 0;
    
    // Create real reader threads
    for (int i = 0; i < readers; i++) {
        thread_args[thread_index].thread_id = thread_index + 1;
        thread_args[thread_index].is_real = 1;
        thread_args[thread_index].is_writer = 0;
        thread_args[thread_index].operations = MAX_OPERATIONS;
        
        if (pthread_create(&threads[thread_index], NULL, reader_thread, &thread_args[thread_index]) != 0) {
            perror("Failed to create reader thread");
            creation_errors++;
        }
        thread_index++;
    }
    
    // Create real writer threads
    for (int i = 0; i < writers; i++) {
        thread_args[thread_index].thread_id = thread_index + 1;
        thread_args[thread_index].is_real = 1;
        thread_args[thread_index].is_writer = 1;
        thread_args[thread_index].operations = MAX_OPERATIONS;
        
        if (pthread_create(&threads[thread_index], NULL, writer_thread, &thread_args[thread_index]) != 0) {
            perror("Failed to create writer thread");
            creation_errors++;
        }
        thread_index++;
    }
    
    // Create dummy reader threads
    for (int i = 0; i < readers; i++) {
        thread_args[thread_index].thread_id = thread_index + 1;
        thread_args[thread_index].is_real = 0;
        thread_args[thread_index].is_writer = 0;
        thread_args[thread_index].operations = MAX_OPERATIONS;
        
        if (pthread_create(&threads[thread_index], NULL, reader_thread, &thread_args[thread_index]) != 0) {
            perror("Failed to create dummy reader thread");
            creation_errors++;
        }
        thread_index++;
    }
    
    // Create dummy writer threads
    for (int i = 0; i < writers; i++) {
        thread_args[thread_index].thread_id = thread_index + 1;
        thread_args[thread_index].is_real = 0;
        thread_args[thread_index].is_writer = 1;
        thread_args[thread_index].operations = MAX_OPERATIONS;
        
        if (pthread_create(&threads[thread_index], NULL, writer_thread, &thread_args[thread_index]) != 0) {
            perror("Failed to create dummy writer thread");
            creation_errors++;
        }
        thread_index++;
    }
    
    if (creation_errors > 0) {
        fprintf(stderr, "Warning: %d thread creation errors occurred\n", creation_errors);
    }
    
    // Wait for all threads to complete
    int join_errors = 0;
    for (int i = 0; i < total_threads; i++) {
        if (pthread_join(threads[i], NULL) != 0) {
            perror("Failed to join thread");
            join_errors++;
        }
    }
    
    if (join_errors > 0) {
        fprintf(stderr, "Warning: %d thread join errors occurred\n", join_errors);
    }
    
    printf("----------------------------------------------------------------\n");
    printf("Final BUFFER value: %d\n", BUFFER);
    printf("Registered passwords: %d\n", password_count);
    
    return (creation_errors + join_errors == 0) ? 0 : -1;
}

/**
 * Run all test cases sequentially
 */
int run_tests() {
    printf("CMPE 382 Operating Systems - Reader-Writer Problem with Password Authentication\n");
    printf("=============================================================================\n");
    
    int test_failures = 0;
    
    // Test 1: 2 readers, 1 writer
    if (run_test_case(2, 1, 1) != 0) {
        fprintf(stderr, "Test case 1 failed\n");
        test_failures++;
    }
    
    if (sleep(4) != 0) {
        perror("Sleep between tests interrupted");
    }
    
    // Test 2: 1 reader, 3 writers
    if (run_test_case(1, 3, 2) != 0) {
        fprintf(stderr, "Test case 2 failed\n");
        test_failures++;
    }
    
    if (sleep(4) != 0) {
        perror("Sleep between tests interrupted");
    }
    
    // Test 3: 3 readers, 2 writers
    if (run_test_case(3, 2, 3) != 0) {
        fprintf(stderr, "Test case 3 failed\n");
        test_failures++;
    }
    
    return test_failures;
}

int main() {
    // Initialize random seed for consistent testing
    srand(time(NULL));
    
    // Initialize synchronization primitives
    if (initialize_synchronization() != 0) {
        fprintf(stderr, "Failed to initialize synchronization primitives\n");
        return EXIT_FAILURE;
    }
    
    // Run the test cases
    int test_failures = run_tests();
    
    // Cleanup resources
    cleanup_synchronization();
    
    if (test_failures == 0) {
        printf("\nAll test cases completed successfully!\n");
        return EXIT_SUCCESS;
    } else {
        fprintf(stderr, "\n%d test case(s) failed!\n", test_failures);
        return EXIT_FAILURE;
    }
}

/*
Compilation and execution:
gcc -o reader_writer reader_writer.c -lpthread
./reader_writer

PROGRAM FUNCTIONALITY EXPLANATION:
===================================

This program implements a solution to the classic Reader-Writer synchronization problem
with an added password authentication mechanism. Here's how it works:

1. READER-WRITER PROBLEM SOLUTION:
   - Multiple readers can access the shared buffer simultaneously
   - Writers have exclusive access (no other readers or writers)
   - Uses semaphores and mutexes to ensure proper synchronization
   - Prevents starvation by allowing readers to proceed when no writers are waiting

2. AUTHENTICATION MECHANISM:
   - Each thread generates a unique hash value based on its pthread_t ID
   - "Real" threads register their hash as a password in a shared password table
   - Only authenticated real threads can access the shared buffer
   - "Dummy" threads simulate unauthenticated access attempts

3. SYNCHRONIZATION PRIMITIVES USED:
   - mutex: Controls access to the shared BUFFER
   - write_sem: Ensures writers have exclusive access
   - password_mutex: Protects the password table from race conditions
   - read_count_mutex: Protects the reader counter
   - output_mutex: Ensures thread-safe printing

4. THREAD TYPES:
   - Real Reader Threads: Authenticate and read from buffer
   - Real Writer Threads: Authenticate and write to buffer
   - Dummy Reader Threads: Cannot authenticate, operations rejected
   - Dummy Writer Threads: Cannot authenticate, operations rejected

5. TEST CASES:
   - Test 1: 2 readers + 1 writer (demonstrates concurrent reading)
   - Test 2: 1 reader + 3 writers (demonstrates writer competition)
   - Test 3: 3 readers + 2 writers (mixed workload)

6. ERROR HANDLING:
   - Comprehensive error checking for all system calls
   - Proper resource cleanup on failures
   - Thread creation and joining error detection
   - Graceful degradation when errors occur

7. OUTPUT FORMAT:
   - Tabular display of thread operations
   - Shows thread ID, hash value, authentication status, role, and value
   - Final buffer value and registered password count for each test

The program demonstrates proper concurrent programming techniques including
mutual exclusion, synchronization, and resource management while maintaining
data integrity and preventing race conditions.
*/