package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Open session
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert records using persistent object
        Invoice i1 = new Invoice(1,"Laptop Purchase","2026-03-12","Paid",55000);
        Invoice i2 = new Invoice(2,"Mobile Purchase","2026-03-13","Pending",20000);

        session.save(i1);
        session.save(i2);

        tx.commit();

        // View all records using HQL
        session.beginTransaction();

        Query<Invoice> q = session.createQuery("from Invoice", Invoice.class);

        List<Invoice> list = q.list();

        for(Invoice inv : list)
        {
            System.out.println(inv.getId()+" "
                    +inv.getName()+" "
                    +inv.getDate()+" "
                    +inv.getStatus()+" "
                    +inv.getAmount());
        }

        session.getTransaction().commit();

        session.close();
    }
}