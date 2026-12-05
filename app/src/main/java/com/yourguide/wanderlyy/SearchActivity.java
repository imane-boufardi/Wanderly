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
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.content.Intent;
import android.widget.CheckBox;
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
        ListView listResults = findViewById(R.id.listResults);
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

        // Données des expériences

        String[] experiences = {
                "Désert d'Agafay",
                "Visite de Chefchaouen",
                "Montgolfière à Marrakech",
                "Cascades d'Ouzoud",
                "Cours de cuisine marocaine"
        };

        String[] destinations = {
                "Marrakech",
                "Chefchaouen",
                "Marrakech",
                "Azilal",
                "Marrakech"
        };

        String[] types = {
                "Aventure",
                "Culture",
                "Aventure",
                "Nature",
                "Cuisine"
        };

        int[] prix = {350, 450, 1500, 300, 400};
        boolean[] disponibilites = {
                true,
                false,
                true,
                true,
                false
        };

        // Liste des résultats

        ArrayList<String> resultats = new ArrayList<>();
        ArrayList<Integer> positions = new ArrayList<>();
        ArrayAdapter<String> resultAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        resultats);

        listResults.setAdapter(resultAdapter);

        // Affichage initial de toutes les expériences

        for (int i = 0; i < experiences.length; i++) {

            resultats.add(experiences[i] + "\n"
                    + destinations[i] + " - "
                    + prix[i] + " MAD");
            positions.add(i);
        }

        resultAdapter.notifyDataSetChanged();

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

            resultAdapter.notifyDataSetChanged();

            txtResultCount.setText(
                    resultats.size() + " expérience(s)");

            if (resultats.isEmpty()) {

                Toast.makeText(this,
                        "R.string.no_results",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Sélection d'une expérience

        listResults.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent = new Intent(
                            SearchActivity.this,
                            ExperienceDetailsActivity.class);

                    intent.putExtra("position",
                            positions.get(position));

                    startActivity(intent);
                });

        // Retour vers l'accueil

        // Retour vers l'accueil

        btnBack.setOnClickListener(v -> {
            finish();
        });

        btnSearch.performClick();

    }
}
