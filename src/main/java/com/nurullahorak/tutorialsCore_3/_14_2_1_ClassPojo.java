package com.nurullahorak.tutorialsCore_3;

// POJO : Plain Old Java Object (Field + getter and setter)
// Sadece field'ı ve getter setter ı varsa biz buna POJO class diyoruz

public class _14_2_1_ClassPojo {

    //Field
    private String name;
    private String surName;
    private int number;

    // GETTER and SETTER
    // Alt+Ins
    //Encapsulation


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
