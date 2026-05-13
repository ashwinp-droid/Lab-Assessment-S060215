package com.example.foodorder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail;
    Spinner spinnerFood;
    Button btnPlaceOrder;

    // Food items for Spinner
    String[] foodItems = {
            "Chicken Palau",
            "Lamb Palau",
            "Pizza",
            "Chow Mein"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML controls
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        spinnerFood = findViewById(R.id.spinnerFood);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        // Spinner Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                foodItems
        );

        spinnerFood.setAdapter(adapter);

        // Button Click Event
        btnPlaceOrder.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String email = etEmail.getText().toString();

            // Selected food item
            String food = spinnerFood.getSelectedItem().toString();

            // Validate Email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                etEmail.setError("Please enter a valid email address");
                etEmail.requestFocus();

            } else {

                // Move to second screen
                Intent intent = new Intent(MainActivity.this, OrderActivity.class);

                intent.putExtra("name", name);
                intent.putExtra("phone", phone);
                intent.putExtra("email", email);
                intent.putExtra("food", food);

                startActivity(intent);
            }
        });
    }
}