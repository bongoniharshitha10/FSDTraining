package com.harshitha.employeeproject;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\nEMPLOYEE MANAGEMENT");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Department: ");
                String dept = sc.nextLine();

                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Joining Date: ");
                String date = sc.nextLine();

                dao.save(new Employee(
                        id,
                        name,
                        dept,
                        salary,
                        date));

                break;

            case 2:

                dao.getAllEmployees();
                break;

            case 3:

                System.out.print("Enter Employee ID: ");
                dao.getEmployeeById(sc.nextInt());

                break;

            case 4:

                System.out.print("Employee ID: ");
                id = sc.nextInt();
                sc.nextLine();

                System.out.print("New Name: ");
                name = sc.nextLine();

                System.out.print("New Department: ");
                dept = sc.nextLine();

                System.out.print("New Salary: ");
                salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("New Joining Date: ");
                date = sc.nextLine();

                dao.updateEmployee(
                        id,
                        name,
                        dept,
                        salary,
                        date);

                break;

            case 5:

                System.out.print("Enter Employee ID: ");
                dao.deleteEmployee(sc.nextInt());

                break;

           
            default:

                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}