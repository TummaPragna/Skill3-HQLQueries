package com.klu.Skill3_HQLQueries.hql;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.Skill3_HQLQueries.util.HibernateUtil;

public class AggregateExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Long> query =
        session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);

        Long total = query.uniqueResult();

        System.out.println("Total Products: "+total);

        session.close();
    }
}