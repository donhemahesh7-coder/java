package org.example;

import entities.Student;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

public class App {

    public static void main(String[] args) {

        Student student = new Student();
        student.setName("Mahesh");

        Session session = HibernateUtil.getSession();
        session.beginTransaction();

        session.persist(student);

        session.getTransaction().commit();
        session.close();

        System.out.println("✅ Data inserted successfully");
    }
}
