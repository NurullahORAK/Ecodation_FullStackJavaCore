package com.nurullahorak.tutorialsCore_3.same;

public class Health {

    static void main() {
        Doctor doctor = new Doctor();

        System.out.println(doctor.publicData);
        //System.out.println(person.privateData);
        System.out.println(doctor.protectedData);
        System.out.println(doctor.defaultData);
    }
}
