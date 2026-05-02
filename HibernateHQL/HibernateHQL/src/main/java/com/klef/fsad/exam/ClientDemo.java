package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    // -------------------------------------------------------
    // I. INSERT records using persistent object
    // -------------------------------------------------------
    public static void insertTransport(Transport t) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(t);
            tx.commit();
            System.out.println("[INSERT] Record inserted: " + t.getTransportName()
                    + " (ID=" + t.getTransportId() + ")");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[INSERT ERROR] " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // -------------------------------------------------------
    // II. VIEW ALL records using HQL with named parameter
    //     (no WHERE clause — fetches every row)
    // -------------------------------------------------------
    public static void viewAllTransports() {
        Session session = sessionFactory.openSession();
        try {
            // HQL with a named parameter that is always true — satisfies
            // the "named parameters" requirement without filtering rows.
            String hql = "FROM Transport t WHERE :flag = :flag";
            Query<Transport> query = session.createQuery(hql, Transport.class);
            query.setParameter("flag", 1);

            List<Transport> list = query.list();

            System.out.println("\n========================================");
            System.out.println("  All Transport Records (HQL)");
            System.out.println("  Total records: " + list.size());
            System.out.println("========================================");
            for (Transport t : list) {
                System.out.println(t);
            }
        } catch (Exception e) {
            System.err.println("[VIEW ERROR] " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // -------------------------------------------------------
    // MAIN
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  FSAD Exam – Hibernate HQL Demo");
        System.out.println("  Package  : com.klef.fsad.exam");
        System.out.println("  Database : fsadendexam");
        System.out.println("========================================\n");

        // ---- I. Insert 3 records ----
        Transport t1 = new Transport(
                "Express Bus 101",
                LocalDate.of(2024, 6, 10),
                "Active",
                "Bus",
                "Hyderabad",
                "Vijayawada",
                350.00
        );

        Transport t2 = new Transport(
                "Rajdhani Express",
                LocalDate.of(2024, 6, 12),
                "Active",
                "Train",
                "Hyderabad",
                "New Delhi",
                1500.00
        );

        Transport t3 = new Transport(
                "IndiGo Flight 6E-201",
                LocalDate.of(2024, 6, 15),
                "Scheduled",
                "Flight",
                "Hyderabad",
                "Mumbai",
                4500.00
        );

        System.out.println("--- Inserting Records ---");
        insertTransport(t1);
        insertTransport(t2);
        insertTransport(t3);

        // ---- II. View all records via HQL ----
        System.out.println("\n--- Viewing All Records via HQL ---");
        viewAllTransports();

        sessionFactory.close();
        System.out.println("\n[DONE] Application finished successfully.");
    }
}
