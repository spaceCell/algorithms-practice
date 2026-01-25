package org.kirill.chapter_3;

import java.util.Arrays;

public class FindDuplicate {

    public static void main(String[] args) {
        System.out.println(findDuplicateTwoForCycle(new int[]{1, 2, 3, 1}));
        System.out.println(findDuplicateSort(new int[]{1, 2, 3, 1}));
        System.out.println(findDuplicateAlgoFloyd(new int[]{1, 3, 4, 2, 5, 2}));
    }

    public static int findDuplicateTwoForCycle(int[] array) {
        if (array == null || array.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }

        for(int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    return array[i];
                }
            }
        }
        return -1;
    }

    public static int findDuplicateSort(int[] array) {
        if (array == null || array.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }

        Arrays.sort(array);

        for(int i = 1; i < array.length; i++) {
            if (array[i] == array[i - 1]) {
                return array[i];
            }
        }
        return -1;
    }

    public static int findDuplicateAlgoFloyd(int[] array) {
        int slow = array[0];
        int fast = array[0];

        do {
            slow = array[slow];
            fast = array[array[fast]];
        }  while (slow != fast);

        slow = array[0];
        while (slow != fast) {
            slow = array[slow];
            fast = array[fast];
        }
        return slow;
    }
}
