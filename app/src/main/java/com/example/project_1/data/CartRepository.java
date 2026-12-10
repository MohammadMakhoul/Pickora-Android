package com.example.project_1.data;

import com.example.project_1.model.CartLine;
import com.example.project_1.model.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CartRepository {
    private static final Map<Integer, CartLine> CART = new LinkedHashMap<>();

    private CartRepository() {}

    public static void clear() {
        CART.clear();
    }

    public static void add(Product product) {
        CartLine line = CART.get(product.id);
        if (line == null) {
            CART.put(product.id, new CartLine(product));
        } else {
            line.quantity++;
        }
    }

    public static List<CartLine> getLines() {
        return new ArrayList<>(CART.values());
    }

    public static int getItemCount() {
        int count = 0;
        for (CartLine line : CART.values()) {
            count += line.quantity;
        }
        return count;
    }

    public static double getTotal() {
        double total = 0;
        for (CartLine line : CART.values()) {
            total += line.product.price * line.quantity;
        }
        return total;
    }
}
