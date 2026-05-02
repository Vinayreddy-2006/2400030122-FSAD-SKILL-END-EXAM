package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Transport t = new Transport();
        t.setId(1);
        t.setName("Bus");
        t.setDate(new Date());
        t.setStatus("Active");

        session.save(t);

        tx.commit();

        // HQL QUERY (NO WHERE)
        Query<Transport> q = session.createQuery("from Transport", Transport.class);
        List<Transport> list = q.list();

        for(Transport tr : list)
        {
            System.out.println(tr.getId()+" "+tr.getName()+" "+tr.getStatus());
        }

        session.close();
        sf.close();
    }
}