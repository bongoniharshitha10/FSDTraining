package com.harshitha.firstproject;

public class App {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s = new Student(
                102,
                "Rahul",
                "rahul@gmail.com",
                "CSE",
                22);
        Student s2 = new Student(
                103,
                "Siri",
                "siri@gmail.com",
                "CSE",
                19);

        dao.save(s);
        dao.save(s2);

        System.out.println("\n------ ALL STUDENTS ------");
        dao.getAllStudents();

        System.out.println("\n------ STUDENT BY ID ------");
        dao.getStudentById(102);

        System.out.println("\n------ UPDATE STUDENT ------");
        dao.updateStudent(
                102,
                "Rahul Kumar",
                "rahulkumar@gmail.com",
                "AIML",
                23);

        dao.getStudentById(102);

       
        System.out.println("\n------ DELETE STUDENT ------");
        dao.deleteStudent(102);

 
        System.out.println("\n------ AFTER DELETE ------");
        dao.getAllStudents();
    }
}