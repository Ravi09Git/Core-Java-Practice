package RecursionPractice;

import java.util.Scanner;

public class FibonacchiSeries {
    static void printFib(int n , int a , int b){
        if(n == 0)return ; // base case
        System.out.print(a+" ");
        printFib(n-1, b, a+b); // recursive call
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        printFib(n,0,1 );
    }
}
