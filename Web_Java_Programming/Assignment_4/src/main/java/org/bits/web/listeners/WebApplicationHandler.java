package org.bits.web.listeners;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class WebApplicationHandler implements ServletContextListener {

    private Connection connection;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext application = sce.getServletContext();
        try {
            String driver = application.getInitParameter("driverclass");
            String url = application.getInitParameter("url");
            String dbUser = application.getInitParameter("dbuser");
            String dbPwd = application.getInitParameter("dbPassword");

            Class.forName(driver);
            connection = DriverManager.getConnection(url, dbUser, dbPwd);
            application.setAttribute("globalConnection", connection);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Database", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}