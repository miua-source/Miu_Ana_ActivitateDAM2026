package com.example.laborator10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listViewCalculatoare;
    private Button btnAdauga;
    private Button btnVizualizareFisier;
    private Button btnFavorite;
    private Button btnSetari;

    private ArrayList<Calculator> listaCalculatoare;
    private CalculatorAdapter adapter;
    private CalculatorDAOImpl calculatorDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SetariUtils.aplicaSetari(this, findViewById(android.R.id.content));

        listViewCalculatoare = findViewById(R.id.listViewCalculatoare);
        btnAdauga = findViewById(R.id.btnAdauga);

        btnVizualizareFisier = findViewById(R.id.btnVizualizareFisier);

        btnFavorite = findViewById(R.id.btnFavorite);

        btnSetari = findViewById(R.id.btnSetari);

        calculatorDAO = new CalculatorDAOImpl(this);

        listaCalculatoare = new ArrayList<>();

        adapter = new CalculatorAdapter(this, listaCalculatoare);
        listViewCalculatoare.setAdapter(adapter);

        incarcaCalculatoare();

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugaCalculator.class);
            startActivity(intent);
        });

        btnVizualizareFisier.setOnClickListener(v -> {
            String continut = FisierUtils.citesteFisier(this);

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Calculatoare salvate în fișier")
                    .setMessage(continut.isEmpty() ? "Fișierul este gol!" : continut)
                    .setPositiveButton("OK", null)
                    .show();
        });

        btnFavorite.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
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

        listViewCalculatoare.setOnItemLongClickListener((parent, view, position, id) -> {

            Calculator calculator = listaCalculatoare.get(position);

            FavoriteUtils.adaugaFavorit(this, calculator);

            Toast.makeText(this, "Adaugat la favorite!",
                    Toast.LENGTH_SHORT).show();

            return true;
        });

        btnSetari.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SetariActivity.class);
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

        SetariUtils.aplicaSetari(this, findViewById(android.R.id.content));

        if (calculatorDAO != null && adapter != null) {
            incarcaCalculatoare();
        }
    }
}