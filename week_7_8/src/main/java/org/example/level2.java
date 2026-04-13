package org.example;
import java.util.Scanner;
public class level2 {

        // ----------- FACTORS PROGRAM METHODS -----------

        public static int[] getFactors(int n) {
            int count = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0)
                    count++;
            }

            int[] factors = new int[count];

            int index = 0;
            for (int i = 1; i <= n; i++) {
                if (n % i == 0)
                    factors[index++] = i;
            }

            return factors;
        }

        public static int sum(int[] arr) {
            int s = 0;
            for (int x : arr)
                s += x;
            return s;
        }

        public static int product(int[] arr) {
            int p = 1;
            for (int x : arr)
                p *= x;
            return p;
        }

        public static double sumOfSquares(int[] arr) {
            double s = 0;
            for (int x : arr)
                s += Math.pow(x, 2);
            return s;
        }

        // ----------- NATURAL SUM METHODS -----------

        public static int recursiveSum(int n) {
            if (n == 1)
                return 1;
            return n + recursiveSum(n - 1);
        }

        public static int formulaSum(int n) {
            return n * (n + 1) / 2;
        }

        // ----------- MAIN METHOD -----------

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Choose Option:");
            System.out.println("1. Factors Program");
            System.out.println("2. Natural Sum Program");

            int choice = sc.nextInt();

            if (choice == 1) {
                // Factors Program
                System.out.print("Enter a number: ");
                int n = sc.nextInt();

                int[] factors = getFactors(n);

                System.out.print("Factors: ");
                for (int x : factors)
                    System.out.print(x + " ");

                System.out.println("\nSum: " + sum(factors));
                System.out.println("Product: " + product(factors));
                System.out.println("Sum of Squares: " + sumOfSquares(factors));

            } else if (choice == 2) {
                // Natural Sum Program
                System.out.print("Enter n: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Not a natural number");
                    return;
                }

                int rec = recursiveSum(n);
                int form = formulaSum(n);

                System.out.println("Sum using recursion: " + rec);
                System.out.println("Sum using formula: " + form);

                if (rec == form)
                    System.out.println("Both results are correct.");
                else
                    System.out.println("Results do not match.");
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

