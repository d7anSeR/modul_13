package com.kuspanova.middle.third;

public class Example {
    public static void main(String[] args) {
        String name = getNameFromExternalSource();
        try {
            System.out.println(name.charAt(0));
        } catch (NullPointerException e) {
            System.out.println("Имя не было получено (null)");
        }
    }

    private static String getNameFromExternalSource() {
        return Math.random() > 0.5 ? "Анна" : null;
    }
}