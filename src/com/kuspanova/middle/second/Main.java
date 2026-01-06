package com.kuspanova.middle.second;

public class Main {
    public static void main(String[] args) {
        try{
            ErrorGenerator.methodA();
        }
        catch(StackOverflowError e){
            System.out.println("Ошибка StackOverflowError");
        }
    }
}
