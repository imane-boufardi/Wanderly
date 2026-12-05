/*
 * Projet : Wanderly
 * Fichier : FavoritesActivity.java
 * Description : Gestion des expériences favorites
 * Responsable : Wiam Alaalaoui
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity {

    public static ArrayList<Integer> favorisEnregistres =
            new ArrayList<>();
    private boolean premiereOuverture = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        ImageButton btnBack = findViewById(R.id.btnBack);
        Button btnExplore = findViewById(R.id.btnExplore);

        TextView txtFavoriteCount = findViewById(R.id.txtFavoriteCount);

        ListView listFavorites = findViewById(R.id.listFavorites);

        LinearLayout layoutEmptyFavorites =
                findViewById(R.id.layoutEmptyFavorites);

        // Données des expériences

        String[] experiences = {
                "Désert d'Agafay",
                "Visite de Chefchaouen",
                "Montgolfière à Marrakech",
                "Cascades d'Ouzoud",
                "Cours de cuisine marocaine"
        };

        int[] prix = {350, 450, 1500, 300, 400};

        ArrayList<String> favoris = new ArrayList<>();
        ArrayList<Integer> positions = new ArrayList<>();

        // Favoris temporaires

        positions.add(0);
        positions.add(2);

        for (int i : positions) {

            favoris.add(experiences[i]
                    + "\n" + prix[i] + " MAD");
        }

        // Adaptateur

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                favoris);

        listFavorites.setAdapter(adapter);

        listFavorites.setEmptyView(layoutEmptyFavorites);

        txtFavoriteCount.setText(
                String.valueOf(favoris.size()));

        // Sélection d'un favori

        listFavorites.setOnItemClickListener(
                (parent, view, position, id) -> {

                    new AlertDialog.Builder(this)
                            .setTitle(experiences[positions.get(position)])

                            .setItems(new String[]{
                                    "Voir les détails",
                                    "Retirer des favoris"
                            }, (dialog, which) -> {

                                if (which == 0) {

                                    Intent intent = new Intent(
                                            FavoritesActivity.this,
                                            ExperienceDetailsActivity.class);

                                    intent.putExtra("position",
                                            positions.get(position));

                                    startActivity(intent);

                                } else {

                                    favoris.remove(position);
                                    positions.remove(position);

                                    adapter.notifyDataSetChanged();

                                    txtFavoriteCount.setText(
                                            String.valueOf(favoris.size()));

                                    Toast.makeText(this,
                                            "Expérience retirée des favoris",
                                            Toast.LENGTH_SHORT).show();
                                }
                            })
                            .show();
                });

        // Bouton retour

        btnBack.setOnClickListener(v -> finish());

        // Bouton explorer

        btnExplore.setOnClickListener(v -> {

            Intent intent = new Intent(
                    FavoritesActivity.this,
                    HomeActivity.class);

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(intent);
            finish();
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        if (premiereOuverture) {

            premiereOuverture = false;

        } else {

            recreate();
        }
    }
}