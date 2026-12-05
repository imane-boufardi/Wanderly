/*
 * Projet : Wanderly
 * Fichier : MyBookingsActivity.java
 * Description : Gestion des réservations du client
 * Responsable : Wiam Alaalaoui
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import java.util.ArrayList;
import android.app.DatePickerDialog;
import java.util.Calendar;

public class MyBookingsActivity extends AppCompatActivity {
    public static ArrayList<String> experiencesEnregistrees =
            new ArrayList<>();

    public static ArrayList<String> referencesEnregistrees =
            new ArrayList<>();

    public static ArrayList<String> datesEnregistrees =
            new ArrayList<>();

    public static ArrayList<Integer> prixEnregistres =
            new ArrayList<>();

    public static ArrayList<String> statutsEnregistres =
            new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        ImageButton btnBack = findViewById(R.id.btnBack);
        Button btnExplore = findViewById(R.id.btnExplore);

        TextView txtBookingCount = findViewById(R.id.txtBookingCount);
        TextView txtEmptyBookings = findViewById(R.id.txtEmptyBookings);

        Spinner spinnerStatus = findViewById(R.id.spinnerStatus);
        ListView listBookings = findViewById(R.id.listBookings);

        // Filtre des réservations

        String[] filtres = {
                "Toutes les réservations",
                "Confirmées",
                "Annulées"
        };

        ArrayAdapter<String> adapterStatus = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                filtres);

        adapterStatus.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerStatus.setAdapter(adapterStatus);

        // Données temporaires

        // Données des réservations enregistrées

        ArrayList<String> experiences = experiencesEnregistrees;

        ArrayList<String> references = referencesEnregistrees;

        ArrayList<String> dates = datesEnregistrees;

        ArrayList<Integer> prix = prixEnregistres;

        ArrayList<String> statuts = statutsEnregistres;

        ArrayList<String> reservations = new ArrayList<>();
        ArrayList<Integer> positions = new ArrayList<>();

        ArrayAdapter<String> adapterBookings = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                reservations);

        listBookings.setAdapter(adapterBookings);
        listBookings.setEmptyView(txtEmptyBookings);

        txtBookingCount.setText(
                String.valueOf(experiences.size()));

        // Filtrage des réservations

        spinnerStatus.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        reservations.clear();
                        positions.clear();

                        for (int i = 0; i < experiences.size(); i++) {

                            if (position == 0
                                    || (position == 1
                                    && statuts.get(i).equals("Confirmée"))
                                    || (position == 2
                                    && statuts.get(i).equals("Annulée"))) {

                                reservations.add(
                                        experiences.get(i)
                                                + "\n" + 	references.get(i)
                                                + "\nDate : " + dates.get(i)
                                                + "\nPrix : " + prix.get(i) + " MAD"
                                                + "\nStatut : " + statuts.get(i));

                                positions.add(i);
                            }
                        }

                        adapterBookings.notifyDataSetChanged();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        // Consultation d'une réservation

        // Consultation et annulation d'une réservation

        listBookings.setOnItemClickListener(
                (parent, view, position, id) -> {

                    int i = positions.get(position);

                    AlertDialog.Builder dialogue = new AlertDialog.Builder(this);

                    dialogue.setTitle(experiences.get(i));

                    dialogue.setMessage(
                            "Référence : " + references.get(i)
                                    + "\nDate : " + dates.get(i)
                                    + "\nPrix : " + prix.get(i) + " MAD"
                                    + "\nStatut : " + statuts.get(i));

                    dialogue.setPositiveButton("Fermer", null);

                    if (statuts.get(i).equals("Confirmée")) {
                        dialogue.setNeutralButton(
                                "Modifier la date", (dialog, which) -> {

                                    Calendar calendrier = Calendar.getInstance();

                                    DatePickerDialog datePicker = new DatePickerDialog(
                                            MyBookingsActivity.this,
                                            (viewDate, year, month, dayOfMonth) -> {

                                                String nouvelleDate = dayOfMonth + "/"
                                                        + (month + 1) + "/" + year;

                                                dates.set(i, nouvelleDate);

                                                recreate();

                                                Toast.makeText(this,
                                                        "R.string.date_updated",
                                                        Toast.LENGTH_SHORT).show();

                                            },

                                            calendrier.get(Calendar.YEAR),
                                            calendrier.get(Calendar.MONTH),
                                            calendrier.get(Calendar.DAY_OF_MONTH)
                                    );

                                    datePicker.getDatePicker().setMinDate(
                                            System.currentTimeMillis());

                                    datePicker.show();
                                });
                        dialogue.setNegativeButton(
                                "Annuler la réservation", (dialog, which) -> {

                                    new AlertDialog.Builder(this)
                                            .setTitle("Annulation")
                                            .setMessage("Voulez-vous vraiment annuler cette réservation ?")

                                            .setPositiveButton("Oui", (d, w) -> {

                                                statuts.set(i, "Annulée");

                                                recreate();

                                                Toast.makeText(this,
                                                        "R.string.booking_cancelled",
                                                        Toast.LENGTH_SHORT).show();
                                            })

                                            .setNegativeButton("Non", null)
                                            .show();
                                });
                    }

                    dialogue.show();
                });

        // Bouton retour

        btnBack.setOnClickListener(v -> finish());

        // Bouton explorer

        btnExplore.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MyBookingsActivity.this,
                    HomeActivity.class);

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                    | Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(intent);
            finish();
        });
    }
}