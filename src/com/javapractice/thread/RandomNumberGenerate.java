package com.javapractice.thread;

import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberGenerate {
    public static void main(String[] args) {
        int min=30000, max=67000;
        System.out.println(" random number : "+ ThreadLocalRandom.current().nextInt(min,max));
    }
}
