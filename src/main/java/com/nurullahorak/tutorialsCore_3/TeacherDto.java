package com.nurullahorak.tutorialsCore_3;

import com.nurullahorak.SpecialColor;
import lombok.Getter;
import lombok.Setter;

import java.util.Scanner;

//LOMBOK
@Getter
@Setter

public class TeacherDto extends PersonDto implements IDatabaseConnection<TeacherDto> {

    //FIELD
    private Integer teacherNumber;

    //CTOR
    public TeacherDto() {
    }

    //üst atadan gelen
    public TeacherDto(String firstName, String lastName, String userName, String password) {
        super(firstName, lastName, userName, password);
    }

    public TeacherDto(String firstName, String lastName, String userName, String password, Integer studentNumber) {
        super(firstName, lastName, userName, password);
        this.teacherNumber = studentNumber;
    }

    // TOSTRING
    @Override
    public String toString() {
        return "TeacherDto{" +
                "teacherNumber=" + teacherNumber +
                "} " + super.toString();
    }

    // PASSWORD GENERATE
    @Override
    void passwordGenerate() {
        System.out.print(SpecialColor.BLUE + "\nTeacher PasswordGenerate için size giriniz: " + SpecialColor.RESET);
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        String generate = PasswordUtil.generateMixedPassword(number);
        System.out.println("Eleman sayısı: " + number + " olan random şifre: " + SpecialColor.RED + generate + SpecialColor.RESET);
    }

    // CREATE
    @Override
    public void create(TeacherDto studentDto) {
        System.out.println("CREATE " + studentDto);
    }

    // READ
    @Override
    public void read(int id) {
        System.out.println("READ " + id + " nolu nesne okundu");
    }

    // UPDATE
    @Override
    public void update(int id, TeacherDto studentDto) {
        System.out.println(("UPDATE " + id + " nolu nesne güncelelnecek") + studentDto);
    }

    // DELETE
    @Override
    public void delete(int id) {
        System.out.println("DELETE " + id + " nolu nesne silindi");
    }

}//end Teacher
