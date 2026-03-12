package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record
        Ticket t = new Ticket("Login Issue","Open","12-03-2026");
        session.save(t);

        Ticket t2 = new Ticket("Payment Failed","Open","12-03-2026");
        session.save(t2);

        tx.commit();

        System.out.println("Ticket Inserted");

        // Update using HQL positional parameters

        session.beginTransaction();

        Query q = session.createQuery("update Ticket set name=?1,status=?2 where id=?3");

        q.setParameter(1,"Payment Issue");
        q.setParameter(2,"Closed");
        q.setParameter(3,1);

        int n = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Updated Records = "+n);

        session.close();
        sf.close();
    }
}