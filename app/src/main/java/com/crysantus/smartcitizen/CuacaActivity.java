package com.crysantus.smartcitizen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class CuacaActivity extends AppCompatActivity {

    TextView txtSuhu, txtAngin, txtKota;
    Button btnRefresh;

    String url = "https://api.open-meteo.com/v1/forecast?latitude=-6.2&longitude=106.8&current=temperature_2m,wind_speed_10m";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuaca);

        txtSuhu = findViewById(R.id.txtSuhu);
        txtAngin = findViewById(R.id.txtAngin);
        txtKota = findViewById(R.id.txtKota);
        btnRefresh = findViewById(R.id.btnRefresh);

        ambilCuaca();

        btnRefresh.setOnClickListener(v -> ambilCuaca());
    }

    private void ambilCuaca() {

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {

                    try {

                        JSONObject current = response.getJSONObject("current");

                        String suhu = current.getString("temperature_2m");
                        String angin = current.getString("wind_speed_10m");

                        txtSuhu.setText(suhu + " °C");
                        txtAngin.setText("Kecepatan Angin : " + angin + " km/h");

                    } catch (Exception e) {
                        txtSuhu.setText("Error");
                    }

                },
                error -> txtSuhu.setText("Tidak ada koneksi")
        );

        queue.add(request);

    }

}