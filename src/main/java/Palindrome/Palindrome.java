package Palindrome;

public class Palindrome {
    private static int reverse(int number) {
        int reversedNumber = 0;
        while (number !=0){
            int digit = number % 10;
            reversedNumber = reversedNumber * 10 + digit;
            number /= 10;
        }
        return reversedNumber;
    }
    public static String reverseString(String str) {
        StringBuilder reverseStr  = new StringBuilder(str);

        return reverseStr.reverse().toString();
    }
    public  static boolean isPalindromeNumber(int number){
        int reverseNumber = reverse(number);
        return number == reverseNumber;

    }
}
