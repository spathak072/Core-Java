package FibonaciiSeries;

public class FibonaciiSeries {
    public static   int fibonacci(int n){
        if(n < 0){
            throw new IllegalArgumentException("Number must be non-negative");
        }
       if(n <=1) return n;

       return fibonacci(n-1) + fibonacci(n-2);
    }

    public  static void printFibonacciSeries(int terms){
        if(terms <= 0){
            throw new IllegalArgumentException("Number of terms must be positive");
        }
        for(int i = 0; i < terms; i++){
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
