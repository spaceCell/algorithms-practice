package org.kirill.chapter_3;

public class LinearSearch {

    public static void main(String[] args) {
        System.out.println(linearSearch(new int[]{1, 3, 5, 7, 9}, 5));
    }

    public static int linearSearch(int[] array, int item) {
        if (array == null) {
            return -1;
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == item) {
                return i;
            }
        }

        return -1;
    }
}
