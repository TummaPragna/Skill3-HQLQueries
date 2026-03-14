package com.klu.Skill3_HQLQueries.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.Skill3_HQLQueries.entity.Product;
import com.klu.Skill3_HQLQueries.util.HibernateUtil;

public class FilterExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query =
        session.createQuery(
        "FROM Product p WHERE p.price BETWEEN 1000 AND 20000",
        Product.class);

        List<Product> products = query.list();

        for(Product p : products){
            System.out.println(p.getName()+" - "+p.getPrice());
        }

        session.close();
    }
}