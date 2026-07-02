package com.crysantus.smartcitizen;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DaruratActivity extends AppCompatActivity {

    Button btnPolisi, btnAmbulans, btnDamkar, btnPLN, btnBPBD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_darurat);

        btnPolisi = findViewById(R.id.btnPolisi);
        btnAmbulans = findViewById(R.id.btnAmbulans);
        btnDamkar = findViewById(R.id.btnDamkar);
        btnPLN = findViewById(R.id.btnPLN);
        btnBPBD = findViewById(R.id.btnBPBD);

        btnPolisi.setOnClickListener(v -> telepon("110"));
        btnAmbulans.setOnClickListener(v -> telepon("119"));
        btnDamkar.setOnClickListener(v -> telepon("113"));
        btnPLN.setOnClickListener(v -> telepon("123"));
        btnBPBD.setOnClickListener(v -> telepon("117"));
    }

    private void telepon(String nomor) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + nomor));
        startActivity(intent);
    }
}