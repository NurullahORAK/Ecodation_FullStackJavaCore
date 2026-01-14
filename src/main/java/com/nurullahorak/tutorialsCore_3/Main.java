package com.nurullahorak.tutorialsCore_3;

import java.util.UUID;

public class Main {
    static void main() {
        // STUDENT
        PersonDto personDto = new TeacherDto();  //polymorhism
        //PersonDto personDto= new StudentDto();
        personDto.setFirstName("person adı-1");
        personDto.setLastName("person soyadı-1");
        personDto.setUserName("person kullanıcı adı-1");
        personDto.setPassword(UUID.randomUUID().toString());
        System.out.println(personDto);
        personDto.fullName();  //fullName(polymorphism)


        System.out.println("/////////////////////////");

        //STUDENT
        StudentDto student = new StudentDto();
        student.setStudentNumber(670);
        student.setFirstName("Nurullah");
        student.setLastName("Orak");
        student.setUserName("nurllahOrk");
        student.setPassword(UUID.randomUUID().toString());
        System.out.println(student);
        student.fullName(); // (polymorphism)
        student.passwordGenerate();
        student.create(student); //create
        student.read(1); //read
        student.update(1, student); //update
        student.delete(1); //delete

        System.out.println("***********************************");

        // TEACHER
        TeacherDto teacher = new TeacherDto();
        teacher.setTeacherNumber(12);
        teacher.setFirstName("Öğretmen adı-1");
        teacher.setLastName("Öğretmen soyadı-1");
        teacher.setUserName("Öğretmen kullanıcı adı-1");
        teacher.setPassword(UUID.randomUUID().toString());
        System.out.println(teacher);
        teacher.fullName();  //fullName
        student.passwordGenerate();
        teacher.create(teacher); //create
        teacher.read(2); //read
        teacher.update(2, teacher); //update
        teacher.delete(2); //delete
    }
}
