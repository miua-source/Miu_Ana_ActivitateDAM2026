package com.example.laborator10;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class SetariUtils {

    public static void aplicaSetari(Context context, View view) {

        SharedPreferences preferences = context.getSharedPreferences(
                "SetariAplicatie", Context.MODE_PRIVATE
        );

        float dimensiune = preferences.getFloat("dimensiuneText", 18);
        int culoare = preferences.getInt("culoareText", 0xFF000000);

        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setTextSize(dimensiune);
            textView.setTextColor(culoare);
        }

        if (view instanceof ViewGroup) {
            ViewGroup grup = (ViewGroup) view;

            for (int i = 0; i < grup.getChildCount(); i++) {
                aplicaSetari(context, grup.getChildAt(i));
            }
        }
    }
}