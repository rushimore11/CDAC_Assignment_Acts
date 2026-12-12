package org.bits.web.dao;

import java.util.List;
import org.bits.web.beans.CategoryBean;
import org.bits.web.beans.ProductBean;

public interface ShoppingDAO {
    List<CategoryBean> getAllCategories();
    List<ProductBean> getProductsByCategory(int categoryId);
    ProductBean getProductById(int productId);
    boolean addCategory(String name, String description, String imageName);
    boolean deleteCategory(int categoryId);
    boolean addProduct(int categoryId, String name, double price, int stock, String imageName);
    boolean deleteProduct(int productId);
    boolean reduceStock(int productId, int qty);
}