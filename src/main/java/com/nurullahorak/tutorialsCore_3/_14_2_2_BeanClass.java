package com.nurullahorak.tutorialsCore_3;

// BEAN : POJO + CTOR + METHOD
public class _14_2_2_BeanClass {

    //Field
    private String name;
    private String surName;
    private int age;


    //Overloading
    //Constructor (parametresiz)

    public _14_2_2_BeanClass() {
    }

    //Constructor (parametreli)

    public _14_2_2_BeanClass(String name, String surName) {
        this.name = name;
        this.surName = surName;
    }

    //Constructor (parametreli)

    public _14_2_2_BeanClass(String name, String surName, int age) {
        this.name = name;
        this.surName = surName;
        this.age = age;
    }

    //METHOD
    public String fullName(){
        return name.concat(" ").concat(surName);
    }

    // GETTER and SETTER
    // Alt+Ins
    // Encapsulation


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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
