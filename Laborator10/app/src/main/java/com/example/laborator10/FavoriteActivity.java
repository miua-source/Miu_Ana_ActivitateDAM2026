package com.example.laborator10;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class FavoriteActivity extends AppCompatActivity {

    private ListView listViewFavorite;
    private ArrayList<Calculator> listaFavorite;
    private CalculatorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        SetariUtils.aplicaSetari(this, findViewById(android.R.id.content));

        listViewFavorite = findViewById(R.id.listViewFavorite);

        listaFavorite = new ArrayList<>();
        listaFavorite.addAll(FavoriteUtils.getFavorite(this));

        adapter = new CalculatorAdapter(this, listaFavorite);
        listViewFavorite.setAdapter(adapter);


        listViewFavorite.setOnItemLongClickListener((parent, view, position, id) -> {

            Calculator calculator = listaFavorite.get(position);

            FavoriteUtils.stergeFavorit(this, calculator.getId());

            listaFavorite.remove(position);
            adapter.notifyDataSetChanged();

            Toast.makeText(this, "Eliminat de la favorite!",
                    Toast.LENGTH_SHORT).show();

            return true;
        });
    }
}