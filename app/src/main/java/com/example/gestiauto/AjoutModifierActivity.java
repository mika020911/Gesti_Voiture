package com.example.gestiauto;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AjoutModifierActivity extends AppCompatActivity {

    private EditText etNom, etDate;
    private ImageView ivPhoto;
    private Button btnChoisirPhoto, btnEnregistrer;
    private DatabaseHelper dbHelper;

    private Uri uriPhotoSelectionnee = null;
    private int idVoitureEnCours = -1; // -1 = mode ajout

    private final ActivityResultLauncher<String> lanceurGalerie =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(
                                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } catch (SecurityException ignored) {}
                    uriPhotoSelectionnee = uri;
                    ivPhoto.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_modifier);

        dbHelper = new DatabaseHelper(this);

        etNom = findViewById(R.id.etNom);
        etDate = findViewById(R.id.etDate);
        ivPhoto = findViewById(R.id.ivPhoto);
        btnChoisirPhoto = findViewById(R.id.btnChoisirPhoto);
        btnEnregistrer = findViewById(R.id.btnEnregistrer);

        etDate.setOnClickListener(v -> afficherDatePicker());
        btnChoisirPhoto.setOnClickListener(v -> lanceurGalerie.launch("image/*"));
        btnEnregistrer.setOnClickListener(v -> enregistrerVoiture());

        if (getIntent().hasExtra("idvoit")) {
            idVoitureEnCours = getIntent().getIntExtra("idvoit", -1);
            preRemplirFormulaire();
        }
    }

    private void afficherDatePicker() {
        Calendar cal = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, annee, mois, jour) -> {
                    String dateFormatee = String.format("%04d-%02d-%02d", annee, mois + 1, jour);
                    etDate.setText(dateFormatee);
                },
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void preRemplirFormulaire() {
        Voiture v = dbHelper.getVoitureParId(idVoitureEnCours);
        if (v != null) {
            etNom.setText(v.getNom());
            etDate.setText(v.getDatenais());
            if (v.getPhoto() != null && !v.getPhoto().isEmpty()) {
                uriPhotoSelectionnee = Uri.parse(v.getPhoto());
                try {
                    ivPhoto.setImageURI(uriPhotoSelectionnee);
                } catch (Exception ignored) {}
            }
            btnEnregistrer.setText("Modifier");
        }
    }

    private void enregistrerVoiture() {
        String nom = etNom.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String photo = uriPhotoSelectionnee != null ? uriPhotoSelectionnee.toString() : "";

        if (nom.isEmpty()) {
            etNom.setError("Le nom est obligatoire");
            return;
        }

        if (idVoitureEnCours == -1) {
            Voiture nouvelleVoiture = new Voiture(0, nom, date, photo);
            long id = dbHelper.ajouterVoiture(nouvelleVoiture);
            if (id != -1) {
                Toast.makeText(this, "Voiture ajoutée", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
            }
        } else {
            Voiture v = new Voiture(idVoitureEnCours, nom, date, photo);
            int lignes = dbHelper.modifierVoiture(v);
            if (lignes > 0) {
                Toast.makeText(this, "Voiture modifiée", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de la modification", Toast.LENGTH_SHORT).show();
            }
        }
    }
}