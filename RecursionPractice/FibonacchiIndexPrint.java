package RecursionPractice;

import java.util.Scanner;

public class FibonacchiIndexPrint {
    static int fib(int n){
        if(n == 0)return 1 ;//base case
        return fib(n-1) + fib(n-2);// recursive call
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int ans = fib(n );
    }
}
