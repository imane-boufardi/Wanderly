/*
 * Projet : Wanderly
 * Fichier : ExperienceDetailsActivity.java
 * Description : Gestion des détails d'une expérience
 * Responsable : Aya Oufdou
 */

package com.yourguide.wanderlyy;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ExperienceDetailsActivity extends AppCompatActivity {

    private boolean favori = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_experience_details);

        ImageButton btnBack = findViewById(R.id.btnBack);
        ImageButton btnFavorite = findViewById(R.id.btnFavorite);

        TextView txtExperienceName = findViewById(R.id.txtExperienceName);
        TextView txtLocation = findViewById(R.id.txtLocation);
        TextView txtRating = findViewById(R.id.txtRating);
        TextView txtDuration = findViewById(R.id.txtDuration);
        TextView txtDescription = findViewById(R.id.txtDescription);
        TextView txtIncluded = findViewById(R.id.txtIncluded);
        TextView txtPrice = findViewById(R.id.txtPrice);
        Button btnBooking = findViewById(R.id.btnBooking);
        TextView txtProgramme = findViewById(R.id.txtProgramme);
        TextView txtReviews = findViewById(R.id.txtReviews);
        ImageView imgExperience = findViewById(R.id.imgExperience);

        // Récupération de l'expérience sélectionnée

        int position = getIntent().getIntExtra("position", 0);

        // Données des expériences

        String[] noms = {
                "Désert d'Agafay",
                "Visite de Chefchaouen",
                "Montgolfière à Marrakech",
                "Cascades d'Ouzoud",
                "Cours de cuisine marocaine"
        };

        String[] destinations = {
                "Marrakech, Maroc",
                "Chefchaouen, Maroc",
                "Marrakech, Maroc",
                "Azilal, Maroc",
                "Marrakech, Maroc"
        };

        String[] notes = {
                "4,8/5",
                "4,9/5",
                "4,9/5",
                "4,7/5",
                "4,8/5"
        };

        String[] durees = {
                "4 heures",
                "8 heures",
                "3 heures",
                "6 heures",
                "3 heures"
        };

        String[] descriptions = {
                "Découvrez les paysages du désert d'Agafay et profitez d'une aventure inoubliable.",
                "Explorez les ruelles bleues de Chefchaouen et découvrez son patrimoine culturel.",
                "Admirez Marrakech depuis le ciel lors d'un vol exceptionnel en montgolfière.",
                "Découvrez les magnifiques cascades d'Ouzoud au cœur de la nature.",
                "Apprenez à préparer des plats marocains traditionnels avec un chef local."
        };

        String[] inclus = {
                "✓ Transport aller-retour\n✓ Guide accompagnateur\n✓ Balade à dos de chameau\n✓ Thé marocain",

                "✓ Transport aller-retour\n✓ Guide touristique\n✓ Visite de la médina",

                "✓ Transport aller-retour\n✓ Vol en montgolfière\n✓ Petit-déjeuner\n✓ Certificat de vol",

                "✓ Transport aller-retour\n✓ Guide accompagnateur\n✓ Randonnée",

                "✓ Ingrédients\n✓ Chef accompagnateur\n✓ Matériel de cuisine\n✓ Dégustation"
        };

        int[] prix = {350, 450, 1500, 300, 400};
        int[] images = {
                R.drawable.agafay,
                R.drawable.chefchaouen,
                R.drawable.mongolfiere,
                R.drawable.cascade_ouzoud,
                R.drawable.cuisine_marocaine
        };
        String[] programmes = {
                "1. Départ de Marrakech\n"
                        + "2. Découverte du désert d'Agafay\n"
                        + "3. Balade à dos de chameau\n"
                        + "4. Dîner traditionnel",

                "1. Arrivée à Chefchaouen\n"
                        + "2. Visite de la médina\n"
                        + "3. Découverte des ruelles bleues\n"
                        + "4. Temps libre",

                "1. Départ tôt le matin\n"
                        + "2. Préparation de la montgolfière\n"
                        + "3. Vol panoramique\n"
                        + "4. Petit-déjeuner marocain",

                "1. Départ vers Ouzoud\n"
                        + "2. Randonnée guidée\n"
                        + "3. Découverte des cascades\n"
                        + "4. Pause déjeuner",

                "1. Découverte des ingrédients\n"
                        + "2. Préparation des plats marocains\n"
                        + "3. Atelier de cuisine\n"
                        + "4. Dégustation"
        };
        String[] avis = {
                "★★★★★ Sarah\nUne expérience magnifique dans le désert !",

                "★★★★★ Adam\nUne ville magnifique et un excellent guide.",

                "★★★★★ Lina\nUne vue incroyable au lever du soleil.",

                "★★★★☆ Yasmine\nUne très belle journée en pleine nature.",

                "★★★★★ Sofia\nUn atelier convivial et des plats délicieux."
        };

        // Vérification de la position

        if (position < 0 || position >= noms.length) {
            finish();
            return;
        }

        // Affichage des informations

        txtExperienceName.setText(noms[position]);
        txtLocation.setText(destinations[position]);
        txtRating.setText("★ " + notes[position]);
        txtDuration.setText("Durée : " + durees[position]);
        txtDescription.setText(descriptions[position]);
        txtIncluded.setText(inclus[position]);
        txtProgramme.setText(programmes[position]);
        txtReviews.setText(avis[position]);
        imgExperience.setImageResource(images[position]);
        imgExperience.setScaleType(ImageView.ScaleType.CENTER_CROP);
        txtPrice.setText(prix[position] + " MAD");

        // Bouton retour

        btnBack.setOnClickListener(v -> {
            finish();
        });

        // Gestion des favoris

        // Gestion des favoris

        favori = FavoritesActivity.favorisEnregistres.contains(position);

        btnFavorite.setImageResource(favori
                ? android.R.drawable.btn_star_big_on
                : android.R.drawable.btn_star_big_off);

        btnFavorite.setOnClickListener(v -> {

            favori = !favori;

            if (favori) {

                FavoritesActivity.favorisEnregistres.add(position);

                btnFavorite.setImageResource(
                        android.R.drawable.btn_star_big_on);

                Toast.makeText(this,
                        "R.string.favorite_added",
                        Toast.LENGTH_SHORT).show();

            } else {

                FavoritesActivity.favorisEnregistres.remove(
                        Integer.valueOf(position));

                btnFavorite.setImageResource(
                        android.R.drawable.btn_star_big_off);

                Toast.makeText(this,
                        "R.string.favorite_removed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Bouton de réservation

        // Bouton de réservation

        btnBooking.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ExperienceDetailsActivity.this,
                    BookingActivity.class);

            intent.putExtra("experience", noms[position]);
            intent.putExtra("destination", destinations[position]);
            intent.putExtra("prix", prix[position]);

            startActivity(intent);
        });
    }
}