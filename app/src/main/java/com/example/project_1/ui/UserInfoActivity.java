package com.example.project_1.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project_1.R;
import com.example.project_1.data.CartRepository;

public class UserInfoActivity extends AppCompatActivity {
    private EditText nameInput;
    private EditText emailInput;
    private Spinner categorySpinner;
    private RadioGroup colorGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        colorGroup = findViewById(R.id.colorGroup);

        ArrayAdapter<CharSequence> categories = ArrayAdapter.createFromResource(
                this, R.array.product_categories, android.R.layout.simple_spinner_item);
        categories.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(categories);

        findViewById(R.id.continueButton).setOnClickListener(view -> openProducts());
    }

    private void openProducts() {
        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();

        if (name.isEmpty()) {
            nameInput.setError(getString(R.string.name_required));
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError(getString(R.string.valid_email_required));
            return;
        }

        int selectedColor = Color.parseColor("#5B3FD6");
        int selectedButton = colorGroup.getCheckedRadioButtonId();
        if (selectedButton == R.id.tealColor) {
            selectedColor = Color.parseColor("#00796B");
        } else if (selectedButton == R.id.roseColor) {
            selectedColor = Color.parseColor("#C2185B");
        } else if (selectedButton == R.id.orangeColor) {
            selectedColor = Color.parseColor("#E65100");
        }

        CartRepository.clear();
        Intent intent = new Intent(this, ProductsActivity.class);
        intent.putExtra(ProductsActivity.EXTRA_NAME, name);
        intent.putExtra(ProductsActivity.EXTRA_EMAIL, email);
        intent.putExtra(ProductsActivity.EXTRA_CATEGORY,
                categorySpinner.getSelectedItem().toString());
        intent.putExtra(ProductsActivity.EXTRA_COLOR, selectedColor);
        startActivity(intent);
    }
}
