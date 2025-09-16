package org.kirill.chapter_1;

public class BuildingPyramid {

    public static void showPyramid(int line) {
        if (line == 0 || line < 0) {
            throw new IllegalArgumentException("Parameter > 0");
        }

        for (int i = 0; i < line; i++) {
            StringBuilder stringBuilder = new StringBuilder();

            for (int j = 0; j < line - i - 1; j++) {
                stringBuilder.append(" ");
            }

            for (int j = 0; j < 2 * i + 1; j++) {
                stringBuilder.append("*");
            }
            System.out.println(stringBuilder);
        }
    }

    public static void main(String[] args) {
        showPyramid(3);
    }
}
