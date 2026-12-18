/*
 * Projet : Wanderly
 * Fichier : ProfileActivity.java
 * Description : Gestion du profil utilisateur
 * Responsable : Wiam Alaalaoui
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ImageButton btnBack = findViewById(R.id.btnBack);

        TextView txtProfileName = findViewById(R.id.txtProfileName);
        TextView txtProfileEmail = findViewById(R.id.txtProfileEmail);

        EditText edtFirstName = findViewById(R.id.edtFirstName);
        EditText edtLastName = findViewById(R.id.edtLastName);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPhone = findViewById(R.id.edtPhone);

        Switch switchNotifications =
                findViewById(R.id.switchNotifications);

        Button btnSaveProfile = findViewById(R.id.btnSaveProfile);
        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        Button btnFavorites = findViewById(R.id.btnFavorites);
        Button btnLogout = findViewById(R.id.btnLogout);

        // Récupération de l'adresse email et du nom

        String emailRecu = getIntent().getStringExtra("email");
        if (emailRecu == null || emailRecu.isEmpty()) {
            emailRecu = SessionManager.currentUserEmail;
        }

        if (emailRecu != null && !emailRecu.isEmpty()) {
            edtEmail.setText(emailRecu);
            txtProfileEmail.setText(emailRecu);
        } else {
            txtProfileEmail.setText("Email non renseigné");
        }

        if (SessionManager.currentUserName != null && !SessionManager.currentUserName.isEmpty()) {
            txtProfileName.setText(SessionManager.currentUserName);
            String[] parts = SessionManager.currentUserName.split(" ", 2);
            if (parts.length > 0) edtFirstName.setText(parts[0]);
            if (parts.length > 1) edtLastName.setText(parts[1]);
        } else {
            txtProfileName.setText("Utilisateur Wanderly");
        }

        // Modification du profil

        btnSaveProfile.setOnClickListener(v -> {

            String prenom = edtFirstName.getText().toString().trim();
            String nom = edtLastName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String telephone = edtPhone.getText().toString().trim();

            if (prenom.isEmpty() || nom.isEmpty()
                    || email.isEmpty() || telephone.isEmpty()) {

                Toast.makeText(this,
                        "Veuillez remplir tous les champs",
                        Toast.LENGTH_SHORT).show();

            } else if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches()) {

                edtEmail.setError("Adresse email invalide");

            } else if (!telephone.matches("[+]?[0-9]{10,15}")) {

                edtPhone.setError("Numéro de téléphone invalide");

            } else {

                txtProfileName.setText(prenom + " " + nom);
                txtProfileEmail.setText(email);

                Toast.makeText(this,
                        "R.string.profile_updated",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Préférences de notifications

        switchNotifications.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        Toast.makeText(this,
                                "Notifications activées",
                                Toast.LENGTH_SHORT).show();

                    } else {

                        Toast.makeText(this,
                                "Notifications désactivées",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        // Mes réservations

        btnMyBookings.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    MyBookingsActivity.class);

            startActivity(intent);
        });

        // Mes favoris

        btnFavorites.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    FavoritesActivity.class);

            startActivity(intent);
        });

        // Déconnexion

        btnLogout.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Déconnexion")
                    .setMessage("Voulez-vous vraiment vous déconnecter ?")

                    .setPositiveButton("Oui", (dialog, which) -> {

                        Intent intent = new Intent(
                                ProfileActivity.this,
                                LoginActivity.class);

                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                                | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                        startActivity(intent);
                        finish();
                    })

                    .setNegativeButton("Non", null)
                    .show();
        });

        // Bouton retour

        btnBack.setOnClickListener(v -> finish());
    }
}