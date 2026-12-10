package com.example.project_1.data;

import android.content.Context;

import com.example.project_1.model.Product;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public final class ProductRepository {
    private ProductRepository() {}

    public static List<Product> loadByCategory(Context context, String selectedCategory)
            throws Exception {
        List<Product> products = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.getAssets().open("products.json")))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }

            JSONArray items = new JSONArray(json.toString());
            for (int index = 0; index < items.length(); index++) {
                JSONObject item = items.getJSONObject(index);
                if (selectedCategory.equals(item.getString("category"))) {
                    products.add(new Product(
                            item.getInt("id"),
                            item.getString("name"),
                            item.getString("description"),
                            item.getString("category"),
                            item.getString("image"),
                            item.getDouble("price")
                    ));
                }
            }
        }
        return products;
    }
}
