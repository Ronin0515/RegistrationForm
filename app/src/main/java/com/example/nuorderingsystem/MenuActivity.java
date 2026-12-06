package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuActivity extends AppCompatActivity {

    TextView tvWelcome;
    RadioButton rbFishball, rbKikiam, rbKwekKwek;
    Button btnViewOrder;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        View root = findViewById(R.id.main);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return insets;
            });
        }

        tvWelcome = findViewById(R.id.tvWelcome);
        rbFishball = findViewById(R.id.rbFishball);
        rbKikiam = findViewById(R.id.rbKikiam);
        rbKwekKwek = findViewById(R.id.rbKwekKwek);
        btnViewOrder = findViewById(R.id.btnViewOrder);

        username = getIntent().getStringExtra("username");
        if (username == null) username = "student";
        tvWelcome.setText("Welcome, " + username + "!");

        // Only one food can be selected at a time
        View.OnClickListener selectOne = v -> {
            rbFishball.setChecked(v == rbFishball);
            rbKikiam.setChecked(v == rbKikiam);
            rbKwekKwek.setChecked(v == rbKwekKwek);
        };
        rbFishball.setOnClickListener(selectOne);
        rbKikiam.setOnClickListener(selectOne);
        rbKwekKwek.setOnClickListener(selectOne);

        btnViewOrder.setOnClickListener(v -> {
            String food;
            double price;

            if (rbFishball.isChecked()) {
                food = "Fishball";
                price = 20;
            } else if (rbKikiam.isChecked()) {
                food = "Kikiam";
                price = 25;
            } else if (rbKwekKwek.isChecked()) {
                food = "Kwek Kwek";
                price = 30;
            } else {
                Toast.makeText(this, "Please choose a food first", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MenuActivity.this, SummaryActivity.class);
            intent.putExtra("food", food);
            intent.putExtra("price", price);
            intent.putExtra("username", username);
            startActivity(intent);
        });
    }
}