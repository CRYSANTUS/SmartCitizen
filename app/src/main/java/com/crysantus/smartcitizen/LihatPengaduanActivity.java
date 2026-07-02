package com.crysantus.smartcitizen;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class LihatPengaduanActivity extends AppCompatActivity {

    ListView listView;

    DatabaseHelper db;

    ArrayList<String> list;
    ArrayList<Integer> idList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lihat_pengaduan);

        listView = findViewById(R.id.listPengaduan);

        db = new DatabaseHelper(this);

        tampilData();

        listView.setOnItemClickListener((parent, view, position, id) -> {

            int idPengaduan = idList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Hapus Pengaduan")
                    .setMessage("Yakin ingin menghapus pengaduan ini?")
                    .setPositiveButton("Ya", (dialog, which) -> {

                        db.hapusPengaduan(idPengaduan);

                        Toast.makeText(
                                LihatPengaduanActivity.this,
                                "Pengaduan berhasil dihapus",
                                Toast.LENGTH_SHORT
                        ).show();

                        tampilData();

                    })
                    .setNegativeButton("Batal", null)
                    .show();

        });

    }

    private void tampilData() {

        list = new ArrayList<>();
        idList = new ArrayList<>();

        SharedPreferences sp =
                getSharedPreferences("LOGIN", MODE_PRIVATE);

        String email = sp.getString("email", "");

        if (email.isEmpty()) {

            Toast.makeText(
                    this,
                    "Silakan login kembali",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Cursor cursor = db.getAllPengaduan(email);

        while (cursor.moveToNext()) {

            idList.add(cursor.getInt(0));

            String data =
                    "Nama : " + cursor.getString(2) +
                            "\nJudul : " + cursor.getString(3) +
                            "\nIsi : " + cursor.getString(4);

            // tampilkan jika kolom status ada
            if (!cursor.isNull(6)) {
                data += "\nStatus : " + cursor.getString(6);
            }

            list.add(data);

        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        list);

        listView.setAdapter(adapter);

    }
}