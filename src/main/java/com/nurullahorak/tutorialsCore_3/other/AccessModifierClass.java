package com.nurullahorak.tutorialsCore_3.other;

import com.nurullahorak.tutorialsCore_3.same.Doctor;

public class AccessModifierClass {
    static void main() {
        Doctor doctor = new Doctor();

        System.out.println(doctor.publicData);
        //System.out.println(person.privateData);
        //System.out.println(person.protectedData);
        //System.out.println(person.defaultData);
    }
}
