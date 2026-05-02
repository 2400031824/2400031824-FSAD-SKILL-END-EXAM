package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {

    // Build SessionFactory once and reuse
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    // -------------------------------------------------------
    // I. INSERT a new Course record
    // -------------------------------------------------------
    public static int insertCourse(Course course) {
        Session session = sessionFactory.openSession();
        Transaction tx  = null;
        int generatedId = 0;

        try {
            tx = session.beginTransaction();
            generatedId = (int) session.save(course);
            tx.commit();
            System.out.println("\n[INSERT] Course saved successfully! Generated ID = " + generatedId);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[INSERT] Error: " + e.getMessage());
        } finally {
            session.close();
        }
        return generatedId;
    }

    // -------------------------------------------------------
    // II. VIEW a Course record by ID
    // -------------------------------------------------------
    public static Course viewCourseById(int id) {
        Session session = sessionFactory.openSession();
        Course  course  = null;

        try {
            course = session.get(Course.class, id);
            if (course != null) {
                System.out.println("\n[VIEW] Record found:");
                System.out.println(course);
            } else {
                System.out.println("\n[VIEW] No record found for ID = " + id);
            }
        } catch (Exception e) {
            System.err.println("[VIEW] Error: " + e.getMessage());
        } finally {
            session.close();
        }
        return course;
    }

    // -------------------------------------------------------
    // MAIN – Demo: Insert then View
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  FSAD End Exam – Hibernate Demo");
        System.out.println("  Database : fsadendexam");
        System.out.println("  Package  : com.klef.fsad.exam");
        System.out.println("========================================");

        // ---- I. INSERT ----
        Course newCourse = new Course(
                "Full Stack Application Development",
                "Covers front-end, back-end, databases and deployment techniques.",
                LocalDate.of(2024, 7, 15),
                "Active",
                "6 Months",
                "Dr. K. Rajendra Prasad",
                4
        );

        int savedId = insertCourse(newCourse);

        // ---- II. VIEW by ID ----
        System.out.println("\n--- Retrieving the inserted record by ID ---");
        viewCourseById(savedId);

        // Optional: view another existing record (ID = 1)
        System.out.println("\n--- Retrieving record with ID = 1 ---");
        viewCourseById(1);

        sessionFactory.close();
        System.out.println("\n[DONE] Application finished.");
    }
}
