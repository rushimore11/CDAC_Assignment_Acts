package org.bits.web.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletContext;
import org.bits.web.beans.CategoryBean;
import org.bits.web.beans.ProductBean;

public class ShoppingDAOImpl implements ShoppingDAO {

    private final Connection connection;

    public ShoppingDAOImpl(ServletContext application) {
        this.connection = (Connection) application.getAttribute("globalConnection");
    }

    @Override
    public List<CategoryBean> getAllCategories() {
        List<CategoryBean> list = new ArrayList<>();
        String sql = "SELECT categoryId, categoryName, description, imageName FROM category";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CategoryBean c = new CategoryBean();
                c.setCategoryId(rs.getInt("categoryId"));
                c.setCategoryName(rs.getString("categoryName"));
                c.setDescription(rs.getString("description"));
                c.setImageName(rs.getString("imageName"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductBean> getProductsByCategory(int categoryId) {
        List<ProductBean> list = new ArrayList<>();
        String sql = "SELECT productId, categoryId, productName, price, stock, imageName FROM products WHERE categoryId = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductBean p = new ProductBean();
                    p.setProductId(rs.getInt("productId"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setProductName(rs.getString("productName"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setImageName(rs.getString("imageName"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public ProductBean getProductById(int productId) {
        String sql = "SELECT productId, categoryId, productName, price, stock, imageName FROM products WHERE productId = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ProductBean p = new ProductBean();
                    p.setProductId(rs.getInt("productId"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setProductName(rs.getString("productName"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setImageName(rs.getString("imageName"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean addCategory(String name, String description, String imageName) {
        String sql = "INSERT INTO category (categoryName, description, imageName) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setString(3, imageName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteCategory(int categoryId) {
        String sql = "DELETE FROM category WHERE categoryId = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean addProduct(int categoryId, String name, double price, int stock, String imageName) {
        String sql = "INSERT INTO products (categoryId, productName, price, stock, imageName) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.setString(5, imageName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteProduct(int productId) {
        String sql = "DELETE FROM products WHERE productId = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean reduceStock(int productId, int qty) {
        String sql = "UPDATE products SET stock = stock - ? WHERE productId = ? AND stock >= ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}