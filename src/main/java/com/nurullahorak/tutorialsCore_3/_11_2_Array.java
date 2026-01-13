package com.nurullahorak.tutorialsCore_3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class _11_2_Array {
    // Kullanıcının verdiği sayıya kadar Rastgele sayıları toplayan bir java programını yazınız ?
    // Kullanıcıdan kaç tane sayı rastgele sayı almamız gerekiyor ?
    // Kullanıcıdan rastgele sayılar için üst sayı almamız gerekiyor ?
    // Kullanıcı eğer harf veya özel simge vermemesi gerekiyor ? (InputMismatchException)
    // Bu sayılar içindeki çift sayılar toplamı ?
    // Bu sayılar içindeki tek sayılar toplamı ?
    // Tip: int[], Random, if, for, metot, Scanner
    public static void sayilariUret(int[] dizi, Random random, int sinir) { // sayilar → int[] dizi parametresine atanır, random → Random random parametresine atanır, ustSinir → int sinir parametresine atanır
        for (int i = 0; i < dizi.length; i++) {
            dizi[i] = random.nextInt(sinir + 1);
        }
    }


    public static int toplamHesapla(int[] dizi) {
        int toplam = 0;
        for (int i = 0; i < dizi.length; i++) {
            toplam += dizi[i];
        }
        return toplam;
    }


    public static int ciftToplamHesapla(int[] dizi) {
        int toplam = 0;
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i] % 2 == 0) {
                toplam += dizi[i];
            }
        }
        return toplam;
    }


    public static int tekToplamHesapla(int[] dizi) {
        int toplam = 0;
        for (int i = 0; i < dizi.length; i++) {
            if (dizi[i] % 2 != 0) {
                toplam += dizi[i];
            }
        }
        return toplam;
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Üst sınırı giriniz: ");
        int sinir = scanner.nextInt();

        int[] sayilar = new int[sinir];


        sayilariUret(sayilar, random, sinir); //sayilar → int[] dizi parametresine atanır, random → Random random parametresine atanır, ustSinir → int sinir parametresine atanır


        int toplam = toplamHesapla(sayilar);
        int ciftToplam = ciftToplamHesapla(sayilar);
        int tekToplam = tekToplamHesapla(sayilar);


        System.out.println("\nÜretilen Sayılar:");
        for (int i = 0; i < sayilar.length; i++) {
            System.out.print(sayilar[i] + " ");
        }

        System.out.println("\nTüm sayıların toplamı: " + toplam);
        System.out.println("Çift sayıların toplamı: " + ciftToplam);
        System.out.println("Tek sayıların toplamı: " + tekToplam);
    }
}