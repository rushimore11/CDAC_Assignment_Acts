package org.bits.web.cart;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bits.web.beans.Product;

public class ShoppingCart implements Cart {
    private List<Product> items = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        items.add(product);
    }

    @Override
    public void deleteProduct(int productId) {
        items.removeIf(p -> p.getProductId() == productId);
    }

    @Override
    public Iterator<Product> listCart() {
        return items.iterator();
    }

    @Override
    public double getTotalAmount() {
        double total = 0.0;
        for (Product p : items) {
            total += p.getProductPrice();
        }
        return total;
    }

    @Override
    public void clearCart() {
        items.clear();
    }
}
