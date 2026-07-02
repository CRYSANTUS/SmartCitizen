package com.crysantus.smartcitizen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText etEmail, etPassword;
    Button btnLogin;
    TextView txtRegister;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        txtRegister = findViewById(R.id.txtRegister);

        db = new DatabaseHelper(this);

        txtRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this,
                    RegisterActivity.class));
        });

        btnLogin.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if(email.isEmpty() || password.isEmpty()){

                Toast.makeText(this,
                        "Email dan Password wajib diisi",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean login = db.loginUser(email,password);

            if(login){

                // Simpan user yang sedang login
                SharedPreferences sp =
                        getSharedPreferences("LOGIN", MODE_PRIVATE);

                SharedPreferences.Editor editor = sp.edit();

                editor.putString("email", email);

                editor.apply();

                Toast.makeText(this,
                        "Login Berhasil",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(
                        LoginActivity.this,
                        HomeActivity.class));

                finish();

            }else{

                Toast.makeText(this,
                        "Email atau Password salah",
                        Toast.LENGTH_SHORT).show();

            }

        });


    }
}