/*
 * Projet : Wanderly
 * Fichier : RegisterActivity.java
 * Description : Gestion de l'inscription
 * Responsable : Mohamed Nini
 */

package com.yourguide.wanderlyy;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText edtFirstName = findViewById(R.id.edtFirstName);
        EditText edtLastName = findViewById(R.id.edtLastName);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        CheckBox checkTerms = findViewById(R.id.checkTerms);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView txtLogin = findViewById(R.id.txtLogin);

        btnRegister.setOnClickListener(v -> {

            String prenom = edtFirstName.getText().toString();
            String nom = edtLastName.getText().toString();
            String email = edtEmail.getText().toString();
            String mdp = edtPassword.getText().toString();
            String confirmation = edtConfirmPassword.getText().toString();

            if (prenom.isEmpty() || nom.isEmpty()
                    || email.isEmpty() || mdp.isEmpty()
                    || confirmation.isEmpty()) {

                Toast.makeText(this,
                        "Veuillez remplir tous les champs",
                        Toast.LENGTH_SHORT).show();

            } else if (!email.contains("@")) {

                Toast.makeText(this,
                        "Adresse email invalide",
                        Toast.LENGTH_SHORT).show();

            } else if (mdp.length() < 5) {

                Toast.makeText(this,
                        "Le mot de passe doit contenir au moins 5 caractères",
                        Toast.LENGTH_SHORT).show();

            } else if (!mdp.equals(confirmation)) {

                Toast.makeText(this,
                        "Les mots de passe ne correspondent pas",
                        Toast.LENGTH_SHORT).show();

            } else if (!checkTerms.isChecked()) {

                Toast.makeText(this,
                        "Veuillez accepter les conditions d'utilisation",
                        Toast.LENGTH_SHORT).show();

            } else {
                DatabaseHelper dbHelper = new DatabaseHelper(RegisterActivity.this);
                long id = dbHelper.inscrire(prenom, nom, email, mdp);
                dbHelper.close();

                if (id == -1) {
                    Toast.makeText(this,
                            "Cet e-mail est déjà utilisé",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this,
                            "Inscription réussie !",
                            Toast.LENGTH_SHORT).show();

                    SessionManager.currentUserEmail = email;
                    SessionManager.currentUserName = prenom + " " + nom;

                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.putExtra("email", email);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                }
            }
        });

        txtLogin.setOnClickListener(v -> {
            finish();
        });
    }
}