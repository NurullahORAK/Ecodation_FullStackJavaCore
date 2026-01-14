package com.nurullahorak.tutorialsCore_3;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//LOMBOK
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

// PERSON
abstract public class PersonDto {
    // Field
    private String firstName;
    private String lastName;
    private String userName;
    private String password;

    // Method
    public void fullName() {
        System.out.println(this.firstName + " " + this.lastName);
    }

    // Gövdesiz metot
    abstract void passwordGenerate();

    // ToString
    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", username='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
