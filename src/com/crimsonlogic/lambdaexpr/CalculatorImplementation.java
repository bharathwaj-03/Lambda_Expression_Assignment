package com.crimsonlogic.lambdaexpr;

import com.crimsonlogic.interfaces.calculator.Calculator;

import java.util.Scanner;


public class CalculatorImplementation {


  public  Calculator cal=(int a, int b)->{
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter any one options\n 1.Addition\n 2.Subtraction \n3.Mulitplication \n 4.Division");
        int num=sc.nextInt();
        switch (num){
            case 1:
                return a+b;
            case 2:
                return a-b;
            case 3:
                return a*b;
            case 4:
                return a/b;
            default:
                System.out.println("Choose options 1-4 only");
        }
        return 0;

    };
}
