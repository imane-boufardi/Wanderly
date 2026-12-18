/*
 * Projet : Wanderly
 * Fichier : BookingActivity.java
 * Description : Gestion de la réservation d'une expérience
 * Responsable : Aya Oufdou
 */

package com.yourguide.wanderlyy;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    private int participants = 1;
    private int prixUnitaire;
    private String dateSelectionnee = "";

    private TextView txtParticipants;
    private TextView txtTotalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        // Récupération des composants

        ImageButton btnBack = findViewById(R.id.btnBack);

        TextView txtExperienceName = findViewById(R.id.txtExperienceName);
        TextView txtLocation = findViewById(R.id.txtLocation);
        TextView txtUnitPrice = findViewById(R.id.txtUnitPrice);
        TextView txtDate = findViewById(R.id.txtDate);

        txtParticipants = findViewById(R.id.txtParticipants);
        txtTotalPrice = findViewById(R.id.txtTotalPrice);

        Button btnMinus = findViewById(R.id.btnMinus);
        Button btnPlus = findViewById(R.id.btnPlus);
        Button btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        EditText edtFullName = findViewById(R.id.edtFullName);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPhone = findViewById(R.id.edtPhone);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        if (SessionManager.currentUserEmail != null && !SessionManager.currentUserEmail.isEmpty()) {
            edtEmail.setText(SessionManager.currentUserEmail);
            String dbName = dbHelper.getNomComplet(SessionManager.currentUserEmail);
            if (dbName != null && !dbName.isEmpty() && !dbName.equals("Voyageur Wanderly")) {
                SessionManager.currentUserName = dbName;
                edtFullName.setText(dbName);
            } else if (SessionManager.currentUserName != null && !SessionManager.currentUserName.isEmpty()) {
                edtFullName.setText(SessionManager.currentUserName);
            }
        }
        dbHelper.close();

        // Récupération des données de l'expérience

        String experience = getIntent().getStringExtra("experience");
        String destination = getIntent().getStringExtra("destination");

        prixUnitaire = getIntent().getIntExtra("prix", 350);

        if (experience == null) {
            experience = "Désert d'Agafay";
        }

        if (destination == null) {
            destination = "Marrakech, Maroc";
        }

        txtExperienceName.setText(experience);
        txtLocation.setText(destination);
        txtUnitPrice.setText(prixUnitaire + " MAD / personne");

        // Restauration des données après un changement d'orientation

        if (savedInstanceState != null) {

            participants = savedInstanceState.getInt("participants", 1);

            dateSelectionnee = savedInstanceState.getString("date", "");

            if (!dateSelectionnee.isEmpty()) {
                txtDate.setText(dateSelectionnee);
            }
        }

        actualiserPrix();

        // Bouton retour

        btnBack.setOnClickListener(v -> {
            finish();
        });

        // Sélection de la date

        txtDate.setOnClickListener(v -> {

            Calendar calendrier = Calendar.getInstance();

            int annee = calendrier.get(Calendar.YEAR);
            int mois = calendrier.get(Calendar.MONTH);
            int jour = calendrier.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialogue = new DatePickerDialog(
                    BookingActivity.this,

                    (view, year, month, dayOfMonth) -> {

                        dateSelectionnee = dayOfMonth + "/"
                                + (month + 1) + "/" + year;

                        txtDate.setText(dateSelectionnee);
                    },

                    annee, mois, jour
            );

            // Interdire les dates passées

            dialogue.getDatePicker().setMinDate(
                    System.currentTimeMillis());

            dialogue.show();
        });

        // Augmenter le nombre de participants

        btnPlus.setOnClickListener(v -> {

            if (participants < 20) {

                participants++;
                actualiserPrix();

            } else {

                Toast.makeText(this,
                        "Maximum 20 participants",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Diminuer le nombre de participants

        btnMinus.setOnClickListener(v -> {

            if (participants > 1) {

                participants--;
                actualiserPrix();
            }
        });

        // Validation de la réservation

        btnConfirmBooking.setOnClickListener(v -> {

            String nom = edtFullName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String telephone = edtPhone.getText().toString().trim();

            if (dateSelectionnee.isEmpty()) {

                Toast.makeText(this,
                        "Veuillez sélectionner une date",
                        Toast.LENGTH_SHORT).show();

            } else if (nom.isEmpty() || email.isEmpty()
                    || telephone.isEmpty()) {

                Toast.makeText(this,
                        "Veuillez remplir tous les champs",
                        Toast.LENGTH_SHORT).show();

            } else if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches()) {

                Toast.makeText(this,
                        "Adresse email invalide",
                        Toast.LENGTH_SHORT).show();

            } else if (!telephone.matches("[+]?[0-9]{10,15}")) {

                Toast.makeText(this,
                        "Numéro de téléphone invalide",
                        Toast.LENGTH_SHORT).show();

            } else {

                new AlertDialog.Builder(this)
                        .setTitle("Confirmation")
                        .setMessage(
                                "Date : " + dateSelectionnee
                                        + "\nParticipants : " + participants
                                        + "\nPrix total : "
                                        + (participants * prixUnitaire)
                                        + " MAD"
                                        + "\n\nConfirmer votre réservation ?"
                        )

                        .setPositiveButton("Oui", (dialog, which) -> {

                            Intent intent = new Intent(
                                    BookingActivity.this,
                                    ConfirmationActivity.class);

                            intent.putExtra("experience",
                                    txtExperienceName.getText().toString());

                            intent.putExtra("destination",
                                    txtLocation.getText().toString());

                            intent.putExtra("date", dateSelectionnee);
                            intent.putExtra("nom", nom);
                            intent.putExtra("email", email);
                            intent.putExtra("telephone", telephone);
                            intent.putExtra("participants", participants);
                            intent.putExtra("total", participants * prixUnitaire);

                            startActivity(intent);
                            finish();
                        })

                        .setNegativeButton("Non", null)
                        .show();
            }
        });
    }

    // Calcul automatique du prix total

    private void actualiserPrix() {

        txtParticipants.setText(String.valueOf(participants));

        int total = participants * prixUnitaire;

        txtTotalPrice.setText(total + " MAD");
    }

    // Sauvegarde des données avant un changement d'orientation

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putInt("participants", participants);

        outState.putString("date", dateSelectionnee);

        super.onSaveInstanceState(outState);
    }
}