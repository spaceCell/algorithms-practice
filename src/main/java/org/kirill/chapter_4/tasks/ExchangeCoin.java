package org.kirill.chapter_4.tasks;

import java.util.Arrays;

public class ExchangeCoin {

    public static void main(String[] args) {
        int[] coins = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println(coinChange(coins, 3));


    }

    public static int coinChange(int[] coins, int amount) {
        Arrays.sort(coins);

        int count = 0;
        for (int coin : coins) {
            while (amount >= coin) {
                amount -= coin;
                count++;
                if (amount == 0) return count;
            }
        }
        return count;
    }
}
