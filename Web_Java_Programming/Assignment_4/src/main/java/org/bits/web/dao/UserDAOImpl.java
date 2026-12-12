package org.bits.web.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletContext;
import org.bits.web.beans.UserBean;

public class UserDAOImpl implements UserDAO {

    private Connection connection;
    private PreparedStatement psValidate;
    private PreparedStatement psCreate;
    private PreparedStatement psUpdate;
    private PreparedStatement psRole;
    private PreparedStatement psAllUsers;

    public UserDAOImpl(ServletContext application) {
        this.connection = (Connection) application.getAttribute("globalConnection");
        try {
            if (connection != null) {
                psValidate = connection.prepareStatement(
                        "SELECT 1 FROM users WHERE userName = ? AND password = ?");
                psCreate = connection.prepareStatement(
                        "INSERT INTO users (userName, password, name, email, role) VALUES (?, ?, ?, ?, 'USER')");
                psUpdate = connection.prepareStatement(
                        "UPDATE users SET password = ? WHERE userName = ?");
                psRole = connection.prepareStatement(
                        "SELECT role FROM users WHERE userName = ?");
                psAllUsers = connection.prepareStatement(
                        "SELECT userName, name, email, role FROM users");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean validateUser(String userName, String password) {
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT 1 FROM users WHERE userName = ? AND password = ?")) {
            ps.setString(1, userName);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public String getUserRole(String userName) {
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT role FROM users WHERE userName = ?")) {
            ps.setString(1, userName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "USER";
    }

    @Override
    public boolean createNewUser(String userName, String password, String name, String email) {
        try (PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO users (userName, password, name, email, role) VALUES (?, ?, ?, ?, 'USER')")) {
            ps.setString(1, userName);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setString(4, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updatePassword(String userName, String password) {
        try (PreparedStatement ps = connection.prepareStatement(
                "UPDATE users SET password = ? WHERE userName = ?")) {
            ps.setString(1, password);
            ps.setString(2, userName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<UserBean> getAllUsers() {
        List<UserBean> list = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT userName, name, email, role FROM users");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UserBean u = new UserBean();
                u.setUserName(rs.getString("userName"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}