package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        /*
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the frist number : ");
        int num1 = input.nextInt();

        System.out.println("Enter the second number : ");
        int num2 = input.nextInt();

        int sum = num1 + num2;
        int subtract = num1 - num2;

        System.out.println(num1 + " + " + num2 + " = " + sum);
        System.out.println(num1 + " - " + num2 + " = " + subtract);


        try {
            int multiplyProcess = multiply(num1, num2);
            System.out.println(num1 + " * " + num2 + " = " + multiplyProcess);
        }
        catch (IllegalArgumentException e){
            System.out.println("You cannot multiply by 0 ");
        }

        try {
            int divisionProcess = divide(num1, num2);
            System.out.println(num1 + " / " + num2 + " = " + divisionProcess);
        }
        catch (ArithmeticException e){
            System.out.println("You cannot divide by 0 ");
        }

        try {
            int remainderProcess = remainder(num1, num2);
            System.out.println(num1 + " mod " + num2 + " = " + remainderProcess);
        }
        catch (ArithmeticException e){
            System.out.println("you can noy find % 0");
        }

         */
        //Exercise 1

/*
        Scanner input = new Scanner(System.in);
        int num =0 ;
        try {
            System.out.println("Enter the number : ");
             num = input.nextInt();
        }
        catch (InputMismatchException e){
            System.out.println("invalid input");
            return;
        }

        int result = 0 ;

        for(int i = 1 ; i <= 10 ; i++){
            result = i*num ;
            System.out.println(num + " X " + i + " = "+ result);
        }

 */
        //Exercise 2

/*
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        try {
            System.out.println("Enter the Radius : ");
            double r = input.nextDouble();
            double area = calculateArea(r);
            double perimeter = calculatePerimeter(r);

            System.out.println("the area of the circle is : " + area);
            System.out.println("the perimeter of the circle is : " + perimeter);

        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

 */
        //Exercise 3

        /*
        Scanner input = new Scanner(System.in);
        int countOfNum;
        try {
            System.out.println("Enter the count of number : ");
             countOfNum = input.nextInt();
            if (countOfNum <= 0) {
                throw new IllegalArgumentException("Count must be greater than 0");
            }
        }

        catch (InputMismatchException e){
            System.out.println("invalid input");
            return;
        }
        catch (IllegalArgumentException e){
           System.out.println( e.getMessage());
           return;
        }
        catch (Exception e){
            System.out.println( e.getMessage());
            return;
        }

        int i = 0 ;
        double average = 0 ;
        double sum = 0 ;

        do{
            System.out.println("Enter an integer : ");
            int integer = input.nextInt() ;
            i++ ;

            sum = sum + integer;
            average = sum / countOfNum;

        }
        while(i<countOfNum);


        System.out.println("the average is: " + average);

         */
        //Exercise 4

        /*
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("input the first number");
            int firstNum = input.nextInt();

            System.out.println("input the second number");
            int secondNum = input.nextInt();

            System.out.println("input the third number");
            int thirdNum = input.nextInt();

            int sum = firstNum + secondNum;
            boolean result = false;

            if (sum == thirdNum) {
                result = true;
                System.out.println("the result is : " + result);
            } else {
                System.out.println("the result is : " + result);
            }
        }
        catch (InputMismatchException e){
            System.out.println("Invalid input .. Please enter a valid integer.");
        }

         */
        //Exercise 5

        /*
        Scanner input = new Scanner(System.in);
        System.out.println("input a word : ");
        String word = input.nextLine();
        try {
            String reverse = reverseWord(word);
            System.out.println("Reversed word is: " + reverse);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

         */
        //Exercise 6

        /*
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter number : ");
            int num = input.nextInt();

            if (num % 2 == 0) {
                System.out.println("the number is even");
            } else {
                System.out.println("the number is odd ");
            }
        }
        catch (InputMismatchException e){
            System.out.println("only number is allowed as input");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

         */
        //Exercise7

        /*
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter temperature in centigrade : ");
            double centigrade = input.nextDouble();
            double f = fahrenheitCalculater(centigrade);
            System.out.println("the temperature in fahrenheit is : " + f);
        }
        catch (InputMismatchException e){
            System.out.println("only number is allowed");
        }

        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

         */
        //Exercise 8

        /*
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter message: ");
            String msg = input.nextLine();

            System.out.println("Enter number: ");
            int num = input.nextInt();

            printCharAt(msg, num);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

         */
        //Exercise 9

        /*
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        try {
            System.out.println("Enter the width: ");
            double width = input.nextDouble();

            System.out.println("Enter the height: ");
            double height = input.nextDouble();

            calculateRectangle(width, height);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

         */
       //Exercise 10

        /*
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Enter first integer : ");
            int firstInt = input.nextInt();

            System.out.println("Enter second integer : ");
            int secondInt = input.nextInt();

            if (firstInt <= secondInt) {
                System.out.println(firstInt + " <= " + secondInt);
            }

            if (firstInt < secondInt) {
                System.out.println(firstInt + " < " + secondInt);
            }

            if (firstInt != secondInt) {
                System.out.println(firstInt + " != " + secondInt);
            }
        }

     catch (InputMismatchException e) {
        System.out.println("Invalid input! Please enter an integers.");
    }

         */
        //exercise 11

        /*
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        try {
            System.out.print("Input seconds: ");
            int totalSeconds = input.nextInt();

            convertSeconds(totalSeconds);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

         */

        //exercise 12

/*
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter first integer: ");
            int firstNum = input.nextInt();

            System.out.println("Enter second integer: ");
            int secondNum = input.nextInt();

            System.out.println("Enter third integer: ");
            int thirdNum = input.nextInt();

            System.out.println("Enter fourth integer: ");
            int fourthNum = input.nextInt();


            checkNumbersEqual(firstNum, secondNum, thirdNum, fourthNum);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter valid integers.");
        }

 */
//Exercise 13

/*
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            checkNumberSign(num);
        }
        catch (InputMismatchException e) {
            System.out.println("Please enter an integer.");
        }

 */
        //exercise 14

        /*
        countNumbers();

         */
        //Exercise 15

        /*
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            int reversed = reverseNumber(number);
            System.out.println("Reversed number: " + reversed);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
        }

         */
        //exercise 16

        /*
        try {
            findLargestAndSmallest();
        } catch (InputMismatchException e) {
            System.out.println(" You must enter an integer!");
        }

         */
        //exercise 17















        
    }//main

    public static int multiply(int a, int b) {
        if (a == 0 || b == 0) {
            throw new IllegalArgumentException("You cannot multiply by 0 ");
        }
        return a * b;
    }


    public static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("You cannot divide by 0 ");
        }
        return a / b;
    }


    public static int remainder(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("The remainder cannot be calculated on 0");
        }
        return a % b;
    }

    static double calculateArea(double r) {
       if(r <= 0){
           throw new IllegalArgumentException("radius must be greater than 0");
       }

        final double PI = 3.14159;
        return Math.pow(r, 2) * PI;

    }

    static double calculatePerimeter(double r){
       if(r <= 0){
           throw new IllegalArgumentException("radius must be greater than 0");
       }
        final double PI = 3.14159;
        double perimeter = 2*r*PI;
        return perimeter;
    }

    public static String reverseWord(String word) {
        if(word.isEmpty()) {
            throw new IllegalArgumentException("Word cannot be empty");
        }

        String reversed = "";
        for(int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        return reversed;
    }

    static double fahrenheitCalculater(double c){
        if(c <= 0){
         throw new IllegalArgumentException("invalid input");
        }
         double fahrenheit = (c*1.8) + 32 ;
        return fahrenheit ;
    }

    static void printCharAt(String msg, int index) {
        if(msg.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        if(index < 0 || index >= msg.length()) {
            throw new IllegalArgumentException("Index out of bounds for the message");
        }
        System.out.println(msg.charAt(index));
    }

    public static void calculateRectangle(double width, double height) {
        if(width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be greater than 0");
        }

        double area = width * height;
        double perimeter = 2 * (width + height);

        System.out.println("The Area is : " + width + " * " + height + " = " + area);
        System.out.println("The Perimeter is : 2 * (" + width + " + " + height + ") = " + perimeter);
    }

    public static void convertSeconds(int totalSeconds) {
        if(totalSeconds < 0) {
            throw new IllegalArgumentException("Seconds can not be negative");
        }

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println(hours + ":" + minutes + ":" + seconds);
    }

    public static void checkNumbersEqual(int firstNum, int secondNum, int thirdNum, int fourthNum) {
        if(firstNum == secondNum && thirdNum == fourthNum) {
            System.out.println("Numbers are equal");
        } else {
            System.out.println("Numbers are NOT equal");
        }
    }


    public static void checkNumberSign(int num) {
        if(num > 0) {
            System.out.println("The number is: Positive");
        } else if(num < 0) {
            System.out.println("The number is: Negative");
        } else {
            System.out.println("The number is: Zero");
        }
    }

    public static void countNumbers() {
        Scanner input = new Scanner(System.in);

        int positives = 0;
        int negatives = 0;
        int zeros = 0;
        int number;

        System.out.println("Enter numbers (or -1 to stop):");

        while (true) {
            try {
                number = input.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("Invalid input , you must enter number");
                input.next();
                continue;
            }

            if (number == -1) {
                break;
            }

            if (number > 0) {
                positives++;
            } else if (number < 0) {
                negatives++;
            } else {
                zeros++;
            }
        }

        System.out.println(positives + " positives");
        System.out.println(zeros + " zero");
        System.out.println(negatives + " negatives");
    }

    public static int reverseNumber(int number) {
        int reversed = 0;

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return reversed;
    }

    public static void findLargestAndSmallest() throws InputMismatchException {
        Scanner scanner = new Scanner(System.in);

        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int number;

        do {
            System.out.print("Enter the number (enter -1 after you finish): ");
            number = scanner.nextInt(); // هنا ممكن InputMismatchException

            if (number != -1) {
                if (number > largest) {
                    largest = number;
                }
                if (number < smallest) {
                    smallest = number;
                }
            }

        } while (number != -1);

        if (largest != Integer.MIN_VALUE) {
            System.out.println("The largest number: " + largest);
            System.out.println("The smallest number: " + smallest);
        }
    }








}//class