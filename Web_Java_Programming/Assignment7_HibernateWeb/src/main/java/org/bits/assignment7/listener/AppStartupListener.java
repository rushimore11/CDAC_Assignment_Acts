package org.bits.assignment7.listener;

import org.bits.assignment7.dao.CategoryDAO;
import org.bits.assignment7.entity.Category;
import org.bits.assignment7.entity.Product;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppStartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();

        Configuration cfg = new Configuration();
        cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/dac_aug");
        cfg.setProperty("hibernate.connection.username", "root");
        cfg.setProperty("hibernate.connection.password", "root");
        cfg.setProperty("hibernate.hbm2ddl.auto", "update");
        cfg.setProperty("hibernate.show_sql", "true");

        cfg.addAnnotatedClass(Category.class);
        cfg.addAnnotatedClass(Product.class);

        SessionFactory hibernateFactory = cfg.buildSessionFactory();
        CategoryDAO categoryDAO = new CategoryDAO(hibernateFactory);

        application.setAttribute("hibernateFactory", hibernateFactory);
        application.setAttribute("categoryDAO", categoryDAO);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        SessionFactory hibernateFactory = (SessionFactory) sce.getServletContext().getAttribute("hibernateFactory");
        if (hibernateFactory != null && !hibernateFactory.isClosed()) {
            hibernateFactory.close();
        }
    }
}

