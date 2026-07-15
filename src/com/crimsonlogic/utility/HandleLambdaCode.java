package com.crimsonlogic.utility;

import com.crimsonlogic.interfaces.areaoperations.CalcCircleArea;
import com.crimsonlogic.lambdaexpr.AreaImplementation;
import com.crimsonlogic.lambdaexpr.CalculatorImplementation;
import com.crimsonlogic.lambdaexpr.StringOperationImplementation;

import java.util.Scanner;

public class HandleLambdaCode {

 public void  handlingLambdaCodes(){

     System.out.println("=====Calcutor=====");

      CalculatorImplementation cl= new CalculatorImplementation();
     System.out.println( cl.cal.calculate(10,20));

     System.out.println("=====Area Calculations=====");
      AreaImplementation al=new AreaImplementation();
     System.out.println( "Circle Area: "+ al.circle.calcArea(10));
     System.out.println("Rectangle Area: "+ al.rectangle.calcArea(20,40));
     System.out.println( "Triangle Area: "+  al.triangle.calcArea(6,8));

     System.out.println("=====String Operations=====");
      StringOperationImplementation strImp=new StringOperationImplementation();


     strImp.strOperations.operations("SDJSDHJkjsdksjkdjs","");

    }
}
