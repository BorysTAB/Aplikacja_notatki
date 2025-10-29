package com.example.aplikacjanotatki;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    String NAZWA_PLIKU = "plik.txt";
    private EditText poleEdycyjne;
    String[] notatki = {
            "Zakupy: chleb, masło, ser",
            "Do zrobienia: obiad, umyć podłogi",
            "weekend: kino, spacer z psem"
    };
    private ListView lista;
    ArrayAdapter<String> adapterNotatek;
    private ArrayList<String> listaNotatek = new ArrayList<>(Arrays.asList(notatki));
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        poleEdycyjne = findViewById(R.id.poleEdycyjne);
        lista = findViewById(R.id.lista);
        adapterNotatek = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaNotatek);
        lista.setAdapter(adapterNotatek);
    }
    public void dodajNotatke(View view) {
        listaNotatek.add(poleEdycyjne.getText().toString().trim());
        adapterNotatek = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaNotatek);
        lista.setAdapter(adapterNotatek);
        adapterNotatek.notifyDataSetChanged();
    }
    public void zapiszNotatke(View view) {
        try {
            FileOutputStream plik = openFileOutput(NAZWA_PLIKU, MODE_PRIVATE);
            OutputStreamWriter strumienZnakow = new OutputStreamWriter(plik);
            BufferedWriter writer = new BufferedWriter(strumienZnakow);


            for (String linia: listaNotatek) {
                writer.write(linia);
                writer.newLine();
            }
            writer.close();
        }
        catch(IOException e) {
            Toast.makeText(this, "Błąd podczas zapisywania pliku", Toast.LENGTH_SHORT).show();
        }
        adapterNotatek.notifyDataSetChanged();
    }
    public void wyczyscNotatke(View view) {
        listaNotatek.clear();
        adapterNotatek.notifyDataSetChanged();
    }
    public void wczytajNotatke(View view) {
        try {
            FileInputStream strumienPliku = openFileInput(NAZWA_PLIKU);
            InputStreamReader odczytStrumienia = new InputStreamReader(strumienPliku);
            BufferedReader reader = new BufferedReader(odczytStrumienia);

            String linia;
            while ((linia = reader.readLine()) != null) {
                listaNotatek.add(linia);
            }
            adapterNotatek.notifyDataSetChanged();
        }
        catch (IOException e) {
            Toast.makeText(this, "Błąd podczas wczytywania pliku", Toast.LENGTH_SHORT).show();
        }
    }
}