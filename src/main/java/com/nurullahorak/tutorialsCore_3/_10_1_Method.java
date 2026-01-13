package com.nurullahorak.tutorialsCore_3;

public class _10_1_Method {
    /* Daha az kod demektir, veri tekrarını azaltmak demektir.*/


    // 1-) returnsuz ve parametresiz
    public static void returnsuzParametresiz() {
        System.out.println("returnsuz Parametresiz");
    }

    // 2-) returnsuz ve parametresiz
    public static void returnsuzParametreli(String name, String surname) {
        System.out.println("returnsuz Parametreli: " + name.concat(" ").concat(surname));
    }

    // 3-) returnlu ve parametresiz
    public static String returnluParametresiz() {
        return "returnlu Parametresiz";
    }

    // 4-) returnlu ve parametresiz
    public static int returnluParametreli(int number1, int number2) {
        return number1 * number2;
    }

    // ----------------****************------------------

    public static void Isim() {
        System.out.println("Hello i am NURULLAH ");
    }

    public static void Age(int age) {
        System.out.println("I am " + age + " years old");
    }

    public static String Job() {
        return "I am Software Engineer ";
    }

    public static int Salary(int month, int year) {
        year = month * 12;
        return year;
    }

    static void main() {
        returnsuzParametresiz();
        returnsuzParametreli("Hamit", "Mızrak");

        String data3 = returnluParametresiz();
        System.out.println(data3);

        int data4 = returnluParametreli(3, 51);
        System.out.println(data4);
//--------------**************---------------
        Isim();
        Age(24);
        String job = Job();
        System.out.println(job);
        int salary = Salary(32000, 12);
        System.out.println(salary);

    }
}
