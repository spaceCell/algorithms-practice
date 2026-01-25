package org.kirill.chapter_3;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(bubbleSort(new int[]{1, 3, 4, 2, 5, 2})));
        System.out.println(Arrays.toString(bubbleSortOptimized(new int[]{1, 3, 4, 2, 5, 2})));
    }

    public static int[] bubbleSort(int[] array) {
        if (array == null || array.length == 0) return array;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        return array;
    }

    public static int[] bubbleSortOptimized(int[] array) {
        if (array == null || array.length < 2) {
            return array;
        }

        boolean swapped;

        for (int i = 0; i < array.length - 1; i++) {
            swapped = false;

            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return array;
    }
}
