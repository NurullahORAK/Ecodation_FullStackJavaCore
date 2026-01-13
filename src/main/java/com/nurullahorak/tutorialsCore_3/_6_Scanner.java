package com.nurullahorak.tutorialsCore_3;

import java.util.Scanner;

public class _6_Scanner {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String name, surname;
        System.out.println("Lütfen adınızı giriniz?");
        name = scanner.nextLine();
        System.out.println("Lütfen soyadınızı giriniz;");
        surname = scanner.nextLine();
        System.out.println("Adınız ve Soyadınız: " + name + " " + surname);
    }
}
