/*
 * Projet : Wanderly
 * Fichier : SearchActivity.java
 * Description : Recherche et filtrage des expériences
 * Responsable : Imane Boufardi
 */

package com.yourguide.wanderlyy;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.content.Intent;
import android.widget.CheckBox;
import android.view.View;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        ImageButton btnBack = findViewById(R.id.btnBack);
        EditText edtDestination = findViewById(R.id.edtDestination);
        Spinner spinnerCategory = findViewById(R.id.spinnerCategory);
        SeekBar seekBudget = findViewById(R.id.seekBudget);
        TextView txtBudget = findViewById(R.id.txtBudget);
        Button btnSearch = findViewById(R.id.btnSearch);
        TextView txtResultCount = findViewById(R.id.txtResultCount);
        LinearLayout layoutResults = findViewById(R.id.layoutResults);
        CheckBox checkAvailable = findViewById(R.id.checkAvailable);

        // Liste des catégories

        String[] categories = {
                "Toutes les catégories",
                "Culture",
                "Aventure",
                "Nature",
                "Cuisine"
        };

        ArrayAdapter<String> categoryAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        categories);

        categoryAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerCategory.setAdapter(categoryAdapter);
        String categorieRecue = getIntent().getStringExtra("categorie");
        if (categorieRecue != null) {
            spinnerCategory.setSelection(categoryAdapter.getPosition(categorieRecue));
        }

        // Données des expériences

        String[] experiences = {
                "Désert d'Agafay",
                "Visite de Chefchaouen",
                "Montgolfière à Marrakech",
                "Cascades d'Ouzoud",
                "Cours de cuisine marocaine",
                "Quad dans la Palmeraie",
                "Excursion dans la vallée de l'Ourika",
                "Découverte d'Essaouira",
                "Visite guidée de la médina de Fès",
                "Initiation au surf",
                "Expérience hammam marocain",
                "Atelier de poterie traditionnelle",
                "Découverte d'Aït Ben Haddou",
                "Nuit sous les étoiles dans le désert",
                "Atelier de pâtisserie marocaine"
        };

        String[] destinations = {
                "Marrakech",
                "Chefchaouen",
                "Marrakech",
                "Azilal",
                "Marrakech",
                "Marrakech",
                "Ourika",
                "Essaouira",
                "Fès",
                "Taghazout",
                "Marrakech",
                "Safi",
                "Ouarzazate",
                "Merzouga",
                "Marrakech"
        };

        String[] types = {
                "Aventure",
                "Culture",
                "Aventure",
                "Nature",
                "Cuisine",
                "Aventure",
                "Nature",
                "Culture",
                "Culture",
                "Aventure",
                "Culture",
                "Culture",
                "Culture",
                "Aventure",
                "Cuisine"
        };

        int[] prix = {
                350, 450, 1500, 300, 400,
                450, 250, 350, 200, 300,
                350, 180, 650, 1800, 300
        };

        boolean[] disponibilites = {
                true, false, true, true, false,
                true, true, false, true, true,
                false, true, true, false, true
        };

        // Liste des résultats

        ArrayList<String> resultats = new ArrayList<>();
        ArrayList<Integer> positions = new ArrayList<>();

        Runnable updateResultsView = () -> {
            layoutResults.removeAllViews();
            for (int j = 0; j < resultats.size(); j++) {
                final int currentJ = j;
                final int originalPos = positions.get(currentJ);
                TextView itemView = new TextView(this);
                itemView.setText(resultats.get(currentJ));
                itemView.setTextSize(16);
                itemView.setTextColor(getResources().getColor(R.color.navy, null));
                itemView.setPadding(16, 16, 16, 16);
                itemView.setBackgroundResource(android.R.drawable.list_selector_background);

                itemView.setOnClickListener(v -> {
                    Intent intent = new Intent(
                            SearchActivity.this,
                            ExperienceDetailsActivity.class);
                    intent.putExtra("position", originalPos);
                    startActivity(intent);
                });

                layoutResults.addView(itemView);

                if (currentJ < resultats.size() - 1) {
                    View divider = new View(this);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT, 1);
                    params.setMargins(0, 4, 0, 4);
                    divider.setLayoutParams(params);
                    divider.setBackgroundColor(getResources().getColor(R.color.border, null));
                    layoutResults.addView(divider);
                }
            }
        };

        // Affichage initial de toutes les expériences

        for (int i = 0; i < experiences.length; i++) {

            resultats.add(experiences[i] + "\n"
                    + destinations[i] + " - "
                    + prix[i] + " MAD");
            positions.add(i);
        }

        updateResultsView.run();

        txtResultCount.setText(resultats.size() + " expérience(s)");

        // Gestion du budget

        seekBudget.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(SeekBar seekBar,
                                                  int progress,
                                                  boolean fromUser) {

                        txtBudget.setText(progress + " MAD");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                });

        // Recherche et filtrage

        btnSearch.setOnClickListener(v -> {

            String destination = edtDestination.getText()
                    .toString().trim().toLowerCase();

            String categorie = spinnerCategory.getSelectedItem()
                    .toString();

            int budget = seekBudget.getProgress();

            resultats.clear();
            positions.clear();

            for (int i = 0; i < experiences.length; i++) {

                boolean destinationValide =
                        destinations[i].toLowerCase().contains(destination)
                                || experiences[i].toLowerCase().contains(destination);

                boolean categorieValide =
                        categorie.equals("Toutes les catégories")
                                || types[i].equals(categorie);

                boolean budgetValide = prix[i] <= budget;

                boolean disponibiliteValide =
                        !checkAvailable.isChecked() || disponibilites[i];

                if (destinationValide
                        && categorieValide
                        && budgetValide
                        && disponibiliteValide) {

                    resultats.add(experiences[i] + "\n"
                            + destinations[i] + " - "
                            + prix[i] + " MAD");

                    positions.add(i);
                }
            }

            updateResultsView.run();

            txtResultCount.setText(
                    resultats.size() + " expérience(s)");

            if (resultats.isEmpty()) {

                Toast.makeText(this,
                        "R.string.no_results",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Retour vers l'accueil

        btnBack.setOnClickListener(v -> {
            finish();
        });

        btnSearch.performClick();

    }
}
