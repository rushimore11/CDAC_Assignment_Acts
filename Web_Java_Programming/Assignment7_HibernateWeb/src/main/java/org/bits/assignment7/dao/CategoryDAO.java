package org.bits.assignment7.dao;

import java.util.List;
import org.bits.assignment7.entity.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class CategoryDAO {

    private SessionFactory sessionFactory;

    public CategoryDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Category> getAllCategories() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Category", Category.class).list();
        }
    }
}
