import Factorial.Factorial;
import FibonaciiSeries.FibonaciiSeries;
import Palindrome.Palindrome;

import java.util.Scanner;

class LearnJava {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it's a palindrome:");
        int number = sc.nextInt();
        boolean result = Palindrome.isPalindromeNumber(number);
        if (result) {
            System.out.println(number + " is a palindrome.");
        } else {
            System.out.println(number + " is not a palindrome.");
        }


        System.out.println("Please enter a string to reverse:");
        Scanner scanner = new Scanner(System.in);
        String inputString = scanner.nextLine();
        String reversedString = Palindrome.reverseString(inputString);
        System.out.println("Reversed string: " + reversedString);

        System.out.println("Enter a number to find factorial:");
        int num = sc.nextInt();
        int resultFactorial =   Factorial.factorial(num);
        System.out.println("Factorial of " + num + " is: " + resultFactorial);

        System.out.println("Enter number of terms for Fibonacci series:");
        int terms = sc.nextInt();
        System.out.print("Fibonacci series up to " + terms + " terms: ");
        FibonaciiSeries.printFibonacciSeries(terms);
        scanner.close();
        sc.close();
    }
}