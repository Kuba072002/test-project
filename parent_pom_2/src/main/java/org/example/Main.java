package org.example;

import java.util.Random;

public class Main {
    private static Random r = new Random();

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Integer score = 0;
        for (int i = 0; i < 10; i++) {
            score += getRandom();
        }
        System.out.println("Score: " + score);
    }

    public static Integer getRandom() {
        int i = r.nextInt();
        if (i % 2 == 0) return null;
        return i;
    }
}