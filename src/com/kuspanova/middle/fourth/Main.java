package com.kuspanova.middle.fourth;

import java.security.spec.ECField;

public class Main {
    public static void main(String[] args) {
        try{
            System.out.println(12 / 0);
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
}
