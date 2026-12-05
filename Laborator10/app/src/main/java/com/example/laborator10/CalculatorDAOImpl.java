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
        return new ArrayList<>();
    }

    @Override
    public Calculator getCalculatorByProducator(String producator) {
        return null;
    }

    @Override
    public int updateCalculator(Calculator calculator) {
        return 0;
    }

    @Override
    public int deleteCalculator(int id) {
        return 0;
    }
}