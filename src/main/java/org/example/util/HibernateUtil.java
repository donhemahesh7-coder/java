package org.example.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

            System.out.println("✅ SessionFactory created");

        } catch (Exception e) {
            System.err.println("❌ SessionFactory creation failed");
            e.printStackTrace();
        }
    }

    public static Session getSession() {
        return factory.openSession();
    }
}
