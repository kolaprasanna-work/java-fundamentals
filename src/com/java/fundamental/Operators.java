package com.java.fundamental;

public class Operators{
    public static void main(String[] args) {
        //Assignment operators
        byte no1 = 100;
        byte no2;
        no2 = no1;
        System.out.println(no2);
int result = 10 + (20 - 30) * 40 / 50 % 60;
        System.out.println("Result: " + result);
//conversions
        byte b = 110;
        byte b1 = 110;
        short res = (short) (b +b1);
        System.out.println("Result: " + res);

        int phoneNumber = 1345678;
        int phoneNumber1 = 456789;
        long sum = phoneNumber + phoneNumber1;
        System.out.println("Phone Number; " + phoneNumber +  ", + Phone NUmber1: " + phoneNumber1);
//        // increment and decrement
//        int num1 = 10;
//        int num2 = 20;
//        int result1 = --no1 + ++no1 - no

    }
}
