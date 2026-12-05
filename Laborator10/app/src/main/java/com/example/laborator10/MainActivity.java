package com.example.laborator10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listViewCalculatoare;
    private Button btnAdauga;

    private ArrayList<Calculator> listaCalculatoare;
    private CalculatorAdapter adapter;

    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewCalculatoare = findViewById(R.id.listViewCalculatoare);
        btnAdauga = findViewById(R.id.btnAdauga);

        listaCalculatoare = new ArrayList<>();

        listaCalculatoare.add(new Calculator(1, "ASUS", "Intel i5", 16, 3500));
        listaCalculatoare.add(new Calculator(2, "Lenovo", "AMD Ryzen 5", 8, 2800));
        listaCalculatoare.add(new Calculator(3, "HP", "Intel i7", 32, 4500));

        adapter = new CalculatorAdapter(this, listaCalculatoare);
        listViewCalculatoare.setAdapter(adapter);

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {

                        Intent data = result.getData();

                        String producator = data.getStringExtra("producator");
                        String procesor = data.getStringExtra("procesor");
                        int ram = data.getIntExtra("ram", 0);
                        double pret = data.getDoubleExtra("pret", 0);

                        Calculator calculator = new Calculator(
                                producator, procesor, ram, pret
                        );

                        listaCalculatoare.add(calculator);
                        adapter.notifyDataSetChanged();
                    }
                }
        );

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugaCalculator.class);
            launcher.launch(intent);
        });
    }
}