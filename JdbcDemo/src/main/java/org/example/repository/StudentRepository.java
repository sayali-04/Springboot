package org.example.repository;

import org.example.model.Student;

import java.sql.*;

public class StudentRepository {

    String url = "jdbc:mysql://localhost:3306/student_db";
    String username="root";
    String password="MySql@1234";

    public void createUser(){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);

            Statement stmt = conn.createStatement();

            String sql="Insert INTO students(name,email,age) VALUES('Sayali','sayali@gmail.com',22)";

            int result=stmt.executeUpdate(sql);

            if(result==1){
                System.out.println("Creation operation successful");
            }else{
                System.out.println("Creation Operation Failed");
            }

            conn.close();
        }
        catch(Exception e){
            System.out.println("Database connection failed");
            e.printStackTrace();

        }

    }

    public void updateUser(){

        try{
            Connection conn = DriverManager.getConnection(url,username,password);

            Statement stmt = conn.createStatement();

            String sql="UPDATE students SET age=23 WHERE id=1";

            int result=stmt.executeUpdate(sql);

            if(result==1){
                System.out.println("Update operation successful");
            }else{
                System.out.println("Update Operation Failed");
            }

            conn.close();
        }
        catch(Exception e){
            System.out.println("Database connection failed");
            e.printStackTrace();

        }

    }
    public void deleteUser(){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);

            Statement stmt = conn.createStatement();

            String sql="DELETE FROM students WHERE id=1";

            int result=stmt.executeUpdate(sql);

            if(result==1){
                System.out.println("Deletion operation successful");
            }else{
                System.out.println("Deletion Operation Failed");
            }

            conn.close();
        }
        catch(Exception e){
            System.out.println("Database connection failed");
            e.printStackTrace();

        }
    }

    public void getUserById(){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);

            Statement stmt = conn.createStatement();

            String sql="SELECT id,name,email,age FROM students WHERE id=2";

            ResultSet resultSet=stmt.executeQuery(sql);

            resultSet.next();

            Student student=mapRow(resultSet);

            System.out.println(student);

            conn.close();
        }
        catch(Exception e){
            System.out.println("Database connection failed");
            e.printStackTrace();

        }
    }

    public void simpleCRUD(){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);

            Statement stmt = conn.createStatement();

            String sql="SELECT id,name,email,age FROM students WHERE id=2";

            boolean result =stmt.execute(sql);
            if(result==true){
                ResultSet resultSet=stmt.getResultSet();
            }else{
                int rowaffected= stmt.getUpdateCount();
            }



            conn.close();
        }
        catch(Exception e){
            System.out.println("Database connection failed");
            e.printStackTrace();

        }
    }


    public Student mapRow(ResultSet resultSet) throws SQLException {
        Student student=new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));

        return student;


    }

}
