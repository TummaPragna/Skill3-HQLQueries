package com.klu.Skill3_HQLQueries.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.Skill3_HQLQueries.entity.Product;
import com.klu.Skill3_HQLQueries.util.HibernateUtil;

public class PaginationExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query =
        session.createQuery("FROM Product", Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> products = query.list();

        for(Product p : products){
            System.out.println(p.getName());
        }

        session.close();
    }
}