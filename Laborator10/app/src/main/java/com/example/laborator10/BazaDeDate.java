package com.example.laborator10;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public abstract class BazaDeDate extends SQLiteOpenHelper {

    public static final String NUME_BAZA_DATE = "CalculatoareDB";
    public static final int VERSIUNE_BAZA_DATE = 1;

    public BazaDeDate(Context context) {
        super(context, NUME_BAZA_DATE, null, VERSIUNE_BAZA_DATE);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String creareTabela = "CREATE TABLE calculatoare (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "producator TEXT, " +
                "procesor TEXT, " +
                "memorieRAM INTEGER, " +
                "pret REAL)";

        db.execSQL(creareTabela);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS calculatoare");
        onCreate(db);
    }
}