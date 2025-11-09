package com.student.unicalc;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class VitesseActivity extends AppCompatActivity {

    EditText etVitesse;
    Spinner spinnerDe, spinnerVers;
    Button btnConvertir;
    TextView tvResultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vitesse);

        // Bouton retour
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Conversion Vitesse");
        }

        etVitesse = findViewById(R.id.etVitesse);
        spinnerDe = findViewById(R.id.spinnerVitesseDe);
        spinnerVers = findViewById(R.id.spinnerVitesseVers);
        btnConvertir = findViewById(R.id.btnConvertirVitesse);
        tvResultat = findViewById(R.id.tvResultatVitesse);

        // Remplir les spinners
        String[] unites = {"km/h", "m/s", "mph"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, unites);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDe.setAdapter(adapter);
        spinnerVers.setAdapter(adapter);

        btnConvertir.setOnClickListener(v -> convertir());
    }

    void convertir() {
        String valeurStr = etVitesse.getText().toString();

        if (valeurStr.isEmpty()) {
            Toast.makeText(this, "Entrez une valeur", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double valeur = Double.parseDouble(valeurStr);
            String uniteDe = spinnerDe.getSelectedItem().toString();
            String uniteVers = spinnerVers.getSelectedItem().toString();

            // Convertir tout en m/s d'abord
            double ms = 0;

            if (uniteDe.equals("km/h")) {
                ms = valeur / 3.6;
            } else if (uniteDe.equals("m/s")) {
                ms = valeur;
            } else if (uniteDe.equals("mph")) {
                ms = valeur * 0.44704;
            }

            // Convertir de m/s vers l'unité finale
            double resultat = 0;

            if (uniteVers.equals("km/h")) {
                resultat = ms * 3.6;
            } else if (uniteVers.equals("m/s")) {
                resultat = ms;
            } else if (uniteVers.equals("mph")) {
                resultat = ms / 0.44704;
            }

            tvResultat.setText(String.format("%.2f %s", resultat, uniteVers));

        } catch (Exception e) {
            Toast.makeText(this, "Valeur invalide", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}