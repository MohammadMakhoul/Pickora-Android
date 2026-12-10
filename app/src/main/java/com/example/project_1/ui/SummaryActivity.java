package com.example.project_1.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project_1.R;
import com.example.project_1.data.CartRepository;
import com.example.project_1.model.CartLine;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class SummaryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        String name = getIntent().getStringExtra(ProductsActivity.EXTRA_NAME);
        String email = getIntent().getStringExtra(ProductsActivity.EXTRA_EMAIL);
        int favoriteColor = getIntent().getIntExtra(
                ProductsActivity.EXTRA_COLOR, 0xFF5B3FD6);

        TextView title = findViewById(R.id.summaryTitle);
        title.setTextColor(favoriteColor);

        TextView customerInfo = findViewById(R.id.customerInfo);
        customerInfo.setText(getString(R.string.customer_details, name, email));

        Map<String, List<CartLine>> linesByCategory = new LinkedHashMap<>();
        for (CartLine line : CartRepository.getLines()) {
            if (!linesByCategory.containsKey(line.product.category)) {
                linesByCategory.put(line.product.category, new ArrayList<>());
            }
            linesByCategory.get(line.product.category).add(line);
        }

        StringBuilder orderDetails = new StringBuilder();
        for (Map.Entry<String, List<CartLine>> category : linesByCategory.entrySet()) {
            orderDetails.append(getString(R.string.category_line, category.getKey()))
                    .append("\n");
            for (CartLine line : category.getValue()) {
                double lineTotal = line.product.price * line.quantity;
                orderDetails.append("  • ")
                        .append(line.product.name)
                        .append(" × ")
                        .append(line.quantity)
                        .append("  —  ")
                        .append(String.format(Locale.US, "%,.2f JOD", lineTotal))
                        .append("\n");
            }
            orderDetails.append("\n");
        }
        ((TextView) findViewById(R.id.orderItems)).setText(orderDetails.toString());
        ((TextView) findViewById(R.id.orderTotal)).setText(String.format(
                Locale.US, getString(R.string.total_format), CartRepository.getTotal()));

        Button confirmButton = findViewById(R.id.payButton);
        confirmButton.setBackgroundColor(favoriteColor);
        confirmButton.setOnClickListener(view ->
                Toast.makeText(this, R.string.order_confirmed, Toast.LENGTH_LONG).show());
        findViewById(R.id.backToProductsButton).setOnClickListener(view -> finish());
    }
}
