/*
 * Projet : Wanderly
 * Fichier : HomeActivity.java
 * Description : Gestion de la page d'accueil
 * Responsable : Imane Boufardi
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.PopupMenu;
import android.util.Log;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Toolbar toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(true);
            getSupportActionBar().setTitle(R.string.app_name);
        }

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        String email = getIntent().getStringExtra("email");

        if (email != null) {
            txtWelcome.setText("Bienvenue, " + email.split("@")[0] + " !");
        }
        TextView txtSearch = findViewById(R.id.txtSearch);

        TextView txtCulture = findViewById(R.id.txtCulture);
        TextView txtAdventure = findViewById(R.id.txtAdventure);
        TextView txtNature = findViewById(R.id.txtNature);
        TextView txtFood = findViewById(R.id.txtFood);

        TextView navHome = findViewById(R.id.navHome);
        TextView navFavorites = findViewById(R.id.navFavorites);
        TextView navBookings = findViewById(R.id.navBookings);
        TextView navProfile = findViewById(R.id.navProfile);

        ListView listExperiences = findViewById(R.id.listExperiences);

        // Liste des expériences

        String[] experiences = {
                "Désert d'Agafay - 350 MAD",
                "Visite de Chefchaouen - 450 MAD",
                "Montgolfière à Marrakech - 1500 MAD",
                "Cascades d'Ouzoud - 300 MAD",
                "Cours de cuisine marocaine - 400 MAD"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                experiences
        );

        listExperiences.setAdapter(adapter);

        // Sélection d'une expérience

        // Sélection d'une expérience

        listExperiences.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent = new Intent(
                            HomeActivity.this,
                            ExperienceDetailsActivity.class);

                    intent.putExtra("position", position);

                    startActivity(intent);
                });
        listExperiences.setOnItemLongClickListener(
                (parent, view, position, id) -> {

                    PopupMenu popup = new PopupMenu(HomeActivity.this, view);

                    popup.getMenuInflater().inflate(
                            R.menu.menu_experience, popup.getMenu());

                    popup.setOnMenuItemClickListener(item -> {

                        if (item.getItemId() == R.id.menu_details) {

                            Intent intent = new Intent(
                                    HomeActivity.this,
                                    ExperienceDetailsActivity.class);

                            intent.putExtra("position", position);
                            startActivity(intent);

                            return true;

                        } else if (item.getItemId() == R.id.menu_add_favorite) {

                            if (!FavoritesActivity.favorisEnregistres.contains(position)) {

                                FavoritesActivity.favorisEnregistres.add(position);

                                Toast.makeText(this,
                                        "R.string.favorite_added",
                                        Toast.LENGTH_SHORT).show();

                            } else {

                                Toast.makeText(this,
                                        "R.string.favorite_exists",
                                        Toast.LENGTH_SHORT).show();
                            }

                            return true;
                        }

                        return false;
                    });

                    popup.show();

                    return true;
                });

        // Recherche

        txtSearch.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    SearchActivity.class);

            startActivity(intent);
        });

// Catégorie Culture

        txtCulture.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    SearchActivity.class);

            intent.putExtra("categorie", "Culture");

            startActivity(intent);
        });

// Catégorie Aventure

        txtAdventure.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    SearchActivity.class);

            intent.putExtra("categorie", "Aventure");

            startActivity(intent);
        });

// Catégorie Nature

        txtNature.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    SearchActivity.class);

            intent.putExtra("categorie", "Nature");

            startActivity(intent);
        });

// Catégorie Cuisine

        txtFood.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    SearchActivity.class);

            intent.putExtra("categorie", "Cuisine");

            startActivity(intent);
        });

        // Barre de navigation

        navHome.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Accueil",
                    Toast.LENGTH_SHORT).show();
        });

        navFavorites.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    FavoritesActivity.class);

            startActivity(intent);
        });

        navBookings.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    MyBookingsActivity.class);

            startActivity(intent);
        });

        navProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    ProfileActivity.class);

            intent.putExtra("email", email);

            startActivity(intent);
        });

    }
    // Création du menu d'options

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_home, menu);

        return true;
    }

    // Gestion des options du menu

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_profile) {

            Intent intent = new Intent(
                    HomeActivity.this,
                    ProfileActivity.class);

            intent.putExtra("email",
                    getIntent().getStringExtra("email"));

            startActivity(intent);

            return true;

        } else if (id == R.id.menu_about) {

            new AlertDialog.Builder(this)
                    .setTitle("À propos de Wanderly")
                    .setMessage("Wanderly est une application de recherche et de réservation d'expériences touristiques.\n\nVersion 1.0")
                    .setPositiveButton("OK", null)
                    .show();

            return true;

        } else if (id == R.id.menu_logout) {

            new AlertDialog.Builder(this)
                    .setTitle("Déconnexion")
                    .setMessage("Voulez-vous vraiment vous déconnecter ?")
                    .setPositiveButton("Oui", (dialog, which) -> {

                        Intent intent = new Intent(
                                HomeActivity.this,
                                LoginActivity.class);

                        startActivity(intent);
                        finish();

                    })
                    .setNegativeButton("Non", null)
                    .show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Wanderly", "HomeActivity : onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Wanderly", "HomeActivity : onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Wanderly", "HomeActivity : onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Wanderly", "HomeActivity : onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Wanderly", "HomeActivity : onDestroy");
    }
}