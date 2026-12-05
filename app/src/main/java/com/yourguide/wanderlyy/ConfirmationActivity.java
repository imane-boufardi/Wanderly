/*
 * Projet : Wanderly
 * Fichier : ConfirmationActivity.java
 * Description : Affichage de la confirmation de réservation
 * Responsable : Aya Oufdou
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class ConfirmationActivity extends AppCompatActivity {

    private String reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        // Récupération des composants

        TextView txtReference = findViewById(R.id.txtReference);
        TextView txtExperienceName = findViewById(R.id.txtExperienceName);
        TextView txtLocation = findViewById(R.id.txtLocation);
        TextView txtDate = findViewById(R.id.txtDate);
        TextView txtParticipants = findViewById(R.id.txtParticipants);
        TextView txtClient = findViewById(R.id.txtClient);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtTotalPrice = findViewById(R.id.txtTotalPrice);

        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        Button btnHome = findViewById(R.id.btnHome);

        // Récupération des données de réservation

        String experience = getIntent().getStringExtra("experience");
        String destination = getIntent().getStringExtra("destination");
        String date = getIntent().getStringExtra("date");
        String nom = getIntent().getStringExtra("nom");
        String email = getIntent().getStringExtra("email");

        int participants = getIntent().getIntExtra("participants", 1);
        int total = getIntent().getIntExtra("total", 0);

        // Génération de la référence

        if (savedInstanceState == null) {

            Random random = new Random();
            reference = "WDL-" + (10000 + random.nextInt(90000));

            // Enregistrement de la réservation

            MyBookingsActivity.experiencesEnregistrees.add(experience);

            MyBookingsActivity.referencesEnregistrees.add(reference);

            MyBookingsActivity.datesEnregistrees.add(date);

            MyBookingsActivity.prixEnregistres.add(total);

            MyBookingsActivity.statutsEnregistres.add("Confirmée");

        } else {

            reference = savedInstanceState.getString("reference");
        }

        // Affichage des informations

        txtReference.setText(reference);
        txtExperienceName.setText(experience);
        txtLocation.setText("Destination : " + destination);
        txtDate.setText("Date : " + date);
        txtParticipants.setText("Participants : " + participants + " personne(s)");
        txtClient.setText("Client : " + nom);
        txtEmail.setText("Email : " + email);
        txtTotalPrice.setText(total + " MAD");

        // Bouton Mes réservations

        btnMyBookings.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfirmationActivity.this,
                    MyBookingsActivity.class);

            startActivity(intent);
        });

        // Retour à l'accueil

        btnHome.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfirmationActivity.this,
                    HomeActivity.class);

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(intent);
            finish();
        });
    }

    // Conservation de la référence lors de la rotation

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putString("reference", reference);

        super.onSaveInstanceState(outState);
    }
}