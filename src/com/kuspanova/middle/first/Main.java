package com.kuspanova.middle.first;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IlligallFormatException, LoginIsNullException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите свое имя: ");
        String name = scanner.nextLine();
        if (name.isEmpty())
            throw new LoginIsNullException("Имя не может быть пустым");
        else if (name.matches(".*\\d.*"))
            throw new IlligallFormatException("Имя не может содержать числа");
    }
}
