package com.example.gestiauto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VoitureAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        Button btnAjouter = findViewById(R.id.btnAjouter);
        btnAjouter.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AjoutModifierActivity.class);
            startActivity(intent);
        });
        Button btnRechercher = findViewById(R.id.btnRechercher);
        btnRechercher.setOnClickListener(v -> afficherDialogueRecherche());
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
    private void afficherDialogueRecherche() {
        EditText input = new EditText(this);
        input.setHint("Nom de la voiture");

        new AlertDialog.Builder(this)
                .setTitle("Rechercher")
                .setView(input)
                .setPositiveButton("Chercher", (dialog, which) -> {
                    String motCle = input.getText().toString().trim();
                    List<Voiture> resultats = motCle.isEmpty()
                            ? dbHelper.getToutesLesVoitures()
                            : dbHelper.rechercherParNom(motCle);
                    adapter.mettreAJourListe(resultats);
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}