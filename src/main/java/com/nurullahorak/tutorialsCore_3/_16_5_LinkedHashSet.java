package com.nurullahorak.tutorialsCore_3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class _16_5_LinkedHashSet {

    // method static olarak oluşturulmadığı için psvm de nesne oluşturarak erişim sağlıyoruz.
    void dataSet() {
        // Listeler Sıfırdan(0) başlar saymaya
        Set<String> cityList = new LinkedHashSet<>();
        cityList.add("Bingöl");
        cityList.add("Bingöl");
        cityList.add("Malatya");
        cityList.add("Diyarbakır");
        cityList.add("Manisa");
        cityList.add("İstanbul");
        cityList.add("Ankara");
        cityList.add("Trabzon");

        //Hash code
        System.out.println("\nparmak izi: " + cityList.hashCode());

        // Var mı yokmu ?
        System.out.println("Var mı ? " + cityList.contains("Bingöl"));

        // Boş mu ?
        System.out.println("Boş mu ? " + cityList.isEmpty());

        // Iteratif
        System.out.println("=== ITERATIVE LOOP ===");
        for (int i = 0; i < cityList.size(); i++) {
            // SET get özelliği yoktur
            //System.out.print(cityList.get(i)+" ");
        }

        // istediğimiz indistekdei listeden elemanı sildi
        cityList.remove(0);

        // Listede bütün verileri temizledi
        //cityList.clear();

        // ForEach
        System.out.println("\n\n=== FOR EACH LOOP ===");
        for (String temp : cityList) {
            System.out.print(temp + " ");
        }

        // Iterator
        System.out.println("\n\n=== ITERATOR LOOP ===");
        Iterator iterator = cityList.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
    }

    static void main() {
        _16_5_LinkedHashSet data = new _16_5_LinkedHashSet();
        data.dataSet();
    }
}
