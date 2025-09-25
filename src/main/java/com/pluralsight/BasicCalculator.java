package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        // Exercise - Basic Calculator
        // Exercise 3:
        Scanner myCalculator = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double firstNum = myCalculator.nextDouble();

        System.out.println("Enter the second number: ");
        double secondNum = myCalculator.nextDouble();

        System.out.println("Possible calculations: Multiply." +
                " This is a multiply Only calculator. ");

        double product = firstNum * secondNum;
        System.out.printf("The product is: %.2f" , product);

        myCalculator.close();









    }
}
