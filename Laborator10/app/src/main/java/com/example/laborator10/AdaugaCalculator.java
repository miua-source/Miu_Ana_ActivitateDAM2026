package com.example.laborator10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaCalculator extends AppCompatActivity {

    private EditText etProducator, etProcesor, etRAM, etPret;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_calculator);

        etProducator = findViewById(R.id.etProducator);
        etProcesor = findViewById(R.id.etProcesor);
        etRAM = findViewById(R.id.etRAM);
        etPret = findViewById(R.id.etPret);

        btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {

            String producator = etProducator.getText().toString().trim();
            String procesor = etProcesor.getText().toString().trim();
            String ram = etRAM.getText().toString().trim();
            String pret = etPret.getText().toString().trim();

            if (producator.isEmpty() || procesor.isEmpty()
                    || ram.isEmpty() || pret.isEmpty()) {

                Toast.makeText(this, "Completeaza toate campurile!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent();

            intent.putExtra("producator", producator);
            intent.putExtra("procesor", procesor);
            intent.putExtra("ram", Integer.parseInt(ram));
            intent.putExtra("pret", Double.parseDouble(pret));

            setResult(RESULT_OK, intent);
            finish();
        });
    }
}