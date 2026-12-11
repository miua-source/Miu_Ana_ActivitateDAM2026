package com.example.laborator10;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SetariActivity extends AppCompatActivity {

    private EditText etDimensiuneText;
    private Spinner spCuloareText;
    private Button btnSalveazaSetari;

    private final String[] culori = {
           "Transparent lol","Galben","Gri","Cyan","Magenta","Negru", "Roșu", "Albastru", "Verde"
    };

    private final int[] valoriCulori = {
            Color.TRANSPARENT,Color.YELLOW,Color.GRAY, Color.CYAN,Color.MAGENTA, Color.BLACK, Color.RED, Color.BLUE, Color.GREEN
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setari);

        SetariUtils.aplicaSetari(this, findViewById(android.R.id.content));

        etDimensiuneText = findViewById(R.id.etDimensiuneText);
        spCuloareText = findViewById(R.id.spCuloareText);
        btnSalveazaSetari = findViewById(R.id.btnSalveazaSetari);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                culori
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCuloareText.setAdapter(adapter);

        SharedPreferences preferences = getSharedPreferences(
                "SetariAplicatie", MODE_PRIVATE
        );

        float dimensiune = preferences.getFloat("dimensiuneText", 18);
        int culoare = preferences.getInt("culoareText", Color.BLACK);

        etDimensiuneText.setText(String.valueOf((int) dimensiune));

        for (int i = 0; i < valoriCulori.length; i++) {
            if (valoriCulori[i] == culoare) {
                spCuloareText.setSelection(i);
                break;
            }
        }

        btnSalveazaSetari.setOnClickListener(v -> {

            String textDimensiune = etDimensiuneText.getText().toString();

            if (textDimensiune.isEmpty()) {
                Toast.makeText(this, "Introdu dimensiunea textului!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            float dimensiuneNoua = Float.parseFloat(textDimensiune);
            int culoareNoua = valoriCulori[spCuloareText.getSelectedItemPosition()];

            preferences.edit()
                    .putFloat("dimensiuneText", dimensiuneNoua)
                    .putInt("culoareText", culoareNoua)
                    .apply();

            Toast.makeText(this, "Setările au fost salvate!",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}