package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        EditText edtEmail = findViewById(R.id.edtFpEmail);
        EditText edtContact = findViewById(R.id.edtFpContact);
        EditText edtNew = findViewById(R.id.edtFpNew);
        EditText edtConfirm = findViewById(R.id.edtFpConfirm);

        findViewById(R.id.btnReset).setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String newPass = edtNew.getText().toString();
            String confirm = edtConfirm.getText().toString();

            if (!AccountStore.exists(this)) {
                Toast.makeText(this, "No account found. Register first.", Toast.LENGTH_LONG).show();
                return;
            }
            if (!AccountStore.verifyIdentity(this, email, contact)) {
                edtEmail.setError("Email or contact number does not match");
                return;
            }
            if (newPass.length() < 6) {
                edtNew.setError("At least 6 characters");
                return;
            }
            if (!newPass.equals(confirm)) {
                edtConfirm.setError("Passwords do not match");
                return;
            }

            AccountStore.resetPassword(this, newPass);
            Toast.makeText(this, "Password reset. Please log in.", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}