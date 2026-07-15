package com.crimsonlogic.lambdaexpr;

import com.crimsonlogic.interfaces.stringoperations.StringOperations;

import java.util.Scanner;

public class StringOperationImplementation {

 public StringOperations strOperations=(String str,String str1)->{

      System.out.println("Choose which String Operation you want to perform:\n 1.Uppercase " +
              "\n 2.LowerCase \n 3. Check string length \n 4. ReverseString\n 5. Print each character of string \n 6.Count chars in string\n 7. Check empty String \n 8. Remove leading and Trailing spaces \n 9. Replace spaces with underscore \n 10. Remove all vowels from string");

      Scanner sc= new Scanner(System.in);

     int choice=sc.nextInt();

      switch(choice){
          case 1:
              System.out.println("UpperCase: "+str.toUpperCase());
              break;
          case 2:
              System.out.println("LowerCase: "+str.toLowerCase());
              break;
          case 3:
              System.out.println("length of string: "+str.length());
              break;
          case 4:
              System.out.println(new StringBuilder("BharathwajV").reverse().toString());
              break;
          case 5:
              for(char ch:str.toCharArray()){
                  System.out.println(ch);

              }
              break;
          case 6:
              int count=0;
              for(char ch:"usdsgYY975495793))o".toCharArray()){

                  if(  Character.isLetter(ch)){
                      count++;
                  }


              }
              System.out.println("Character count in string: "+count);
          default:
              System.out.println("You havent entered the right option");


      }
  };

}
