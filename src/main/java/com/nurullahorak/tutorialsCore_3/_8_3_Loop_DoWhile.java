package com.nurullahorak.tutorialsCore_3;

public class _8_3_Loop_DoWhile {
    static void main() {
        // For
        System.out.println("\n====== For ======");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }


        // While
        System.out.println("\n====== While ======");
        int a = 1;
        while (a <= 10) {
            System.out.print(a + " ");
            a++;
        }

        // Do-While
        System.out.println("\n====== Do-While ======");
        int b = 1;
        do {
            System.out.print(b + " ");
            b++;
        } while (b <= -10);
    }
}
