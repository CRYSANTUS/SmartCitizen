package com.crysantus.smartcitizen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView txtNama, txtEmail;
    Button btnLogout, btnHapusAkun;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtNama = findViewById(R.id.txtNama);
        txtEmail = findViewById(R.id.txtEmail);

        btnLogout = findViewById(R.id.btnLogout);
        btnHapusAkun = findViewById(R.id.btnHapusAkun);

        db = new DatabaseHelper(this);

        SharedPreferences sp =
                getSharedPreferences("LOGIN", MODE_PRIVATE);

        String email = sp.getString("email","");

        Cursor cursor = db.getUser(email);

        if(cursor != null && cursor.moveToFirst()){

            txtNama.setText("" + cursor.getString(1));
            txtEmail.setText("" + cursor.getString(2));

        }

        if(cursor != null){
            cursor.close();
        }

        btnLogout.setOnClickListener(v -> {

            SharedPreferences spLogout =
                    getSharedPreferences("LOGIN", MODE_PRIVATE);

            spLogout.edit().clear().apply();

            Intent intent =
                    new Intent(ProfileActivity.this,
                            LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();

        });

        btnHapusAkun.setOnClickListener(v -> {

            new AlertDialog.Builder(ProfileActivity.this)

                    .setTitle("Hapus Akun")

                    .setMessage("Yakin ingin menghapus akun?")

                    .setPositiveButton("Ya",(dialog,which)->{

                        SharedPreferences spDelete =
                                getSharedPreferences("LOGIN", MODE_PRIVATE);

                        String emailUser =
                                spDelete.getString("email","");

                        boolean sukses =
                                db.deleteUser(emailUser);

                        if(sukses){

                            spDelete.edit().clear().apply();

                            Toast.makeText(
                                    ProfileActivity.this,
                                    "Akun berhasil dihapus",
                                    Toast.LENGTH_SHORT).show();

                            Intent intent =
                                    new Intent(ProfileActivity.this,
                                            LoginActivity.class);

                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

                            startActivity(intent);
                            finish();

                        }else{

                            Toast.makeText(
                                    ProfileActivity.this,
                                    "Gagal menghapus akun",
                                    Toast.LENGTH_SHORT).show();

                        }

                    })

                    .setNegativeButton("Batal",null)

                    .show();

        });

    }

}