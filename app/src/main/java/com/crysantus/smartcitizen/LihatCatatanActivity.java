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

public class LihatCatatanActivity extends AppCompatActivity {

    ListView listView;
    DatabaseHelper db;

    ArrayList<String> list;
    ArrayList<Integer> idList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lihat_catatan);

        listView = findViewById(R.id.listCatatan);

        db = new DatabaseHelper(this);

        tampilData();

        listView.setOnItemClickListener((parent, view, position, id) -> {

            int idCatatan = idList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Hapus Catatan")
                    .setMessage("Yakin ingin menghapus catatan ini?")
                    .setPositiveButton("Ya", (dialog, which) -> {

                        db.hapusCatatan(idCatatan);

                        Toast.makeText(
                                LihatCatatanActivity.this,
                                "Catatan berhasil dihapus",
                                Toast.LENGTH_SHORT
                        ).show();

                        tampilData();

                    })
                    .setNegativeButton("Tidak", null)
                    .show();

        });

    }

    private void tampilData() {

        list = new ArrayList<>();
        idList = new ArrayList<>();

        // Ambil email user yang sedang login
        SharedPreferences sp = getSharedPreferences("LOGIN", MODE_PRIVATE);
        String email = sp.getString("email", "");

        Cursor cursor = db.getAllCatatan(email);

        while (cursor.moveToNext()) {

            idList.add(cursor.getInt(0));

            list.add(
                    "ID : " + cursor.getInt(0)
                            + "\nJudul : " + cursor.getString(2)
                            + "\nIsi : " + cursor.getString(3)
            );

        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        list
                );

        listView.setAdapter(adapter);

    }
}