package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Ticket.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT RECORD
        Transaction tx = session.beginTransaction();

        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Movie Ticket");
        t.setStatus("Booked");
        t.setDate(new Date());

        session.save(t);

        tx.commit();
        System.out.println("Ticket Inserted Successfully");

        // UPDATE USING HQL
        session.beginTransaction();

        String hql = "update Ticket set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);
        query.setParameter(1,"Flight Ticket");
        query.setParameter(2,"Confirmed");
        query.setParameter(3,1);

        int result = query.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Records Updated : " + result);

        session.close();
        sf.close();
    }
}