#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <dirent.h>
#include <string.h>
#include <unistd.h>

// Struct to pass necessary info to each thread
typedef struct {
    char filename[256];
    char directory[256];
    int thread_id;
} ThreadArgs;

// Global semaphore to control how many threads can run at once
sem_t thread_limit;

// Quick function to check if a number is prime
int is_prime(int num) {
    if (num <= 1) return 0;
    if (num <= 3) return 1;
    if (num % 2 == 0 || num % 3 == 0) return 0;

    for (int i = 5; i * i <= num; i += 6) {
        if (num % i == 0 || num % (i + 2) == 0) {
            return 0;
        }
    }
    return 1;
}

// Thread function: open the file, count prime numbers, print results
void* count_primes(void* arg) {
    ThreadArgs* args = (ThreadArgs*)arg;
    
    // Build the full path to the file
    char filepath[512];
    snprintf(filepath, sizeof(filepath), "%s/%s", args->directory, args->filename);

    // Try to open the file
    FILE* file = fopen(filepath, "r");
    if (!file) {
        perror("Error opening file");
        sem_post(&thread_limit); // Release the semaphore if we fail
        free(args);
        pthread_exit(NULL);
    }

    int num, prime_count = 0;
    
    // Read numbers from the file and count the primes
    while (fscanf(file, "%d", &num) != EOF) {
        if (is_prime(num)) {
            prime_count++;
        }
    }

    printf("Thread %d found %d prime numbers in %s\n", args->thread_id, prime_count, args->filename);

    fclose(file);
    sem_post(&thread_limit); // Done with this thread, free up a slot
    free(args);
    pthread_exit(NULL);
}

int main(int argc, char* argv[]) {
    if (argc != 3) {
        printf("Usage: %s <directory> <thread_limit>\n", argv[0]);
        return 1;
    }

    char* directory = argv[1];
    int max_threads = atoi(argv[2]);
    
    if (max_threads <= 0) {
        printf("Thread limit must be a positive integer\n");
        return 1;
    }

    // Initialize the semaphore with the allowed number of concurrent threads
    sem_init(&thread_limit, 0, max_threads);

    // Try to open the given directory
    DIR* dir = opendir(directory);
    if (!dir) {
        perror("Failed to open directory");
        return 1;
    }

    struct dirent* entry;
    int thread_id = 1; // Just to label threads nicely in output

    // Loop through all entries in the directory
    while ((entry = readdir(dir)) != NULL) {
        // Ignore directories and non-text files
        if (entry->d_type == DT_DIR || strstr(entry->d_name, ".txt") == NULL) {
            continue;
        }

        // Wait until there’s a free slot for a new thread
        sem_wait(&thread_limit);

        // Allocate memory for thread arguments
        ThreadArgs* args = malloc(sizeof(ThreadArgs));
        if (!args) {
            perror("Memory allocation failed");
            sem_post(&thread_limit);
            continue;
        }

        // Fill in thread arguments
        strcpy(args->filename, entry->d_name);
        strcpy(args->directory, directory);
        args->thread_id = thread_id++;

        pthread_t thread;
        // Create a new thread to handle this file
        if (pthread_create(&thread, NULL, count_primes, args) != 0) {
            perror("Failed to create thread");
            free(args);
            sem_post(&thread_limit);
            continue;
        }

        // No need to join later; detach it
        pthread_detach(thread);
    }

    closedir(dir);

    // Wait for all threads to finish:
    // We know they're all done when we can grab all semaphore slots
    for (int i = 0; i < max_threads; i++) {
        sem_wait(&thread_limit);
    }

    // Cleanup: release and destroy the semaphore
    for (int i = 0; i < max_threads; i++) {
        sem_post(&thread_limit);
    }
    sem_destroy(&thread_limit);

    return 0;
}
