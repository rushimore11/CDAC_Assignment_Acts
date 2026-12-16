package org.bits.assignment7.cart;

import java.util.Iterator;
import org.bits.assignment7.entity.Product;

public interface Cart {
    public void addCart(Product objProduct);
    public void deleteProductFromCart(Product objProduct);
    public Iterator<Product> getAllProducts();
}
