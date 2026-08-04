package com.example.gestiauto;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VoitureAdapter adapter;
    private DatabaseHelper dbHelper;
    private EditText etRecherche;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        etRecherche = findViewById(R.id.etRecherche);
        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String motCle = s.toString().trim();
                List<Voiture> resultats = motCle.isEmpty()
                        ? dbHelper.getToutesLesVoitures()
                        : dbHelper.rechercherParNom(motCle);
                adapter.mettreAJourListe(resultats);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        ImageButton btnAjouter = findViewById(R.id.btnAjouter);
        btnAjouter.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AjoutModifierActivity.class);
            startActivity(intent);
        });

        ImageButton btnHome = findViewById(R.id.btnHome);
        btnHome.setOnClickListener(v -> {
            etRecherche.setText("");
            chargerListeVoitures();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        chargerListeVoitures();
    }

    private void chargerListeVoitures() {
        List<Voiture> liste = dbHelper.getToutesLesVoitures();
        if (adapter == null) {
            adapter = new VoitureAdapter(this, liste);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.mettreAJourListe(liste);
        }
    }
}