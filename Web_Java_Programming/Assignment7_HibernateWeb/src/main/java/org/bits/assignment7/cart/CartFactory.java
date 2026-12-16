package org.bits.assignment7.cart;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import jakarta.servlet.ServletContext;

public class CartFactory {

    public static Cart getInstance(ServletContext application) {
        try {
            String cartClass = application.getInitParameter("cartClass");
            Class<?> refCart = Class.forName(cartClass);
            Constructor<?> defaultCtor = refCart.getConstructor();
            return (Cart) defaultCtor.newInstance();
        } catch (ClassNotFoundException | NoSuchMethodException | SecurityException |
                 InstantiationException | IllegalAccessException | IllegalArgumentException |
                 InvocationTargetException e) {
            e.printStackTrace();
        }
        throw new RuntimeException("Unable to create Cart object");
    }
}
