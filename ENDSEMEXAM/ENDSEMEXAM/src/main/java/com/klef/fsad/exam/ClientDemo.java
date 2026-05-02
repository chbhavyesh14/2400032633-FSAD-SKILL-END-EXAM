package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 1. Insert Record
        Hospital h = new Hospital("Apollo", "Multi-speciality hospital", new Date(), "Active");
        session.save(h);

        tx.commit();
        System.out.println("Record Inserted with ID: " + h.getId());

        // 2. View Record by ID
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Hospital h2 = session2.get(Hospital.class, h.getId());

        if (h2 != null) {
            System.out.println("Hospital Details:");
            System.out.println("ID: " + h2.getId());
            System.out.println("Name: " + h2.getName());
            System.out.println("Description: " + h2.getDescription());
            System.out.println("Date: " + h2.getDate());
            System.out.println("Status: " + h2.getStatus());
        } else {
            System.out.println("Record not found!");
        }

        session.close();
        session2.close();
    }
}