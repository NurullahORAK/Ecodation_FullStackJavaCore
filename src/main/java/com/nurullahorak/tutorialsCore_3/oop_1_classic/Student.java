package com.nurullahorak.tutorialsCore_3.oop_1_classic;

public class Student implements IDatabaseConnection {
    // Field
    private String firstName;
    private String lastName;
    private String userName;

    //CTOR
    public Student() {
    }

    //CTOR
    public Student(String firstName, String lastName, String userName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
    }

    //Method
    public void fullName() {
        System.out.println(this.firstName + " " + this.lastName);
    }

    //toString
    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }

    //GETTER AND SETTER

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    // CREATE
    @Override
    public void create(Object o) {
        System.out.println("Kaydedildi " + o);
    }

    //FIND
    @Override
    public void read(int id) {
        System.out.println(id + " nolu nesne bulundu");
    }

    //UPDATE
    @Override
    public void update(int id, Object o) {
        System.out.println(id + " nolu nesne güncellendi");
    }

    //DELETE

    @Override
    public void delete(int id) {
        System.out.println(id + " nolu nesne silindi");
    }
    //end Student
}
