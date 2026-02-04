package com.darshan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Alien a=new Alien();
        a.setAname("Manja");
        a.setTech("C");


        Configuration config=new Configuration();
          config.addAnnotatedClass(com.darshan.Alien.class);
          config.configure("hibernate.cfg.xml");


        SessionFactory factory=config.buildSessionFactory();

        Session session=factory.openSession();

        Transaction transaction=session.beginTransaction();

        //Alien a1=session.byId(Alien.class).getReference(1);//lazy fetching

       Alien a1=session.get(Alien.class,1);//eager fetching

        //System.out.println(a1);

        //session.persist(a);

        //a1.setTech("Cloud");

        session.remove(a1);

        transaction.commit();

        session.close();
        factory.close();

    }
}
