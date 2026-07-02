package com.crysantus.smartcitizen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CatatanActivity extends AppCompatActivity {

    EditText etJudul, etIsi;
    Button btnSimpan, btnLihat;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catatan);

        etJudul = findViewById(R.id.etJudul);
        etIsi = findViewById(R.id.etIsi);

        btnSimpan = findViewById(R.id.btnSimpan);
        btnLihat = findViewById(R.id.btnLihat);

        db = new DatabaseHelper(this);

        btnSimpan.setOnClickListener(v -> {

            String judul = etJudul.getText().toString().trim();
            String isi = etIsi.getText().toString().trim();

            if (judul.isEmpty() || isi.isEmpty()) {

                Toast.makeText(
                        CatatanActivity.this,
                        "Judul dan isi tidak boleh kosong",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Ambil email user yang sedang login
            SharedPreferences sp =
                    getSharedPreferences("LOGIN", MODE_PRIVATE);

            String email = sp.getString("email", "");

            if (email.isEmpty()) {

                Toast.makeText(
                        CatatanActivity.this,
                        "Silakan login kembali",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean hasil = db.insertCatatan(
                    email,
                    judul,
                    isi
            );

            if (hasil) {

                Toast.makeText(
                        CatatanActivity.this,
                        "Catatan berhasil disimpan",
                        Toast.LENGTH_SHORT
                ).show();

                etJudul.setText("");
                etIsi.setText("");

            } else {

                Toast.makeText(
                        CatatanActivity.this,
                        "Gagal menyimpan catatan",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        btnLihat.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CatatanActivity.this,
                    LihatCatatanActivity.class
            );

            startActivity(intent);

        });

    }
}