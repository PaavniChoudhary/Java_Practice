package Recursion;
import java.util.Scanner;
public class fibonacci_recursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth index to find the corresponding fibonacci no. ");
        int n = sc.nextInt();
        int f = fibo(n);
        System.out.println("fibonaci no. is " + f);
    }
    static int fibo(int n) {
        if (n < 2) {
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }
}