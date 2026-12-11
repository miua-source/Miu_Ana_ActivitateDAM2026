package com.example.laborator10;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaCalculator extends AppCompatActivity {
    private int idCalculator = -1;
    private boolean modEditare = false;
    private EditText etProducator, etProcesor, etRAM, etPret;
    private Button btnSalveaza;
    private CalculatorDAOImpl calculatorDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_calculator);

        SetariUtils.aplicaSetari(this, findViewById(android.R.id.content));

        calculatorDAO = new CalculatorDAOImpl(this);

        etProducator = findViewById(R.id.etProducator);
        etProcesor = findViewById(R.id.etProcesor);
        etRAM = findViewById(R.id.etRAM);
        etPret = findViewById(R.id.etPret);

        idCalculator = getIntent().getIntExtra("idCalculator", -1);

        if (idCalculator != -1) {
            modEditare = true;

            etProducator.setText(getIntent().getStringExtra("producator"));
            etProcesor.setText(getIntent().getStringExtra("procesor"));
            etRAM.setText(String.valueOf(getIntent().getIntExtra("ram", 0)));
            etPret.setText(String.valueOf(getIntent().getDoubleExtra("pret", 0)));
        }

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

            try {
                Calculator calculator = new Calculator(
                        producator,
                        procesor,
                        Integer.parseInt(ram),
                        Double.parseDouble(pret)
                );

                if (modEditare) {
                    calculator.setId(idCalculator);

                    int rezultat = calculatorDAO.updateCalculator(calculator);

                    if (rezultat > 0) {
                        Toast.makeText(this, "Calculator actualizat!",
                                Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Eroare la actualizare!",
                                Toast.LENGTH_SHORT).show();
                    }

                } else {
                    long rezultat = calculatorDAO.insertCalculator(calculator);

                    if (rezultat != -1) {
                        calculator.setId((int) rezultat);

                        FisierUtils.salveazaCalculator(this, calculator);

                        Toast.makeText(this, "Calculator salvat!",
                                Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Eroare la salvare!",
                                Toast.LENGTH_SHORT).show();
                    }
                }

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Introdu valori numerice valide!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}