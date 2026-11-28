package com.example.laborator9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class WeatherActivity extends AppCompatActivity {

    EditText etOras;
    Button btnCauta;
    TextView tvRezultat;
    Spinner spinnerPrognoza;

    private final Executor executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final String API_KEY = "API_KEY";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        etOras = findViewById(R.id.etOras);
        btnCauta = findViewById(R.id.btnCauta);
        tvRezultat = findViewById(R.id.tvRezultat);
        spinnerPrognoza = findViewById(R.id.spinnerPrognoza);

        String[] valori = {"1 zi", "5 zile"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                valori
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerPrognoza.setAdapter(adapter);

        btnCauta.setOnClickListener(v -> {

            String oras = etOras.getText().toString().trim();

            if (oras.isEmpty()) {
                etOras.setError("Introduceti un oras!");
                return;
            }

            String perioada;

            if (spinnerPrognoza.getSelectedItemPosition() == 0) {
                perioada = "1day";
            } else {
                perioada = "5day";
            }

            tvRezultat.setText("Se cauta...");

            cautaOras(oras, perioada);
        });
    }

    private void cautaOras(String oras, String perioada) {

        executor.execute(() -> {

            String rezultat;

            try {

                String orasCodificat = URLEncoder.encode(oras, "UTF-8");

                String link = "https://dataservice.accuweather.com/locations/v1/cities/search"
                        + "?apikey=" + API_KEY
                        + "&q=" + orasCodificat;

                URL url = new URL(link);

                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));

                StringBuilder builder = new StringBuilder("");

                String linie;

                while ((linie = reader.readLine()) != null) {
                    builder.append(linie);
                }

                reader.close();
                conn.disconnect();

                JSONArray vector = new JSONArray(builder.toString());

                if (vector.length() == 0) {
                    throw new Exception("Orasul nu a fost gasit!");
                }

                JSONObject obiect = vector.getJSONObject(0);

                String cheieOras = obiect.getString("Key");

                String linkPrognoza =
                        "https://dataservice.accuweather.com/forecasts/v1/daily/"
                                + perioada + "/"
                                + cheieOras
                                + "?apikey=" + API_KEY
                                + "&metric=true";

                URL urlPrognoza = new URL(linkPrognoza);

                HttpURLConnection connPrognoza =
                        (HttpURLConnection) urlPrognoza.openConnection();

                connPrognoza.setRequestMethod("GET");
                connPrognoza.setConnectTimeout(10000);
                connPrognoza.setReadTimeout(10000);

                BufferedReader readerPrognoza = new BufferedReader(
                        new InputStreamReader(connPrognoza.getInputStream()));

                StringBuilder builderPrognoza = new StringBuilder("");

                while ((linie = readerPrognoza.readLine()) != null) {
                    builderPrognoza.append(linie);
                }

                readerPrognoza.close();
                connPrognoza.disconnect();

                JSONObject obiectPrognoza =
                        new JSONObject(builderPrognoza.toString());

                JSONArray prognoze =
                        obiectPrognoza.getJSONArray("DailyForecasts");

                StringBuilder afisare = new StringBuilder();

                afisare.append("Oras: ").append(oras);
                afisare.append("\nCodul orasului: ").append(cheieOras);

                for (int i = 0; i < prognoze.length(); i++) {

                    JSONObject prognoza = prognoze.getJSONObject(i);

                    JSONObject temperatura =
                            prognoza.getJSONObject("Temperature");

                    JSONObject minima =
                            temperatura.getJSONObject("Minimum");

                    JSONObject maxima =
                            temperatura.getJSONObject("Maximum");

                    double tempMin = minima.getDouble("Value");
                    double tempMax = maxima.getDouble("Value");

                    afisare.append("\n\nZiua ").append(i + 1);
                    afisare.append("\nTemperatura minima: ")
                            .append(tempMin).append(" °C");
                    afisare.append("\nTemperatura maxima: ")
                            .append(tempMax).append(" °C");
                }

                rezultat = afisare.toString();

            } catch (Exception e) {

                rezultat = "Eroare: " + e.getMessage();
            }

            String rezultatFinal = rezultat;

            handler.post(() -> {
                tvRezultat.setText(rezultatFinal);
            });

        });
    }
}