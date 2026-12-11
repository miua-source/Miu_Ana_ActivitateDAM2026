package com.example.laborator10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class CalculatorAdapter extends ArrayAdapter<Calculator> {

    public CalculatorAdapter(Context context, ArrayList<Calculator> lista) {
        super(context, 0, lista);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.calculator_item, parent, false);
        }

        Calculator calculator = getItem(position);

        TextView tvProducator = convertView.findViewById(R.id.tvProducator);
        TextView tvProcesor = convertView.findViewById(R.id.tvProcesor);
        TextView tvRAM = convertView.findViewById(R.id.tvRAM);
        TextView tvPret = convertView.findViewById(R.id.tvPret);

        tvProducator.setText(calculator.getProducator());
        tvProcesor.setText(calculator.getProcesor());
        tvRAM.setText("RAM: " + calculator.getMemorieRAM() + " GB");
        tvPret.setText("Pret: " + calculator.getPret() + " lei");

        SetariUtils.aplicaSetari(getContext(), convertView);

        return convertView;
    }
}