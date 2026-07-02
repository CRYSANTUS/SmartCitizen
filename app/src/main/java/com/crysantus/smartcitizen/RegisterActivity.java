package com.crysantus.smartcitizen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.EditText;

public class RegisterActivity extends AppCompatActivity {

    EditText etNama, etEmail, etPassword;
    Button btnRegister;
    TextView txtLogin;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnRegister = findViewById(R.id.btnRegister);
        txtLogin = findViewById(R.id.txtLogin);

        db = new DatabaseHelper(this);

        btnRegister.setOnClickListener(v -> {

            String nama = etNama.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (nama.isEmpty() || email.isEmpty() || password.isEmpty()) {

                Toast.makeText(RegisterActivity.this,
                        "Lengkapi semua data",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean sukses = db.registerUser(nama, email, password);

            if (sukses) {

                Toast.makeText(RegisterActivity.this,
                        "Registrasi berhasil",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(RegisterActivity.this,
                        LoginActivity.class));

                finish();

            } else {

                Toast.makeText(RegisterActivity.this,
                        "Email sudah terdaftar",
                        Toast.LENGTH_SHORT).show();

            }

        });

        txtLogin.setOnClickListener(v -> {

            startActivity(new Intent(RegisterActivity.this,
                    LoginActivity.class));

            finish();

        });

    }
}