#include <stdio.h>
#include <stdlib.h>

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

void countSmallerArray(const int arr[], int n, int csmallerArr[])
{
    csmallerArr[n];
    int csmallerArr_count = 0;
	 for(int i = 0; i <= n-1; i++){
        if(i == n-1){
            csmallerArr[n-1] = 0;
            break;}
        int a = i;
        for(a; a <= n-1; a++){
            if(arr[i] > arr[a]){
                 csmallerArr_count += 1;}
                }
        csmallerArr[i] = csmallerArr_count;
        csmallerArr_count = 0;
        
     }
}

int main() {
        int arr[SIZE];
        int n;
        int csmallerArr[SIZE];
        readInput(arr, &n);
        printNumbers(arr, n);
		countSmallerArray(arr, n, csmallerArr);
        printf("\n");
		printf("Count Smaller ");
		printNumbers(csmallerArr, n);

        return 0;
}
