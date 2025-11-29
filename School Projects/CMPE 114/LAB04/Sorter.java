package LAB04;

public class Sorter {
    public static int[] merge(int[] arr1, int[] arr2) {
        int[] mergedArr = new int[arr1.length + arr2.length];
        int a = 0, b = 0, c = 0;
        while (a < arr1.length && b < arr2.length) {
            if (arr1[a] > arr2[b]) {
                mergedArr[c++] = arr1[a++];
            } else {
                mergedArr[c++] = arr2[b++];
            }
        }
        while (a < arr1.length) {
            mergedArr[c++] = arr1[a++];
        }
        while (b < arr2.length) {
            mergedArr[c++] = arr2[b++];
        }
        return mergedArr;
    }

    public static int getMax(int[] sortedArray) {
        return sortedArray[0];
    }

    public static int getMin(int[] sortedArray) {
        return sortedArray[sortedArray.length - 1];
    }
}
