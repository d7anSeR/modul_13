package com.kuspanova.middle.second;

public class ErrorGenerator {

    public static void methodA() {
        methodB();
    }

    public static void methodB() {
        methodA();
    }
}
