package com.example.laborator10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listViewCalculatoare;
    private Button btnAdauga;

    private ArrayList<Calculator> listaCalculatoare;
    private CalculatorAdapter adapter;
    private CalculatorDAOImpl calculatorDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewCalculatoare = findViewById(R.id.listViewCalculatoare);
        btnAdauga = findViewById(R.id.btnAdauga);

        calculatorDAO = new CalculatorDAOImpl(this);

        listaCalculatoare = new ArrayList<>();

        adapter = new CalculatorAdapter(this, listaCalculatoare);
        listViewCalculatoare.setAdapter(adapter);

        incarcaCalculatoare();

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugaCalculator.class);
            startActivity(intent);
        });

        listViewCalculatoare.setOnItemClickListener((parent, view, position, id) -> {

            Calculator calculator = listaCalculatoare.get(position);

            Intent intent = new Intent(MainActivity.this, AdaugaCalculator.class);

            intent.putExtra("idCalculator", calculator.getId());
            intent.putExtra("producator", calculator.getProducator());
            intent.putExtra("procesor", calculator.getProcesor());
            intent.putExtra("ram", calculator.getMemorieRAM());
            intent.putExtra("pret", calculator.getPret());

            startActivity(intent);
        });

    }

    private void incarcaCalculatoare() {
        listaCalculatoare.clear();
        listaCalculatoare.addAll(calculatorDAO.getAllCalculatoare());
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (calculatorDAO != null && adapter != null) {
            incarcaCalculatoare();
        }
    }
}