package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SummaryActivity extends AppCompatActivity {

    TextView tvFood, tvPrice, tvCustomer;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        tvFood = findViewById(R.id.tvFood);
        tvPrice = findViewById(R.id.tvPrice);
        tvCustomer = findViewById(R.id.tvCustomer);
        btnShare = findViewById(R.id.btnShare);


        String food = getIntent().getStringExtra("food");
        double price = getIntent().getDoubleExtra("price", 0);
        String username = getIntent().getStringExtra("username");

        String priceText = String.format("₱%.2f", price);

        tvFood.setText(food);
        tvPrice.setText("Price: " + priceText);
        tvCustomer.setText("Customer: " + username);

        btnShare.setOnClickListener(v -> {
            String message = "NU Ordering System\n"
                    + "Order: " + food + "\n"
                    + "Price: " + priceText + "\n"
                    + "Customer: " + username;


            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(Intent.createChooser(share, "Share order via"));
        });
    }
}