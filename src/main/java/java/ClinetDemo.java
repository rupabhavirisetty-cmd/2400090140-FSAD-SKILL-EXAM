package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Project p = new Project();
        p.setName("AI Project");
        p.setDescription("Hibernate Demo");
        p.setDate(new Date());
        p.setStatus("Completed");

        int id = (int) session.save(p);
        tx.commit();

        System.out.println("Inserted ID: " + id);

        // FETCH
        Project pr = session.get(Project.class, id);
        System.out.println("Project Name: " + pr.getName());
        System.out.println("Status: " + pr.getStatus());

        session.close();
    }
}