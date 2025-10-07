package Factorial;

public class Factorial {
    public static int factorial(int number){
        if (number < 0){
            throw new IllegalArgumentException("Number must be non-negative");
        }
       if(number <= 1) return 1;

       return number * factorial(number-1);
    }
}
