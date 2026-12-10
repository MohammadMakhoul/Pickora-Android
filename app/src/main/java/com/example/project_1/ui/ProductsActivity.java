package com.example.project_1.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project_1.R;
import com.example.project_1.adapter.ProductAdapter;
import com.example.project_1.data.CartRepository;
import com.example.project_1.data.ProductRepository;
import com.example.project_1.model.Product;

import java.util.Collections;
import java.util.List;

public class ProductsActivity extends AppCompatActivity {
    public static final String EXTRA_NAME = "user_name";
    public static final String EXTRA_EMAIL = "user_email";
    public static final String EXTRA_CATEGORY = "selected_category";
    public static final String EXTRA_COLOR = "favorite_color";

    private String userName;
    private String userEmail;
    private int favoriteColor;
    private Button checkoutButton;
    private ListView productsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        userName = getIntent().getStringExtra(EXTRA_NAME);
        userEmail = getIntent().getStringExtra(EXTRA_EMAIL);
        String initialCategory = getIntent().getStringExtra(EXTRA_CATEGORY);
        favoriteColor = getIntent().getIntExtra(EXTRA_COLOR, 0xFF5B3FD6);

        TextView title = findViewById(R.id.productsTitle);
        title.setTextColor(favoriteColor);

        checkoutButton = findViewById(R.id.checkoutButton);
        checkoutButton.setBackgroundColor(favoriteColor);
        checkoutButton.setOnClickListener(view -> openSummary());
        findViewById(R.id.backToInfoButton).setOnClickListener(view -> returnToUserInfo());

        productsList = findViewById(R.id.productsList);
        Spinner categorySpinner = findViewById(R.id.productsCategorySpinner);
        ArrayAdapter<CharSequence> categories = ArrayAdapter.createFromResource(
                this, R.array.product_categories, android.R.layout.simple_spinner_item);
        categories.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(categories);

        int initialPosition = categories.getPosition(initialCategory);
        if (initialPosition >= 0) {
            categorySpinner.setSelection(initialPosition);
        }
        String activeCategory = initialPosition >= 0
                ? initialCategory
                : categories.getItem(0).toString();
        title.setText(getString(R.string.category_products, activeCategory));
        loadCategory(activeCategory);
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String category = parent.getItemAtPosition(position).toString();
                title.setText(getString(R.string.category_products, category));
                loadCategory(category);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // The spinner always has one of the four project categories selected.
            }
        });
    }

    private void addToCart(Product product) {
        CartRepository.add(product);
        checkoutButton.setVisibility(View.VISIBLE);
        checkoutButton.setText(getString(
                R.string.checkout_with_count, CartRepository.getItemCount()));
        Toast.makeText(this, getString(R.string.item_added, product.name),
                Toast.LENGTH_SHORT).show();
    }

    private void loadCategory(String category) {
        List<Product> products;
        try {
            products = ProductRepository.loadByCategory(this, category);
        } catch (Exception error) {
            products = Collections.emptyList();
            Toast.makeText(this, R.string.product_load_error, Toast.LENGTH_LONG).show();
        }
        productsList.setAdapter(new ProductAdapter(this, products, this::addToCart));
    }

    private void returnToUserInfo() {
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    private void openSummary() {
        Intent intent = new Intent(this, SummaryActivity.class);
        intent.putExtra(EXTRA_NAME, userName);
        intent.putExtra(EXTRA_EMAIL, userEmail);
        intent.putExtra(EXTRA_COLOR, favoriteColor);
        startActivity(intent);
    }
}
