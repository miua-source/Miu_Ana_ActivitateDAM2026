package com.example.laborator10;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class CalculatorDAOImpl implements CalculatorDAO {

    private BazaDeDate bazaDeDate;

    public CalculatorDAOImpl(Context context) {
        bazaDeDate = new BazaDeDate(context) {
        };
    }

    @Override
    public long insertCalculator(Calculator calculator) {

        SQLiteDatabase db = bazaDeDate.getWritableDatabase();

        ContentValues valori = new ContentValues();
        valori.put("producator", calculator.getProducator());
        valori.put("procesor", calculator.getProcesor());
        valori.put("memorieRAM", calculator.getMemorieRAM());
        valori.put("pret", calculator.getPret());

        long rezultat = db.insert("calculatoare", null, valori);

        return rezultat;
    }

    @Override
    public List<Calculator> getAllCalculatoare() {

        List<Calculator> lista = new ArrayList<>();

        SQLiteDatabase db = bazaDeDate.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM calculatoare", null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String producator = cursor.getString(cursor.getColumnIndexOrThrow("producator"));
                String procesor = cursor.getString(cursor.getColumnIndexOrThrow("procesor"));
                int ram = cursor.getInt(cursor.getColumnIndexOrThrow("memorieRAM"));
                double pret = cursor.getDouble(cursor.getColumnIndexOrThrow("pret"));

                Calculator calculator = new Calculator(
                        id, producator, procesor, ram, pret
                );

                lista.add(calculator);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return lista;
    }

    @Override
    public Calculator getCalculatorByProducator(String producator) {
        SQLiteDatabase db = bazaDeDate.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM calculatoare WHERE producator = ?",
                new String[]{producator}
        );

        Calculator calculator = null;

        if (cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String procesor = cursor.getString(cursor.getColumnIndexOrThrow("procesor"));
            int ram = cursor.getInt(cursor.getColumnIndexOrThrow("memorieRAM"));
            double pret = cursor.getDouble(cursor.getColumnIndexOrThrow("pret"));

            calculator = new Calculator(id, producator, procesor, ram, pret);
        }

        cursor.close();
        return calculator;
    }

    @Override
    public int updateCalculator(Calculator calculator) {
        SQLiteDatabase db = bazaDeDate.getWritableDatabase();

        ContentValues valori = new ContentValues();
        valori.put("producator", calculator.getProducator());
        valori.put("procesor", calculator.getProcesor());
        valori.put("memorieRAM", calculator.getMemorieRAM());
        valori.put("pret", calculator.getPret());

        int rezultat = db.update(
                "calculatoare",
                valori,
                "id = ?",
                new String[]{String.valueOf(calculator.getId())}
        );

        return rezultat;
    }

    @Override
    public int deleteCalculator(int id) {
        SQLiteDatabase db = bazaDeDate.getWritableDatabase();

        int rezultat = db.delete(
                "calculatoare",
                "id = ?",
                new String[]{String.valueOf(id)}
        );

        return rezultat;
    }
}