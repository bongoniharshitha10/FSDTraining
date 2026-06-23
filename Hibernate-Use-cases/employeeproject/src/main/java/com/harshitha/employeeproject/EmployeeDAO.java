package com.harshitha.employeeproject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EmployeeDAO {

    private SessionFactory sessionFactory;

    public EmployeeDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    public void save(Employee e) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(e);

        tx.commit();
        session.close();

        System.out.println("Employee Added Successfully");
    }

    public void getAllEmployees() {

        Session session = getSession();

        Query<Employee> query =
                session.createQuery("from Employee", Employee.class);

        List<Employee> employees = query.list();

        for (Employee e : employees) {

            System.out.println("\nEmployee ID : " + e.getEmployeeId());
            System.out.println("Employee Name : " + e.getEmployeeName());
            System.out.println("Department : " + e.getDepartment());
            System.out.println("Salary : " + e.getSalary());
            System.out.println("Joining Date : " + e.getJoiningDate());
        }

        session.close();
    }

    public void getEmployeeById(int id) {

        Session session = getSession();

        Employee e = session.get(Employee.class, id);

        if (e != null) {

            System.out.println("\nEmployee ID : " + e.getEmployeeId());
            System.out.println("Employee Name : " + e.getEmployeeName());
            System.out.println("Department : " + e.getDepartment());
            System.out.println("Salary : " + e.getSalary());
            System.out.println("Joining Date : " + e.getJoiningDate());

        } else {
            System.out.println("Employee Not Found");
        }

        session.close();
    }

    public void updateEmployee(int id,
                               String name,
                               String dept,
                               double salary,
                               String joiningDate) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Employee e = session.get(Employee.class, id);

        if (e != null) {

            e.setEmployeeName(name);
            e.setDepartment(dept);
            e.setSalary(salary);
            e.setJoiningDate(joiningDate);

            session.merge(e);

            System.out.println("Employee Updated Successfully");
        }

        tx.commit();
        session.close();
    }

    public void deleteEmployee(int id) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Employee e = session.get(Employee.class, id);

        if (e != null) {

            session.remove(e);

            System.out.println("Employee Deleted Successfully");
        }

        tx.commit();
        session.close();
    }
}