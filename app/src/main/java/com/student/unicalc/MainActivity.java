package com.student.unicalc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvOperation, tvResultat;
    String operationActuelle = "";
    String nombre1 = "";
    String operateur = "";
    boolean nouvelleOperation = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurer la Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvOperation = findViewById(R.id.tvOperation);
        tvResultat = findViewById(R.id.tvResultat);

        // Boutons chiffres
        findViewById(R.id.btn0).setOnClickListener(v -> ajouterChiffre("0"));
        findViewById(R.id.btn1).setOnClickListener(v -> ajouterChiffre("1"));
        findViewById(R.id.btn2).setOnClickListener(v -> ajouterChiffre("2"));
        findViewById(R.id.btn3).setOnClickListener(v -> ajouterChiffre("3"));
        findViewById(R.id.btn4).setOnClickListener(v -> ajouterChiffre("4"));
        findViewById(R.id.btn5).setOnClickListener(v -> ajouterChiffre("5"));
        findViewById(R.id.btn6).setOnClickListener(v -> ajouterChiffre("6"));
        findViewById(R.id.btn7).setOnClickListener(v -> ajouterChiffre("7"));
        findViewById(R.id.btn8).setOnClickListener(v -> ajouterChiffre("8"));
        findViewById(R.id.btn9).setOnClickListener(v -> ajouterChiffre("9"));

        // Bouton point
        findViewById(R.id.btnPoint).setOnClickListener(v -> {
            String texte = tvResultat.getText().toString();
            if (!texte.contains(".")) {
                ajouterChiffre(".");
            }
        });

        // Boutons opérateurs
        findViewById(R.id.btnAdd).setOnClickListener(v -> choisirOperateur("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> choisirOperateur("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> choisirOperateur("×"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> choisirOperateur("÷"));

        // Bouton égal
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculer());

        // Bouton Clear
        findViewById(R.id.btnC).setOnClickListener(v -> {
            tvResultat.setText("0");
            tvOperation.setText("");
            nombre1 = "";
            operateur = "";
            operationActuelle = "";
            nouvelleOperation = false;
        });

        // Bouton Delete
        findViewById(R.id.btnDel).setOnClickListener(v -> supprimerDernierChiffre());
    }

    // Créer le menu dans la Toolbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Gérer les clics sur le menu
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_standard) {
            // Déjà sur Standard (ne rien faire)
            return true;
        } else if (id == R.id.menu_chaleur) {
            // Aller vers Chaleur
            Intent intent = new Intent(MainActivity.this, ChaleurActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_vitesse) {
            // Aller vers Vitesse
            Intent intent = new Intent(MainActivity.this, VitesseActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    void ajouterChiffre(String chiffre) {
        String texte = tvResultat.getText().toString();

        if (nouvelleOperation) {
            tvResultat.setText(chiffre);
            operationActuelle = operationActuelle + chiffre;
            nouvelleOperation = false;
        } else {
            if (texte.equals("0") && !chiffre.equals(".")) {
                tvResultat.setText(chiffre);
                operationActuelle = operationActuelle + chiffre;
            } else {
                tvResultat.setText(texte + chiffre);
                operationActuelle = operationActuelle + chiffre;
            }
        }

        tvOperation.setText(operationActuelle);
    }

    void choisirOperateur(String op) {
        if (!operateur.isEmpty() && !nouvelleOperation) {
            calculer();
        }

        nombre1 = tvResultat.getText().toString();
        operateur = op;
        operationActuelle = operationActuelle + " " + op + " ";
        tvOperation.setText(operationActuelle);
        nouvelleOperation = true;
    }

    void calculer() {
        if (nombre1.isEmpty() || operateur.isEmpty()) {
            return;
        }

        String nombre2 = tvResultat.getText().toString();

        try {
            double n1 = Double.parseDouble(nombre1);
            double n2 = Double.parseDouble(nombre2);
            double resultat = 0;

            switch (operateur) {
                case "+":
                    resultat = n1 + n2;
                    break;
                case "-":
                    resultat = n1 - n2;
                    break;
                case "×":
                    resultat = n1 * n2;
                    break;
                case "÷":
                    if (n2 != 0) {
                        resultat = n1 / n2;
                    } else {
                        tvResultat.setText("Erreur");
                        tvOperation.setText("Division par zéro");
                        return;
                    }
                    break;
            }

            if (resultat == (int) resultat) {
                tvResultat.setText(String.valueOf((int) resultat));
            } else {
                tvResultat.setText(String.format("%.2f", resultat));
            }

            tvOperation.setText(operationActuelle + " = " + tvResultat.getText().toString());

            nombre1 = "";
            operateur = "";
            operationActuelle = tvResultat.getText().toString();
            nouvelleOperation = true;

        } catch (Exception e) {
            tvResultat.setText("Erreur");
            tvOperation.setText("Erreur de calcul");
        }
    }

    void supprimerDernierChiffre() {
        String texte = tvResultat.getText().toString();

        if (texte.length() > 1) {
            texte = texte.substring(0, texte.length() - 1);
            tvResultat.setText(texte);

            if (operationActuelle.length() > 0) {
                operationActuelle = operationActuelle.substring(0, operationActuelle.length() - 1);
                tvOperation.setText(operationActuelle);
            }
        } else {
            tvResultat.setText("0");
            if (operationActuelle.length() > 0) {
                operationActuelle = operationActuelle.substring(0, operationActuelle.length() - 1);
                tvOperation.setText(operationActuelle);
            }
        }
    }
}