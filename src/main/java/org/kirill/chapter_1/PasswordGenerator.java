package org.kirill.chapter_1;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?/|\\`~";

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generatePassword(int n) {
        if (n < 4) {
            throw new IllegalArgumentException("Password length must be at least 4");
        }

        List<Character> passwordChars = new ArrayList<>();

        passwordChars.add(randomChar(UPPERCASE));
        passwordChars.add(randomChar(LOWERCASE));
        passwordChars.add(randomChar(DIGITS));
        passwordChars.add(randomChar(SYMBOLS));

        String allChars = UPPERCASE + LOWERCASE + DIGITS + SYMBOLS;

        for (int i = 0; i < n - 4; i++) {
            passwordChars.add(randomChar(allChars));
        }

        Collections.shuffle(passwordChars, RANDOM);

        StringBuilder password = new StringBuilder();
        for (char c : passwordChars) {
            password.append(c);
        }

        return password.toString();
    }

    private static char randomChar(String chars) {
        return chars.charAt(RANDOM.nextInt(chars.length()));
    }

    public static void main(String[] args) {
        System.out.println(generatePassword(4));
    }
}
