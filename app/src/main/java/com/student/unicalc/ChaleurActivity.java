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

public class ChaleurActivity extends AppCompatActivity {

    EditText etChaleur;
    Spinner spinnerDe, spinnerVers;
    Button btnConvertir;
    TextView tvResultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chaleur);

        // Bouton retour
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Conversion Température");
        }

        etChaleur = findViewById(R.id.etChaleur);
        spinnerDe = findViewById(R.id.spinnerChaleurDe);
        spinnerVers = findViewById(R.id.spinnerChaleurVers);
        btnConvertir = findViewById(R.id.btnConvertirChaleur);
        tvResultat = findViewById(R.id.tvResultatChaleur);

        // Remplir les spinners
        String[] unites = {"Celsius (°C)", "Fahrenheit (°F)", "Kelvin (K)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, unites);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDe.setAdapter(adapter);
        spinnerVers.setAdapter(adapter);

        btnConvertir.setOnClickListener(v -> convertir());
    }

    void convertir() {
        String valeurStr = etChaleur.getText().toString();

        if (valeurStr.isEmpty()) {
            Toast.makeText(this, "Entrez une valeur", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double valeur = Double.parseDouble(valeurStr);
            String uniteDe = spinnerDe.getSelectedItem().toString();
            String uniteVers = spinnerVers.getSelectedItem().toString();

            // Convertir tout en Celsius d'abord
            double celsius = 0;

            if (uniteDe.contains("Celsius")) {
                celsius = valeur;
            } else if (uniteDe.contains("Fahrenheit")) {
                celsius = (valeur - 32) * 5 / 9;
            } else if (uniteDe.contains("Kelvin")) {
                celsius = valeur - 273.15;
            }

            // Convertir de Celsius vers l'unité finale
            double resultat = 0;

            if (uniteVers.contains("Celsius")) {
                resultat = celsius;
            } else if (uniteVers.contains("Fahrenheit")) {
                resultat = (celsius * 9 / 5) + 32;
            } else if (uniteVers.contains("Kelvin")) {
                resultat = celsius + 273.15;
            }

            tvResultat.setText(String.format("%.2f", resultat));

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