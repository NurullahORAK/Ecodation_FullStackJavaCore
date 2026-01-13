package com.nurullahorak.tutorialsCore_3;

/*
 ============================================================================
 1️⃣ CONSTRUCTOR NEDİR?
 ----------------------------------------------------------------------------
 - Nesne (object) oluşturulurken OTOMATİK çalışan özel bir metottur
 - Sınıf adıyla AYNI isme sahiptir
 - Return type YOKTUR (void bile yazılmaz)
 - new anahtar kelimesiyle tetiklenir
*/

/*
 =============================================================================
   CONSTRUCTOR (YAPICI METOT) — SIFIRDAN, MÜHENDİS BAKIŞ AÇISIYLA
   + EKRAN ÇIKTILI (PRINT'li) ÖRNEKLER
 =============================================================================

   ANA FELSEFE
   -----------
   "Bir nesne, GEÇERSİZ halde var olmamalıdır."
   Constructor = nesnenin doğum kapısıdır.
   Kurallara uymayan nesne DOĞMAZ.
*/

/*
 =============================================================================
 1️⃣ DOĞRU TASARIM — CONSTRUCTOR İLE GÜVENLİ NESNE
 =============================================================================
*/
class User {

    private final String email; // boş olamaz
    private final int age;      // negatif olamaz

    public User(String email, int age) {

        // 🔴 VALIDATION (FAIL FAST)
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("❌ Email boş olamaz");
        }

        if (age < 0) {
            throw new IllegalArgumentException("❌ Age negatif olamaz");
        }

        // 🟢 Kurallar sağlandı → güvenli nesne
        this.email = email;
        this.age = age;

        // 📢 EKRAN ÇIKTISI
        System.out.println("✅ User başarıyla oluşturuldu");
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }
}

/*
 =============================================================================
 2️⃣ KÖTÜ TASARIM — CONSTRUCTOR YOK / KURALSIZ NESNE
 =============================================================================
*/
class BadUser {
    String email;
    int age;

    public BadUser() {
        System.out.println("⚠️ BadUser oluşturuldu (kuralsız)");
    }
}

/*
 =============================================================================
 3️⃣ TEST / MAIN — EKRAN ÇIKTILI SENARYOLAR
 =============================================================================
*/
public class _14_2_4_User {
    public static void main(String[] args) {

        System.out.println("====== SENARYO 1: DOĞRU KULLANIM ======");
        User user1 = new User("ali@mail.com", 25);
        System.out.println("Email: " + user1.getEmail());
        System.out.println("Age  : " + user1.getAge());

        System.out.println("\n====== SENARYO 2: HATALI VERİ (FAIL FAST) ======");
        try {
            User user2 = new User("", -5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n====== SENARYO 3: KÖTÜ TASARIM (BAD USER) ======");
        BadUser badUser = new BadUser();
        badUser.email = null;
        badUser.age = -10;

        System.out.println("BadUser email: " + badUser.email);
        System.out.println("BadUser age  : " + badUser.age);

        System.out.println("\n====== SENARYO 4: HATA GEÇ PATLAR ======");
        try {
            sendEmail(badUser);
        } catch (NullPointerException e) {
            System.out.println("❌ Sistem geç patladı: " + e);
        }
    }

    // Sistem içinde bir yer
    static void sendEmail(BadUser user) {
        // email null olduğu için burada patlar
        System.out.println("Mail gönderiliyor: " + user.email.toLowerCase());
    }
}

/*
 =============================================================================
 4️⃣ BEKLENEN EKRAN ÇIKTISI
 =============================================================================

====== SENARYO 1: DOĞRU KULLANIM ======
✅ User başarıyla oluşturuldu
Email: ali@mail.com
Age  : 25

====== SENARYO 2: HATALI VERİ (FAIL FAST) ======
❌ Email boş olamaz

====== SENARYO 3: KÖTÜ TASARIM (BAD USER) ======
⚠️ BadUser oluşturuldu (kuralsız)
BadUser email: null
BadUser age  : -10

====== SENARYO 4: HATA GEÇ PATLAR ======
❌ Sistem geç patladı: java.lang.NullPointerException
*/

/*
 =============================================================================
 5️⃣ MÜHENDİS ÇIKARIMI (ÇOK KRİTİK)
 =============================================================================

 ✔ Constructor varsa:
   - Hata erken çıkar
   - Nesneye güvenilir
   - Debug kolay

 ❌ Constructor yoksa:
   - Nesne bozuk dolaşır
   - Hata alakasız yerde patlar
   - Sistem kararsızlaşır

 =============================================================================
 🔑 TEK CÜMLELİK ALTIN KURAL
 -----------------------------------------------------------------------------
 "Constructor yazmak, hatayı erken satın almaktır;
  yazmamak, faiziyle ödemektir."
 =============================================================================
*/
