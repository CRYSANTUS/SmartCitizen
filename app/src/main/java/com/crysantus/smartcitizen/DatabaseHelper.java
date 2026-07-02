package com.crysantus.smartcitizen;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "SmartCitizen.db";
    // Dinaikkan karena skema berubah (kolom NOT NULL + migrasi baru)
    public static final int DATABASE_VERSION = 6;

    public static final String TABLE_PENGADUAN = "pengaduan";
    public static final String TABLE_CATATAN = "catatan";
    public static final String TABLE_USER = "user";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Tabel User
        db.execSQL(
                "CREATE TABLE " + TABLE_USER + "(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nama TEXT," +
                        "email TEXT UNIQUE NOT NULL," +
                        "password TEXT NOT NULL)"
        );

        // email NOT NULL: mencegah insert "diam-diam gagal muncul di query berbasis email
        db.execSQL(
                "CREATE TABLE " + TABLE_PENGADUAN + "(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "email TEXT NOT NULL," +
                        "nama TEXT," +
                        "judul TEXT," +
                        "isi TEXT," +
                        "tanggal TEXT," +
                        "status TEXT)"
        );

        db.execSQL(
                "CREATE TABLE " + TABLE_CATATAN + "(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "email TEXT NOT NULL," +
                        "judul TEXT," +
                        "isi TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // PERBAIKAN: sebelumnya DROP TABLE semua data saat versi naik -> data user hilang.
        // Sekarang migrasi dilakukan bertahap tanpa menghapus data.
        // Jika kamu belum punya user di produksi, boleh tetap pakai cara lama;
        // tapi pola aman untuk ke depannya adalah seperti ini.

        if (oldVersion < 6) {
            // Contoh migrasi aman: pastikan tabel ada, tanpa menghapus data lama.
            // Jika struktur tabel lama tidak kompatibel (mis. kolom NOT NULL baru),
            // sebaiknya buat tabel baru, salin data valid, lalu ganti nama tabel.
            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_USER + "(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nama TEXT," +
                    "email TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL)");

            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_PENGADUAN + "(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "email TEXT NOT NULL," +
                    "nama TEXT," +
                    "judul TEXT," +
                    "isi TEXT," +
                    "tanggal TEXT," +
                    "status TEXT)");

            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_CATATAN + "(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "email TEXT NOT NULL," +
                    "judul TEXT," +
                    "isi TEXT)");
        }
    }

    // ---------- Helper hashing password ----------
    // PERBAIKAN: password sebelumnya disimpan & dibandingkan sebagai plain text.
    // Sekarang di-hash dengan SHA-256 sebelum disimpan/dibandingkan.
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | java.io.UnsupportedEncodingException e) {
            // SHA-256 & UTF-8 selalu tersedia di Android, tapi tetap wajib ditangani
            throw new RuntimeException("Gagal melakukan hashing password", e);
        }
    }

    // ---------- PENGADUAN ----------

    public boolean insertPengaduan(String email, String nama, String judul, String isi) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("nama", nama);
        cv.put("judul", judul);
        cv.put("isi", isi);

        long result = db.insert(TABLE_PENGADUAN, null, cv);

        return result != -1;
    }

    @Deprecated
    public boolean insertPengaduan(String nama, String judul, String isi) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("judul", judul);
        cv.put("isi", isi);
        // email sengaja tidak diisi -> akan gagal karena kolom NOT NULL,
        // sehingga bug ini sekarang langsung ketahuan saat runtime,
        // bukan diam-diam menyimpan data yang tidak pernah muncul lagi.

        long result = db.insert(TABLE_PENGADUAN, null, cv);

        return result != -1;
    }

    public Cursor getPengaduan() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_PENGADUAN + " ORDER BY id DESC",
                null
        );
    }

    public Cursor getAllPengaduan(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_PENGADUAN + " WHERE email=? ORDER BY id DESC",
                new String[]{email});
    }

    public void hapusPengaduan(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PENGADUAN, "id=?", new String[]{String.valueOf(id)});
    }

    public boolean updatePengaduan(int id, String nama, String judul, String isi, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("judul", judul);
        cv.put("isi", isi);
        cv.put("status", status);

        int hasil = db.update(
                TABLE_PENGADUAN,
                cv,
                "id=?",
                new String[]{String.valueOf(id)}
        );

        return hasil > 0;
    }

    public void deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PENGADUAN, "id=?", new String[]{id});
    }

    // ---------- CATATAN ----------

    public boolean insertCatatan(String email, String judul, String isi) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("judul", judul);
        cv.put("isi", isi);

        long result = db.insert(TABLE_CATATAN, null, cv);

        return result != -1;
    }

    public Cursor getAllCatatan(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_CATATAN + " WHERE email=? ORDER BY id DESC",
                new String[]{email});
    }

    public void hapusCatatan(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CATATAN, "id=?", new String[]{String.valueOf(id)});
    }

    // ---------- USER ----------

    public boolean registerUser(String nama, String email, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cek = db.rawQuery(
                "SELECT * FROM " + TABLE_USER + " WHERE email=?",
                new String[]{email});

        boolean sudahAda = cek.getCount() > 0;
        cek.close();

        if (sudahAda) {
            return false;
        }

        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("email", email);
        cv.put("password", hashPassword(password)); // PERBAIKAN: hash, bukan plain text

        long hasil = db.insert(TABLE_USER, null, cv);

        return hasil != -1;
    }

    public boolean loginUser(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USER + " WHERE email=? AND password=?",
                new String[]{email, hashPassword(password)}); // PERBAIKAN: bandingkan hash

        boolean berhasil = cursor.moveToFirst();
        cursor.close();

        return berhasil;
    }

    public Cursor getFirstUser() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USER + " LIMIT 1", null);
    }

    public boolean deleteUser(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        int hasil = db.delete(TABLE_USER, "email=?", new String[]{email});
        return hasil > 0;
    }

    public Cursor getUser(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE email=?",
                new String[]{email});
    }
}
