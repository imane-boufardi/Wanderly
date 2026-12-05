/*
 * Projet : Wanderly
 * Fichier : LoginActivity.java
 * Description : Gestion de la connexion
 * Responsable : Imane Boufardi
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPassword = findViewById(R.id.edtPassword);
        CheckBox checkRemember = findViewById(R.id.checkRemember);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView txtForgot = findViewById(R.id.txtForgot);
        String emailRecu = getIntent().getStringExtra("email");

        if (emailRecu != null) {
            edtEmail.setText(emailRecu);
        }

        btnLogin.setOnClickListener(v -> {

            String email = edtEmail.getText().toString();
            String mdp = edtPassword.getText().toString();

            if (email.isEmpty() || mdp.isEmpty()) {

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

            } else {

                Toast.makeText(this,
                        "R.string.login_success",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this,
                        HomeActivity.class);

                intent.putExtra("email", email);

                startActivity(intent);
                finish();
            }
        });

        btnRegister.setOnClickListener(v -> {

            Intent intent = new Intent(LoginActivity.this,
                    RegisterActivity.class);

            startActivity(intent);
        });

        txtForgot.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(this);

            builder.setTitle("Mot de passe oublié");

            builder.setMessage(
                    "Veuillez contacter le support Wanderly.");

            builder.setPositiveButton("OK", null);

            builder.show();
        });
    }
}