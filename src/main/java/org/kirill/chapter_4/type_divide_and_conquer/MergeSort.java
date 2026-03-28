package org.kirill.chapter_4.type_divide_and_conquer;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {

        int[] arrNoSort = new int[]{8, 3, 5, 4, 7, 6, 1, 2};

        mergeSort(arrNoSort);

    }

    public static int[] mergeSort(int[] array) {
        if (array.length <= 1) {
            return array;
        }

        int mid = array.length / 2;

        System.out.println("mid = " + mid);

        int[] left = Arrays.copyOfRange(array, 0, mid);
        int[] right = Arrays.copyOfRange(array, mid, array.length);

        int[] result = new int[array.length];

        int i = 0, j = 0, k = 0;

        left = mergeSort(left);
        right = mergeSort(right);

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        return result;
    }


}


//if (array.length <= 1)
//        return array
//
// mid = array / 2;
//
// left = array[0, mid]
// right = array[mid, array.length]

// left = mergeSort(left)
// right = mergeSort(rigth)

// return merge(left, right)