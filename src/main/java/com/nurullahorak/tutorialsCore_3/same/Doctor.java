package com.nurullahorak.tutorialsCore_3.same;

public class Doctor {
    public String publicData = "public verilerim";
    private String privateData = "private verilerim";
    protected String protectedData = "protected verilerim";
    String defaultData = "default verilerim";


    static void main() {
        Doctor doctor = new Doctor();

        System.out.println(doctor.publicData);
        System.out.println(doctor.privateData);
        System.out.println(doctor.protectedData);
        System.out.println(doctor.defaultData);
    }
}
