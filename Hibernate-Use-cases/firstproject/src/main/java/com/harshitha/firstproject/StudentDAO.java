package com.harshitha.firstproject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class StudentDAO {

    private SessionFactory sessionFactory;

    public StudentDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    // CREATE
    public void save(Student s) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(s);

        tx.commit();
        session.close();

        System.out.println("Student inserted successfully!");
    }

    // READ ALL
    public void getAllStudents() {

        Session session = getSession();

        Query<Student> query =
                session.createQuery("from Student", Student.class);

        List<Student> students = query.list();

        System.out.println("\n===== STUDENT DETAILS =====");

        for (Student s : students) {

            System.out.println(
                    "\nStudent ID   : " + s.getStudentId() +
                    "\nStudent Name : " + s.getStudentName() +
                    "\nEmail        : " + s.getEmail() +
                    "\nCourse       : " + s.getCourse() +
                    "\nAge          : " + s.getAge());
        }

        session.close();
    }

    // READ BY ID
    public void getStudentById(int id) {

        Session session = getSession();

        Student s = session.get(Student.class, id);

        if (s != null) {

            System.out.println(
                    "\nStudent ID   : " + s.getStudentId() +
                    "\nStudent Name : " + s.getStudentName() +
                    "\nEmail        : " + s.getEmail() +
                    "\nCourse       : " + s.getCourse() +
                    "\nAge          : " + s.getAge());

        } else {

            System.out.println("Student not found");
        }

        session.close();
    }

    // UPDATE
    public void updateStudent(int id,
                              String name,
                              String email,
                              String course,
                              int age) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class, id);

        if (s != null) {

            s.setStudentName(name);
            s.setEmail(email);
            s.setCourse(course);
            s.setAge(age);

            session.merge(s);

            System.out.println("Student updated successfully");
        } else {
            System.out.println("Student not found");
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteStudent(int id) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class, id);

        if (s != null) {

            session.remove(s);

            System.out.println("Student deleted successfully");
        } else {

            System.out.println("Student not found");
        }

        tx.commit();
        session.close();
    }
}