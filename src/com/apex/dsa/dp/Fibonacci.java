package com.apex.dsa.dp;

public class Fibonacci {

    public static void main(String[] args) {
        System.out.println(fibonacciRecursion(10));
        System.out.println(fibonacciDp(10));
    }

    static int fibonacciRecursion(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacciRecursion(n - 1) + fibonacciRecursion(n - 2);
    }


    public static int fibonacciDp(int n) {
        if (n <= 1) {
            return n;
        }

        int[] fib = new int[n + 1];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        return fib[n];
    }


}
