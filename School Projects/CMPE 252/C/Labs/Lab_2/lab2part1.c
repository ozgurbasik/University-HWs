#include <stdio.h>

#define SIZE 1000

void readInput(int arr[], int *nPtr) {

    printf("Enter the number of elements: ");
    scanf("%d", nPtr);

    printf("Enter %d elements: ", *nPtr);
    for (int i = 0; i < *nPtr; i++) {
        scanf("%d", &arr[i]);
    }
}
void printNumbers(const int arr[], int n) {

    printf("Array elements: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
}

int main() {
    int arr[SIZE];
    int num_elements;

    readInput(arr, &num_elements);
    printNumbers(arr, num_elements);

    return 0;
}



