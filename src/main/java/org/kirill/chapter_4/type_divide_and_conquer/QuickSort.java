package org.kirill.chapter_4.type_divide_and_conquer;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] array = {3, 6, 8, 10, 1, 2, 1};
        int[] sorted = quickSort(array);
        System.out.println(Arrays.toString(sorted));
    }

    public static int[] quickSort(int[] array) {
        if (array.length < 2) {
            return array;
        }

        int pivot = array[0];

        int[] less = Arrays.stream(array, 1, array.length)
                .filter(i -> i <= pivot)
                .toArray();

        int[] greater = Arrays.stream(array, 1, array.length)
                .filter(i -> i > pivot)
                .toArray();

        return concat(quickSort(less), pivot, quickSort(greater));
    }

    private static int[] concat(int[] less, int pivot, int[] greater) {
        int[] result = new int[less.length + 1 + greater.length];
        System.arraycopy(less, 0, result, 0, less.length);
        result[less.length] = pivot;
        System.arraycopy(greater, 0, result, less.length + 1, greater.length);
        return result;
    }
}
