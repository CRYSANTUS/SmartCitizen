package com.crysantus.smartcitizen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PengaduanActivity extends AppCompatActivity {

    EditText etNama, etJudul, etIsi;
    Button btnSimpan, btnLihat;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pengaduan);

        etNama = findViewById(R.id.etNama);
        etJudul = findViewById(R.id.etJudul);
        etIsi = findViewById(R.id.etIsi);

        btnSimpan = findViewById(R.id.btnSimpan);
        btnLihat = findViewById(R.id.btnLihat);

        db = new DatabaseHelper(this);

        btnSimpan.setOnClickListener(v -> {

            String nama = etNama.getText().toString().trim();
            String judul = etJudul.getText().toString().trim();
            String isi = etIsi.getText().toString().trim();

            if (nama.isEmpty() || judul.isEmpty() || isi.isEmpty()) {

                Toast.makeText(
                        PengaduanActivity.this,
                        "Lengkapi semua data!",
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
                        PengaduanActivity.this,
                        "Silakan login kembali",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Simpan pengaduan sesuai akun
            boolean sukses = db.insertPengaduan(
                    email,
                    nama,
                    judul,
                    isi
            );

            if (sukses) {

                Toast.makeText(
                        PengaduanActivity.this,
                        "Pengaduan berhasil disimpan",
                        Toast.LENGTH_SHORT
                ).show();

                etNama.setText("");
                etJudul.setText("");
                etIsi.setText("");

            } else {

                Toast.makeText(
                        PengaduanActivity.this,
                        "Gagal menyimpan pengaduan",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        btnLihat.setOnClickListener(v -> {

            Intent intent = new Intent(
                    PengaduanActivity.this,
                    LihatPengaduanActivity.class
            );

            startActivity(intent);

        });

    }
}