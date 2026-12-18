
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
                "Cours de cuisine marocaine",
                "Quad dans la Palmeraie",
                "Excursion dans la vallée de l'Ourika",
                "Découverte d'Essaouira",
                "Visite guidée de la médina de Fès",
                "Initiation au surf",
                "Expérience hammam marocain",
                "Atelier de poterie traditionnelle",
                "Découverte d'Aït Ben Haddou",
                "Nuit sous les étoiles dans le désert",
                "Atelier de pâtisserie marocaine"
        };

        String[] destinations = {
                "Marrakech, Maroc",
                "Chefchaouen, Maroc",
                "Marrakech, Maroc",
                "Azilal, Maroc",
                "Marrakech, Maroc",
                "Marrakech, Maroc",
                "Ourika, Maroc",
                "Essaouira, Maroc",
                "Fès, Maroc",
                "Taghazout, Maroc",
                "Marrakech, Maroc",
                "Safi, Maroc",
                "Ouarzazate, Maroc",
                "Merzouga, Maroc",
                "Marrakech, Maroc"
        };

        String[] notes = {
                "4,8/5",
                "4,9/5",
                "4,9/5",
                "4,7/5",
                "4,8/5",
                "4,8/5",
                "4,7/5",
                "4,8/5",
                "4,9/5",
                "4,8/5",
                "4,9/5",
                "4,7/5",
                "4,9/5",
                "4,9/5",
                "4,8/5"
        };

        String[] durees = {
                "4 heures",
                "8 heures",
                "3 heures",
                "6 heures",
                "3 heures",
                "2 heures",
                "6 heures",
                "7 heures",
                "3 heures",
                "2 heures",
                "2 heures",
                "2 heures",
                "8 heures",
                "2 jours",
                "3 heures"
        };

        String[] descriptions = {
                "Découvrez les paysages du désert d'Agafay et profitez d'une aventure inoubliable.",
                "Explorez les ruelles bleues de Chefchaouen et découvrez son patrimoine culturel.",
                "Admirez Marrakech depuis le ciel lors d'un vol exceptionnel en montgolfière.",
                "Découvrez les magnifiques cascades d'Ouzoud au cœur de la nature.",
                "Apprenez à préparer des plats marocains traditionnels avec un chef local.",
                "Partez à l'aventure en quad et explorez les paysages de la Palmeraie de Marrakech.",
                "Découvrez les villages berbères et les paysages naturels de la vallée de l'Ourika.",
                "Explorez Essaouira, sa médina, son port et ses magnifiques plages.",
                "Partez à la découverte de la médina de Fès et de son riche patrimoine historique.",
                "Découvrez les sensations du surf sur les vagues de Taghazout avec un moniteur.",
                "Profitez d'un moment de détente avec une expérience traditionnelle de hammam marocain.",
                "Découvrez l'artisanat marocain et apprenez les bases de la poterie traditionnelle.",
                "Visitez le célèbre village fortifié d'Aït Ben Haddou et son architecture traditionnelle.",
                "Vivez une expérience unique dans le désert de Merzouga avec une nuit sous les étoiles.",
                "Apprenez à préparer des pâtisseries marocaines traditionnelles avec un spécialiste."
        };

        String[] inclus = {
                "✓ Transport aller-retour\n✓ Guide accompagnateur\n✓ Balade à dos de chameau\n✓ Thé marocain",

                "✓ Transport aller-retour\n✓ Guide touristique\n✓ Visite de la médina",

                "✓ Transport aller-retour\n✓ Vol en montgolfière\n✓ Petit-déjeuner\n✓ Certificat de vol",

                "✓ Transport aller-retour\n✓ Guide accompagnateur\n✓ Randonnée",

                "✓ Ingrédients\n✓ Chef accompagnateur\n✓ Matériel de cuisine\n✓ Dégustation",

                "✓ Quad\n✓ Casque de protection\n✓ Accompagnateur\n✓ Briefing de sécurité",

                "✓ Transport aller-retour\n✓ Guide local\n✓ Découverte des villages berbères\n✓ Pause déjeuner",

                "✓ Transport aller-retour\n✓ Guide touristique\n✓ Visite de la médina\n✓ Découverte du port",

                "✓ Guide touristique\n✓ Visite de la médina\n✓ Découverte des monuments historiques",

                "✓ Planche de surf\n✓ Combinaison\n✓ Moniteur\n✓ Initiation pratique",

                "✓ Accès au hammam\n✓ Savon noir\n✓ Gommage traditionnel\n✓ Serviettes",

                "✓ Matériel de poterie\n✓ Encadrement par un artisan\n✓ Initiation pratique",

                "✓ Transport aller-retour\n✓ Guide accompagnateur\n✓ Visite du ksar\n✓ Découverte du patrimoine",

                "✓ Transport\n✓ Hébergement dans le désert\n✓ Dîner traditionnel\n✓ Petit-déjeuner",

                "✓ Ingrédients\n✓ Chef accompagnateur\n✓ Matériel de pâtisserie\n✓ Dégustation"
        };

        int[] prix = {
                350, 450, 1500, 300, 400,
                450, 250, 350, 200, 300,
                350, 180, 650, 1800, 300
        };

        int[] images = {
                R.drawable.agafay,
                R.drawable.chefchaouen,
                R.drawable.mongolfiere,
                R.drawable.cascade_ouzoud,
                R.drawable.cuisine_marocaine,

                R.drawable.quad_palmeraie,
                R.drawable.vallee_ourika,
                R.drawable.essaouira,
                R.drawable.medina_fes,
                R.drawable.surf_taghazout,

                R.drawable.hammam_marocain,
                R.drawable.poterie_safi,
                R.drawable.ait_ben_haddou,
                R.drawable.desert_merzouga,
                R.drawable.patisserie_marocaine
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
                        + "4. Dégustation",

                "1. Accueil à la Palmeraie\n"
                        + "2. Présentation du quad et consignes de sécurité\n"
                        + "3. Départ pour la balade\n"
                        + "4. Retour au point de départ",

                "1. Départ vers la vallée de l'Ourika\n"
                        + "2. Découverte des villages berbères\n"
                        + "3. Randonnée dans la vallée\n"
                        + "4. Pause déjeuner",

                "1. Départ vers Essaouira\n"
                        + "2. Visite de la médina\n"
                        + "3. Découverte du port\n"
                        + "4. Temps libre sur la plage",

                "1. Rencontre avec le guide\n"
                        + "2. Découverte de la médina\n"
                        + "3. Visite des monuments historiques\n"
                        + "4. Découverte de l'artisanat local",

                "1. Accueil à Taghazout\n"
                        + "2. Présentation du matériel\n"
                        + "3. Initiation aux techniques de surf\n"
                        + "4. Première séance dans l'eau",

                "1. Accueil au hammam\n"
                        + "2. Préparation et détente\n"
                        + "3. Gommage au savon noir\n"
                        + "4. Moment de relaxation",

                "1. Accueil dans l'atelier\n"
                        + "2. Présentation de la poterie\n"
                        + "3. Création d'un objet en argile\n"
                        + "4. Finitions",

                "1. Départ vers Aït Ben Haddou\n"
                        + "2. Découverte du ksar\n"
                        + "3. Visite guidée du village\n"
                        + "4. Découverte des paysages",

                "1. Arrivée à Merzouga\n"
                        + "2. Découverte du désert\n"
                        + "3. Dîner traditionnel\n"
                        + "4. Nuit sous les étoiles",

                "1. Accueil dans l'atelier\n"
                        + "2. Présentation des ingrédients\n"
                        + "3. Préparation des pâtisseries\n"
                        + "4. Cuisson et dégustation"
        };

        String[] avis = {
                "★★★★★ Sarah\nUne expérience magnifique dans le désert !",
                "★★★★★ Adam\nUne ville magnifique et un excellent guide.",
                "★★★★★ Lina\nUne vue incroyable au lever du soleil.",
                "★★★★☆ Yasmine\nUne très belle journée en pleine nature.",
                "★★★★★ Sofia\nUn atelier convivial et des plats délicieux.",
                "★★★★★ Amine\nUne balade en quad pleine de sensations !",
                "★★★★☆ Salma\nUne magnifique découverte de la nature.",
                "★★★★★ Youssef\nUne ville charmante et une belle ambiance.",
                "★★★★★ Sara\nUne visite très intéressante de la médina.",
                "★★★★★ Adam\nUne excellente initiation au surf.",
                "★★★★★ Lina\nUn vrai moment de détente.",
                "★★★★☆ Mariam\nUne activité créative et très agréable.",
                "★★★★★ Hamza\nUn site historique impressionnant.",
                "★★★★★ Sofia\nUne nuit magique dans le désert.",
                "★★★★★ Aya\nUn atelier gourmand et convivial."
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
