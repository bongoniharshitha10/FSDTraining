package com.harshitha.foodorderproject;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class OrderDAO {

    private SessionFactory sessionFactory;

    public OrderDAO() {
        sessionFactory = Utility.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    // CREATE
    public void save(FoodOrder o) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(o);

        tx.commit();
        session.close();

        System.out.println("Order Added Successfully");
    }

    // READ ALL
    public void getAllOrders() {

        Session session = getSession();

        Query<FoodOrder> query =
                session.createQuery("from Order", 	FoodOrder.class);

        List<FoodOrder> orders = query.list();

        for (FoodOrder o : orders) {

            System.out.println("\nOrder ID : " + o.getOrderId());
            System.out.println("Customer Name : " + o.getCustomerName());
            System.out.println("Food Item : " + o.getFoodItem());
            System.out.println("Quantity : " + o.getQuantity());
            System.out.println("Total Amount : " + o.getTotalAmount());
            System.out.println("Order Date : " + o.getOrderDate());
            System.out.println("Order Status : " + o.getOrderStatus());
        }

        session.close();
    }

    // READ BY ID
    public void getOrderById(int id) {

        Session session = getSession();

        FoodOrder o = session.get(FoodOrder.class, id);

        if (o != null) {

            System.out.println("\nOrder ID : " + o.getOrderId());
            System.out.println("Customer Name : " + o.getCustomerName());
            System.out.println("Food Item : " + o.getFoodItem());
            System.out.println("Quantity : " + o.getQuantity());
            System.out.println("Total Amount : " + o.getTotalAmount());
            System.out.println("Order Date : " + o.getOrderDate());
            System.out.println("Order Status : " + o.getOrderStatus());

        } else {
            System.out.println("Order Not Found");
        }

        session.close();
    }

    // UPDATE
    public void updateOrder(int id,
                            String customerName,
                            String foodItem,
                            int quantity,
                            double totalAmount,
                            String orderDate,
                            String orderStatus) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        FoodOrder o = session.get(FoodOrder.class, id);

        if (o != null) {

            o.setCustomerName(customerName);
            o.setFoodItem(foodItem);
            o.setQuantity(quantity);
            o.setTotalAmount(totalAmount);
            o.setOrderDate(orderDate);
            o.setOrderStatus(orderStatus);

            session.merge(o);

            System.out.println("Order Updated Successfully");
        } else {
            System.out.println("Order Not Found");
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteOrder(int id) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        FoodOrder o = session.get(FoodOrder.class, id);

        if (o != null) {

            session.remove(o);

            System.out.println("Order Deleted Successfully");
        } else {
            System.out.println("Order Not Found");
        }

        tx.commit();
        session.close();
    }
}