package org.bits.web.cart;



import java.util.Iterator;
import org.bits.web.beans.Product;

public interface Cart {
    void addProduct(Product product);
    void deleteProduct(int productId);
    Iterator<Product> listCart();
    double getTotalAmount();
    void clearCart();
}

