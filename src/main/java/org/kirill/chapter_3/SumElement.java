package org.kirill.chapter_3;

public class SumElement {

    public static void main(String[] args) {
        System.out.println(sumElements(new int[]{1, 2, 3, 4, 5}));
        System.out.println(sumElementsEnhanced(new int[]{1, 2, 3, 4, 5}));
    }

    public static int sumElements(int[] listElements) {
        if (listElements == null) {
            throw new IllegalArgumentException("Array must not be null");
        }

        int total = 0;

        for (int i = 0; i < listElements.length; i++) {
            total += listElements[i];
        }
        return total;
    }

    // example enhanced for

    public static long sumElementsEnhanced(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array must not be null");
        }

        long total = 0;
        for (int value : array) {
            total += value;
        }
        return total;
    }
}
