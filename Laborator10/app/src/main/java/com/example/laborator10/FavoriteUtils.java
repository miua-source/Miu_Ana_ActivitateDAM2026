package com.example.laborator10;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FavoriteUtils {

    private static final String NUME_PREFERINTE = "FavoriteCalculatoare";
    private static final String CHEIE_FAVORITE = "listaFavorite";

    public static void adaugaFavorit(Context context, Calculator calculator) {

        SharedPreferences preferences = context.getSharedPreferences(
                NUME_PREFERINTE, Context.MODE_PRIVATE);

        String dateExistente = preferences.getString(CHEIE_FAVORITE, "[]");

        try {
            JSONArray lista = new JSONArray(dateExistente);

            // Verificăm dacă obiectul există deja în favorite
            for (int i = 0; i < lista.length(); i++) {
                JSONObject obiect = lista.getJSONObject(i);

                if (obiect.getInt("id") == calculator.getId()) {
                    return;
                }
            }

            JSONObject obiect = new JSONObject();
            obiect.put("id", calculator.getId());
            obiect.put("producator", calculator.getProducator());
            obiect.put("procesor", calculator.getProcesor());
            obiect.put("ram", calculator.getMemorieRAM());
            obiect.put("pret", calculator.getPret());

            lista.put(obiect);

            preferences.edit()
                    .putString(CHEIE_FAVORITE, lista.toString())
                    .apply();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static List<Calculator> getFavorite(Context context) {

        List<Calculator> favorite = new ArrayList<>();

        SharedPreferences preferences = context.getSharedPreferences(
                NUME_PREFERINTE, Context.MODE_PRIVATE);

        String date = preferences.getString(CHEIE_FAVORITE, "[]");

        try {
            JSONArray lista = new JSONArray(date);

            for (int i = 0; i < lista.length(); i++) {
                JSONObject obiect = lista.getJSONObject(i);

                Calculator calculator = new Calculator(
                        obiect.getInt("id"),
                        obiect.getString("producator"),
                        obiect.getString("procesor"),
                        obiect.getInt("ram"),
                        obiect.getDouble("pret")
                );

                favorite.add(calculator);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return favorite;
    }


    public static void stergeFavorit(Context context, int idCalculator) {

        SharedPreferences preferences = context.getSharedPreferences(
                NUME_PREFERINTE, Context.MODE_PRIVATE);

        String date = preferences.getString(CHEIE_FAVORITE, "[]");

        try {
            JSONArray lista = new JSONArray(date);
            JSONArray listaNoua = new JSONArray();

            for (int i = 0; i < lista.length(); i++) {
                JSONObject obiect = lista.getJSONObject(i);

                if (obiect.getInt("id") != idCalculator) {
                    listaNoua.put(obiect);
                }
            }

            preferences.edit()
                    .putString(CHEIE_FAVORITE, listaNoua.toString())
                    .apply();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}