package com.nurullahorak.tutorialsCore_3;
// Paket tanımı: sınıfların ait olduğu namespace (klasör yapısı)

import java.io.IOException;
// IOException → CHECKED Exception
// Derleme zamanında kontrol edilir
// Ya try-catch ya da throws ZORUNLUDUR


// ================= CUSTOM (ÖZEL) EXCEPTION =================
class NurullahOrak extends RuntimeException {
    // RuntimeException'dan türediği için UNCHECKED exception olur
    // Java bunu derleme zamanında zorunlu kılmaz
    // Programcı hatası / iş kuralı hataları için kullanılır

    private String message;
    // Exception mesajını tutar (zorunlu değil, okunabilirlik için)

    public NurullahOrak(String message) {
        super(message);
        // RuntimeException constructor'ına mesaj gönderilir
        // e.getMessage() ile bu mesaj alınabilir
    }
}


/*
==================== ÖNEMLİ İPUÇLARI ====================

1️⃣ Exception (Checked)
- Compile-time'da kontrol edilir
- try-catch veya throws ZORUNLU
- Genelde dış sistem hataları
  (dosya, veritabanı, network)
- Örnek: IOException, SQLException

2️⃣ RuntimeException (Unchecked)
- Compile-time'da kontrol edilmez
- try-catch / throws ZORUNLU DEĞİL
- Programcı hataları
- Örnek: NullPointerException, ArithmeticException

ALTIN KURAL:
→ Java, senin hatanı RuntimeException yapar
→ Sistem hatalarını Exception yapar

=========================================================
*/

/*
Exception → checked, zorunlu kontrol

RuntimeException → unchecked, programcı hatası

throw → hatayı fırlatır

throws → hatayı bildirir

finally → HER ZAMAN ÇALIŞIR

throw varsa → alt satırlar çalışmaz
 */

// ================= ANA SINIF =================
public class _12_1_Exception {

    public static void count()
            throws ArithmeticException, IOException, ClassNotFoundException {
        // throws → Bu metot hatayı KENDİSİ YAKALAMIYOR
        // Çağıran metoda veya JVM'ye sorumluluğu atıyor
        // ArithmeticException UNCHECKED olmasına rağmen yazılabilir (zorunlu değil)

        int sayi = 10;
        // Basit değişken, exception ile doğrudan alakalı değil

        try {
            // Hata çıkma ihtimali olan kodlar buraya yazılır

            int result = 10 / 0;
            // ArithmeticException FIRLATILIR (sıfıra bölme)
            // Compile-time'da hata yok, Runtime'da patlar

            System.out.println(result);
            // ❌ ÇALIŞMAZ (üst satır exception üretir)

        } catch (ArithmeticException e) {
            // ArithmeticException yakalandı
            // UNCHECKED exception olmasına rağmen yakalanabilir

            // e.printStackTrace();
            // Açık olsaydı detaylı hata çıktısı basılırdı

            // throw new ArithmeticException("...");
            // Standart exception tekrar fırlatma (kapalı)

            // CUSTOM (ÖZEL) EXCEPTION FIRLATILIYOR
            throw new NurullahOrak(
                    "Özel exception: Burada sayıyı sıfıra nasıl bölersin"
            );
            // Hata yakalandı ama BASTIRILMADI
            // Daha anlamlı bir exception ile tekrar fırlatıldı
        } finally {
            // finally → HATA OLSA DA OLMASA DA ÇALIŞIR
            // throw olsa bile çalışır

            System.out.println("database.close()");
            // Kaynak kapatma (veritabanı)

            System.out.println("socket.close()");
            // Network bağlantısı kapatma

            System.out.println("scanner.close()");
            // Scanner / stream kapatma
        }

        System.out.println("son satır");
        // ❌ ÇALIŞMAZ
        // Çünkü catch içinde throw var
        // Metot burada patlar
    }


    // ================= MAIN METOD =================
    static void main() throws IOException, ClassNotFoundException {
        // main metodu exception'ları yakalamıyor
        // JVM'ye bırakıyor

        count();
        // count() çağrılır
        // NurullahOrak (RuntimeException) fırlatılır
        // finally çalışır
        // Program stack trace basarak SONLANIR
    }
}
