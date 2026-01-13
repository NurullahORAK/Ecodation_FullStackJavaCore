package com.nurullahorak.tutorialsCore_3;

public class _14_1_AccessModifier {

    // public Her yerde erişim vardır
    // private : Sadece aynı classlarda erişim vardır.
    /*
========================================
 JAVA ACCESS MODIFIERS (ERİŞİM BELİRLEYİCİLER)
========================================

Access Modifier:
Bir class, method veya değişkenin
NEREDEN ERİŞİLEBİLECEĞİNİ belirler.

Amaç:
- Encapsulation (Kapsülleme)
- Güvenli ve kontrollü kod
- Gereksiz erişimi engellemek
*/


/*
----------------------------------------
1) public
----------------------------------------
HER YERDEN ERİŞİLEBİLİR
- Aynı sınıf
- Aynı paket
- Farklı paket
- Subclass (extends olsun olmasın)
*/

    public class PublicExample {
        public int number = 10;
    }


/*
----------------------------------------
2) private
----------------------------------------
SADECE TANIMLANDIĞI SINIF İÇİNDEN ERİŞİLİR
- Aynı paket ❌
- Subclass ❌
- Farklı paket ❌
*/

    public class PrivateExample {
        private int age = 25;

        // Getter
        public int getAge() {
            return age;
        }

        // Setter
        public void setAge(int age) {
            if (age > 0) {
                this.age = age;
            }
        }
    }


/*
NOT:
Getter / Setter private değişkeni public YAPMAZ.
Sadece kontrollü erişim sağlar.
*/


/*
----------------------------------------
3) protected
----------------------------------------
- Aynı paket içindeki HER SINIF erişebilir
- Farklı pakette SADECE subclass erişebilir
*/

    public class Animal {
        protected String type = "Animal";
    }

    public class Dog extends Animal {
        void printType() {
            System.out.println(type); // ERİŞİLEBİLİR
        }
    }


/*
----------------------------------------
4) default (package-private)
----------------------------------------
HİÇBİR ŞEY YAZILMAZSA default olur

- Aynı paket ✅
- Farklı paket ❌
- Subclass olsa bile ❌
*/

    class DefaultExample {
        int id = 1; // default access
    }


/*
----------------------------------------
ÖZET TABLO (AKILDA KALSIN)
----------------------------------------

public     -> her yer
protected  -> paket + miras (extends)
default    -> sadece paket
private    -> sadece sınıf
*/


/*
----------------------------------------
EN DOĞRU PRATİK
----------------------------------------

class User {
    private int id;          // field'lar PRIVATE
    private String name;

    public int getId() {     // method'lar PUBLIC
        return id;
    }
}
*/

/*
Bu yapı:
- Güvenlidir
- Profesyoneldir
- Spring Boot / OOP standarttır
*/

}
