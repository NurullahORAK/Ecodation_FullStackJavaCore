package com.nurullahorak.tutorialsCore_3.oop_2_extend;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//LOMBOK
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class PersonDto {
    // Field
    private String firstName;
    private String lastName;
    private String userName;
    private String password;

    //Method
    public void fullName() {
        System.out.println(this.firstName + " " + this.lastName);
    }

    //toString

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
