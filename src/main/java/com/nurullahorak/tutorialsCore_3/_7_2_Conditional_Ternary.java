package com.nurullahorak.tutorialsCore_3;

public class _7_2_Conditional_Ternary {
    static void main() {
        //1. Yol
        /*int a=9;
        if (a<0){
            System.out.println("number is negative");
        }else {
            System.out.println("number is positive");
        }*/

        // 2.Yol
        int a = 9;
        String result = (a < 0) ? "Number is negative" : "Number is positive";
        System.out.println(result);

    }
}
