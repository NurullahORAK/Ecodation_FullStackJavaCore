package com.nurullahorak.tutorialsCore_3;

public class _9_3_Cast {
    static void main() {
        // String ==> Integer dönüştür
        String data1 = "4";
        int data2 = Integer.valueOf(data1);
        int data3 = 16;

        System.out.println(data1 + data3);
        System.out.println(data2 + data3);

        // Integer ==> String
        int data4 = 4;
        String data5 = String.valueOf(data4);
        System.out.println(data5 + data3);


        // Diğer örnekler


        // ===============================
        // String -> int / Integer
        // ===============================

        System.out.println("=== String -> int / Integer Dönüşümleri ===");

        // 1️⃣ Integer.parseInt()
        String s1 = "4";
        int i1 = Integer.parseInt(s1);
        System.out.println("Integer.parseInt(\"4\") = " + i1);

        // 2️⃣ Integer.valueOf()
        String s2 = "5";
        Integer i2 = Integer.valueOf(s2);
        System.out.println("Integer.valueOf(\"5\") = " + i2);

        // Autoboxing
        int i3 = Integer.valueOf("6");
        System.out.println("Autoboxing Integer.valueOf(\"6\") -> int = " + i3);

        // 3️⃣ new Integer() (Kullanma)
        Integer i4 = new Integer("7");
        System.out.println("new Integer(\"7\") = " + i4);

        // 4️⃣ parseInt() radix (taban)
        int binary = Integer.parseInt("1010", 2);
        System.out.println("Integer.parseInt(\"1010\", 2) = " + binary);

        int hex = Integer.parseInt("A", 16);
        System.out.println("Integer.parseInt(\"A\", 16) = " + hex);

        // 5️⃣ valueOf() radix
        Integer radixValue = Integer.valueOf("1010", 2);
        System.out.println("Integer.valueOf(\"1010\", 2) = " + radixValue);


        // ===============================
        // int -> String
        // ===============================

        System.out.println("\n=== int -> String Dönüşümleri ===");

        int number = 8;

        // 6️⃣ String.valueOf()
        String str1 = String.valueOf(number);
        System.out.println("String.valueOf(8) = \"" + str1 + "\"");

        // 7️⃣ Integer.toString()
        String str2 = Integer.toString(number);
        System.out.println("Integer.toString(8) = \"" + str2 + "\"");

        // 8️⃣ String birleştirme
        String str3 = "" + number;
        System.out.println("\"\" + 8 = \"" + str3 + "\"");


        // ===============================
        // String -> Diğer Sayı Tipleri
        // ===============================

        // Double
        double d1 = Double.parseDouble("3.14");
        System.out.println("Double.parseDouble(\"3.14\") = " + d1);

        Double d2 = Double.valueOf("3.14");
        System.out.println("Double.valueOf(\"3.14\") = " + d2);

        // Long
        long l1 = Long.parseLong("123");
        System.out.println("Long.parseLong(\"123\") = " + l1);

        // Float
        float f1 = Float.parseFloat("2.5");
        System.out.println("Float.parseFloat(\"2.5\") = " + f1);
    }
}
