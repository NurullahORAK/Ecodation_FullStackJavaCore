package com.nurullahorak.tutorialsCore_3;

public class _10_2_MethodOrnekleri {
    // 1. Metot Nedir?
    // Belirli bir görevi gerçekleştiren, tekrar kullanılabilir kod bloklarıdır.

    // 2. Metot Tanımı – Genel Söz Dizimi:
    // erişimBelirteci geriDonusTipi metodAdi(parametreler) { ... }

    // --------------------------------------------------------------------------------

    // 1. Return'süz - Parametresiz Metot (void, parametresiz)
    public static void selamVer() {
        System.out.println("Merhaba! Bu bir parametresiz ve return olmayan metottur.");
    }

    // 2. Return'süz - Parametreli Metot
    public static void yaz(String mesaj) {
        System.out.println("Gelen mesaj: " + mesaj);
    }

    // 3. Return'lü - Parametresiz Metot
    public static int rastgeleSayi() {
        return 4; // sabit örnek :)
    }

    // 4. Return'lü - Parametreli Metot
    public static int topla(int a, int b) {
        return a + b;
    }

    // --------------------------------------------------------------------------------

    // 5. Static vs Non-Static Method

    // Static metot: Sınıf adıyla doğrudan çağrılabilir
    public static int karesi(int x) {
        return x * x;
    }

    // Non-static metot: Obje oluşturarak çağrılır
    public int kupu(int x) {
        return x * x * x;
    }

    // --------------------------------------------------------------------------------

    // 6. Overloading (Aşırı Yükleme)

    public static int carp(int a, int b) {
        return a * b;
    }

    public static double carp(double a, double b) {
        return a * b;
    }

    public static int carp(int a, int b, int c) {
        return a * b * c;
    }

    // --------------------------------------------------------------------------------


    // Ana metodumuz (programın başlangıç noktası)
    static void main() {

        // 1. Return'süz - Parametresiz
        selamVer();

        // 2. Return'süz - Parametreli
        yaz("Bu bir örnek mesajdır.");

        // 3. Return'lü - Parametresiz
        int sayi = rastgeleSayi();
        System.out.println("Rastgele sayı: " + sayi);

        // 4. Return'lü - Parametreli
        int toplam = topla(5, 7);
        System.out.println("Toplam: " + toplam);

        // 5. Static method çağrısı
        System.out.println("Karesi: " + karesi(6));

        // 6. Non-static method çağrısı
        _10_2_MethodOrnekleri ornek = new _10_2_MethodOrnekleri();
        System.out.println("Küpu: " + ornek.kupu(3));

        // 7. Overloading örnekleri
        System.out.println("Çarpma 2 int: " + carp(2, 3));
        System.out.println("Çarpma 2 double: " + carp(2.5, 3.5));
        System.out.println("Çarpma 3 int: " + carp(2, 3, 4));
    }
}


// --------------------------------------------------------------------------------

// 7. Return nedir?
// - Metot içinde işlem sonucu dışarıya geri döndürür
// - Void olmayan metotlarda kullanılır
// Yukarıdaki topla(), karesi(), carp() gibi örneklerde kullanılmıştır.

// --------------------------------------------------------------------------------

// 8. Parametre nedir?
// - Metotlara dışardan veri almayı sağlar
// Örneğin: topla(int a, int b) metodu 2 parametre alır.

// --------------------------------------------------------------------------------

// Mülakatta Çıkabilecek Sorular (yorum olarak)

/*
 * ❓ Method ile fonksiyon farkı:
 *    Java'da tüm fonksiyonlar class içinde olduğu için bunlara method denir.
 *
 * ❓ Static vs Non-static:
 *    Static => class adıyla çağrılır, nesne gerekmez
 *    Non-static => nesne oluşturularak çağrılır
 *
 * ❓ Overloading nedir?
 *    Aynı isimli, farklı parametreli birden fazla method tanımıdır.
 *
 * ❓ Method ile constructor farkı?
 *    Constructor: geri dönüş tipi yok, class ismiyle aynı olur, obje oluşurken çalışır.
 *    Method: her isim olabilir, geri dönüş tipi olur, istenildiğinde çağrılır.
 */

