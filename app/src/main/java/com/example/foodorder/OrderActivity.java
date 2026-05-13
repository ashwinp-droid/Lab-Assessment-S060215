package com.example.foodorder;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    TextView tvOrderDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        tvOrderDetails = findViewById(R.id.tvOrderDetails);

        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");
        String food = getIntent().getStringExtra("food");

        String details = "Customer Name: " + name +
                "\nPhone Number: " + phone +
                "\nEmail Address: " + email +
                "\nFood Item Ordered: " + food;

        tvOrderDetails.setText(details);
    }
}