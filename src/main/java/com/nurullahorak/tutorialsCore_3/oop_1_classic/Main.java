package com.nurullahorak.tutorialsCore_3.oop_1_classic;

public class Main {
    static void main() {

        //STUDENT
        Student student = new Student();
        student.setFirstName("Nurullah");
        student.setLastName("Orak");
        student.setUserName("nurllahOrk");
        System.out.println(student);
        student.fullName();
        student.create(student); //create
        student.read(1); //read
        student.update(1, student); //update
        student.delete(1); //delete

        System.out.println("***********************************");

        // TEACHER
        Teacher teacher = new Teacher();
        teacher.setFirstName("Öğretmen adı-1");
        teacher.setLastName("Öğretmen soyadı-1");
        teacher.setUsername("Öğretmen kullanıcı adı-1");
        System.out.println(teacher);
        teacher.fullName();  //fullName
        teacher.create(teacher); //create
        teacher.read(2); //read
        teacher.update(2, teacher); //update
        teacher.delete(2); //delete
    }
}
