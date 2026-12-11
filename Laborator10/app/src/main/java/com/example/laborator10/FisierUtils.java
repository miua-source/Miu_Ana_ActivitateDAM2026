package com.example.laborator10;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FisierUtils {

    private static final String NUME_FISIER = "calculatoare.txt";

    public static void salveazaCalculator(Context context, Calculator calculator) {

        String date = calculator.getId() + " | " +
                calculator.getProducator() + " | " +
                calculator.getProcesor() + " | " +
                calculator.getMemorieRAM() + " GB | " +
                calculator.getPret() + " lei\n";

        try {
            FileOutputStream fos = context.openFileOutput(
                    NUME_FISIER,
                    Context.MODE_APPEND
            );

            fos.write(date.getBytes());
            fos.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static String citesteFisier(Context context) {

        StringBuilder continut = new StringBuilder();

        try {
            FileInputStream fis = context.openFileInput(NUME_FISIER);

            int caracter;

            while ((caracter = fis.read()) != -1) {
                continut.append((char) caracter);
            }

            fis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return continut.toString();
    }
}