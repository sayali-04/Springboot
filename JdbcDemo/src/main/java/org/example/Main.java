package org.example;

import org.example.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();
//        studentRepository.createUser();
//        studentRepository.updateUser();
//        studentRepository.deleteUser();
          studentRepository.getUserById();




    }
}

//jdbc:mysql://localhost:3306/