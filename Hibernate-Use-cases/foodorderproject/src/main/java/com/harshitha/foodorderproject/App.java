package com.harshitha.foodorderproject;


import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderDAO dao = new OrderDAO();

        int choice;

        do {

            System.out.println("\n===== ONLINE FOOD ORDERING SYSTEM =====");
            System.out.println("1. Place Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Search Order");
            System.out.println("4. Update Order");
            System.out.println("5. Cancel Order");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Order ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Customer Name: ");
                String cname = sc.nextLine();

                System.out.print("Food Item: ");
                String food = sc.nextLine();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                System.out.print("Total Amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("Order Date: ");
                String date = sc.nextLine();

                System.out.print("Order Status: ");
                String status = sc.nextLine();

                dao.save(new FoodOrder(
                        id,
                        cname,
                        food,
                        qty,
                        amount,
                        date,
                        status));

                break;

            case 2:

                dao.getAllOrders();
                break;

            case 3:

                System.out.print("Enter Order ID: ");
                dao.getOrderById(sc.nextInt());

                break;

            case 4:

                System.out.print("Order ID: ");
                id = sc.nextInt();
                sc.nextLine();

                System.out.print("Customer Name: ");
                cname = sc.nextLine();

                System.out.print("Food Item: ");
                food = sc.nextLine();

                System.out.print("Quantity: ");
                qty = sc.nextInt();

                System.out.print("Total Amount: ");
                amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("Order Date: ");
                date = sc.nextLine();

                System.out.print("Order Status: ");
                status = sc.nextLine();

                dao.updateOrder(
                        id,
                        cname,
                        food,
                        qty,
                        amount,
                        date,
                        status);

                break;

            case 5:

                System.out.print("Enter Order ID: ");
                dao.deleteOrder(sc.nextInt());

                break;

            case 6:

                System.out.println("Thank You");
                break;

            default:

                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}