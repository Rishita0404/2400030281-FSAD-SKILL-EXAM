package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Service s = new Service();
        s.setName("Cloud Service");
        s.setDate(new Date());
        s.setStatus("Active");
        s.setDescription("Cloud Computing Service");

        session.save(s);

        tx.commit();

        System.out.println("Record Inserted");

        // HQL UPDATE
        session.beginTransaction();

        String hql = "update Service set name=:name, status=:status where id=:id";

        Query<?> q = session.createQuery(hql);
        q.setParameter("name", "System Maintenance Service");
        q.setParameter("status", "Completed");
        q.setParameter("date", "11-03-26");
        q.setParameter("id", 1);

        int rows = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Rows Updated: " + rows);

        session.close();
        sf.close();
    }
}