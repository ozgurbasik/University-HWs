#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#define SIZE 1000


void readInput(int arr[], int *nPtr) {

    printf("Enter the number of elements: ");
    scanf("%d", nPtr);
    printf("\n");
    printf("Enter %d elements: ", *nPtr);
    for (int i = 0; i < *nPtr; i++) {
        scanf("%d", &arr[i]);
    }
    printf("\n");
}
void printNumbers(const int arr[], int n) {

    printf("Array elements: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");
}


void findMeanVar(const int arr[], int n, double *meanPtr, double *varPtr)
{
  for (int i = 0; i <= n-1; i++) {
    *meanPtr += arr[i];
  }
  *meanPtr = *meanPtr / n;
  for (int i = 0; i <= n-1; i++) {
    *varPtr += (arr[i] - *meanPtr) * (arr[i] - *meanPtr);
  }
  *varPtr = *varPtr / n;
}

int main() {
        int arr[SIZE];
        int n;
        double mean, var;

        readInput(arr, &n);
        printNumbers(arr, n);
		findMeanVar(arr, n, &mean, &var);
		printf("Mean of all elements = %.2lf\n", mean);
		printf("Variance of all elements = %.2lf\n", var);

        return 0;
}
