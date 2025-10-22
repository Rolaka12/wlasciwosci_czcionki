package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    String[] cytaty = {"Dzień dobry", "Good morning", "Buenos dias"};
    int aktualnyRozmiarCzcionki;
    int aktualnyIndexCytatu;
    SharedPreferences preferencje;
    TextView rozmiar_czcionki_tekst;
    SeekBar suwak;
    TextView napis_cytatu;
    Button kolejny_cytat;
    Button zapisz_preferencje;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        preferencje = getSharedPreferences("Ustawienia aplikacji", Context.MODE_PRIVATE);
        rozmiar_czcionki_tekst = findViewById(R.id.rozmiar_czcionki_tekst);
        suwak = findViewById(R.id.suwak);
        napis_cytatu = findViewById(R.id.napis_cytatu);
        kolejny_cytat = findViewById(R.id.kolejny_cytat);
        zapisz_preferencje = findViewById(R.id.zapisz_preferencje);
        aktualnyIndexCytatu = preferencje.getInt("aktualnyIndexCytatu", 0);
        aktualnyRozmiarCzcionki = preferencje.getInt("aktualnyRozmiarCzcionki", 20);
        rozmiar_czcionki_tekst.setText("Rozmiar: "+aktualnyRozmiarCzcionki);
        napis_cytatu.setText(cytaty[aktualnyIndexCytatu%cytaty.length]);
        napis_cytatu.setTextSize(aktualnyRozmiarCzcionki);
        suwak.setProgress(aktualnyRozmiarCzcionki);
        suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                rozmiar_czcionki_tekst.setText("Rozmiar: "+progress);
                napis_cytatu.setTextSize(progress);
                aktualnyRozmiarCzcionki = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        kolejny_cytat.setOnClickListener(v -> {
            aktualnyIndexCytatu+=1;
            napis_cytatu.setText(cytaty[(aktualnyIndexCytatu)%cytaty.length]);
        });

        zapisz_preferencje.setOnClickListener(v -> {
            SharedPreferences.Editor edytor = preferencje.edit();
            edytor.putInt("aktualnyRozmiarCzcionki", aktualnyRozmiarCzcionki);
            edytor.putInt("aktualnyIndexCytatu", aktualnyIndexCytatu);
            edytor.apply();
            Toast.makeText(this, "Pomyślnie zapisano preferencje", Toast.LENGTH_LONG).show();
        });
    }
}