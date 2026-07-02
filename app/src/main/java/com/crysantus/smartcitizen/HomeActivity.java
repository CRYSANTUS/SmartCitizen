package com.crysantus.smartcitizen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;


public class HomeActivity extends AppCompatActivity {

    CardView cardPengaduan;
    CardView cardCatatan;
    CardView cardCuaca;
    CardView cardDarurat;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        // WAJIB paling dulu
        setContentView(R.layout.activity_home);


        ImageView imgProfile;

        // Inisialisasi CardView
        cardPengaduan = findViewById(R.id.cardPengaduan);
        cardCatatan = findViewById(R.id.cardCatatan);
        cardCuaca = findViewById(R.id.cardCuaca);
        cardDarurat = findViewById(R.id.cardDarurat);

        // Pengaduan
        cardPengaduan.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, PengaduanActivity.class)));

        // Catatan
        cardCatatan.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CatatanActivity.class)));

        // Cuaca
        cardCuaca.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CuacaActivity.class)));

        // Nomor Darurat
        cardDarurat.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, DaruratActivity.class)));


        // logout

        imgProfile = findViewById(R.id.imgProfile);

        imgProfile.setOnClickListener(v -> {

            startActivity(new Intent(
                    HomeActivity.this,
                    ProfileActivity.class));

        });

    }
}