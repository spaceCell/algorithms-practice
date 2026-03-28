package org.kirill.chapter_4.tasks;

public class BinarySearch {
    public static void main(String[] args) {
        System.out.println(binarySearch(new int[]{2, 4, 6, 8, 10, 12, 14}, 12));
    }

    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;


        while (left <= right) {
            int mid = (left + right) / 2;

            if (array[mid] == target) {
                return mid;
            }

            if (array[mid] <  target) {
                left = mid + 1;
            }

            if (array[mid] > target) {
                right = mid - 1;
            }

            else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
