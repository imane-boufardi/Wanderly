/*
 * Projet : Wanderly
 * Fichier : DatabaseHelper.java
 * Description : Gestionnaire de base de données SQLite (Approche 1 - SQLiteOpenHelper)
 * Responsables : Imane Boufardi, Aya Oufdou, Wiam Alaalaoui
 */

package com.yourguide.wanderlyy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "wanderly.db";
    private static final int DB_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE utilisateur (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "prenom TEXT NOT NULL, " +
                "nom TEXT NOT NULL, " +
                "email TEXT NOT NULL UNIQUE, " +
                "mot_de_passe TEXT NOT NULL, " +
                "telephone TEXT)");

        db.execSQL("CREATE TABLE experience (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nom TEXT NOT NULL, " +
                "destination TEXT NOT NULL, " +
                "categorie TEXT NOT NULL, " +
                "prix INTEGER NOT NULL, " +
                "duree TEXT, " +
                "note REAL, " +
                "image TEXT, " +
                "disponible INTEGER NOT NULL DEFAULT 1)");

        db.execSQL("CREATE TABLE reservation (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "reference TEXT NOT NULL UNIQUE, " +
                "experience_id INTEGER NOT NULL, " +
                "nom_client TEXT NOT NULL, " +
                "email TEXT NOT NULL, " +
                "telephone TEXT, " +
                "date_experience TEXT NOT NULL, " +
                "participants INTEGER NOT NULL, " +
                "total INTEGER NOT NULL, " +
                "statut TEXT NOT NULL DEFAULT 'Confirmée', " +
                "FOREIGN KEY (experience_id) REFERENCES experience(id))");

        db.execSQL("CREATE TABLE favori (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "experience_id INTEGER NOT NULL UNIQUE, " +
                "FOREIGN KEY (experience_id) REFERENCES experience(id))");

        // Données initiales des 15 expériences
        exp(db, "Désert d'Agafay", "Marrakech, Maroc", "Aventure", 350, "4 heures", 4.8, "agafay", 1);
        exp(db, "Visite de Chefchaouen", "Chefchaouen, Maroc", "Culture", 450, "8 heures", 4.9, "chefchaouen", 0);
        exp(db, "Montgolfière à Marrakech", "Marrakech, Maroc", "Aventure", 1500, "3 heures", 4.9, "mongolfiere", 1);
        exp(db, "Cascades d'Ouzoud", "Azilal, Maroc", "Nature", 300, "6 heures", 4.7, "cascade_ouzoud", 1);
        exp(db, "Cours de cuisine marocaine", "Marrakech, Maroc", "Cuisine", 400, "3 heures", 4.8, "cuisine_marocaine", 0);
        exp(db, "Quad dans la Palmeraie", "Marrakech, Maroc", "Aventure", 450, "2 heures", 4.8, "quad_palmeraie", 1);
        exp(db, "Excursion dans la vallée de l'Ourika", "Ourika, Maroc", "Nature", 250, "6 heures", 4.7, "vallee_ourika", 1);
        exp(db, "Découverte d'Essaouira", "Essaouira, Maroc", "Culture", 350, "7 heures", 4.8, "essaouira", 1);
        exp(db, "Visite guidée de la médina de Fès", "Fès, Maroc", "Culture", 200, "3 heures", 4.9, "medina_fes", 1);
        exp(db, "Initiation au surf", "Taghazout, Maroc", "Aventure", 300, "2 heures", 4.8, "surf_taghazout", 1);
        exp(db, "Expérience hammam marocain", "Marrakech, Maroc", "Culture", 350, "2 heures", 4.9, "hammam_marocain", 1);
        exp(db, "Atelier de poterie traditionnelle", "Safi, Maroc", "Culture", 180, "2 heures", 4.7, "poterie_safi", 1);
        exp(db, "Découverte d'Aït Ben Haddou", "Ouarzazate, Maroc", "Culture", 650, "8 heures", 4.9, "ait_ben_haddou", 1);
        exp(db, "Nuit sous les étoiles dans le désert", "Merzouga, Maroc", "Aventure", 1800, "2 jours", 4.9, "desert_merzouga", 1);
        exp(db, "Atelier de pâtisserie marocaine", "Marrakech, Maroc", "Cuisine", 300, "3 heures", 4.8, "patisserie_marocaine", 1);

        // Utilisateur par défaut
        ContentValues userVal = new ContentValues();
        userVal.put("prenom", "Imane");
        userVal.put("nom", "Boufardi");
        userVal.put("email", "imane.boufardi@gmail.com");
        userVal.put("mot_de_passe", hashPassword("imane2006"));
        db.insert("utilisateur", null, userVal);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS favori");
        db.execSQL("DROP TABLE IF EXISTS reservation");
        db.execSQL("DROP TABLE IF EXISTS experience");
        db.execSQL("DROP TABLE IF EXISTS utilisateur");
        onCreate(db);
    }

    private void exp(SQLiteDatabase db, String nom, String destination, String categorie,
                     int prix, String duree, double note, String image, int disponible) {
        ContentValues v = new ContentValues();
        v.put("nom", nom);
        v.put("destination", destination);
        v.put("categorie", categorie);
        v.put("prix", prix);
        v.put("duree", duree);
        v.put("note", note);
        v.put("image", image);
        v.put("disponible", disponible);
        db.insert("experience", null, v);
    }

    // ---------- Utilisateur ----------

    public static String hashPassword(String password) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public long inscrire(String prenom, String nom, String email, String motDePasse) {
        ContentValues v = new ContentValues();
        v.put("prenom", prenom);
        v.put("nom", nom);
        v.put("email", email);
        v.put("mot_de_passe", hashPassword(motDePasse));
        return getWritableDatabase().insert("utilisateur", null, v);
    }

    public boolean connecter(String email, String motDePasse) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT id FROM utilisateur WHERE email = ? AND mot_de_passe = ?",
                new String[]{email, hashPassword(motDePasse)});
        boolean ok = c.moveToFirst();
        c.close();
        return ok;
    }

    public String getNomComplet(String email) {
        if (email == null || email.isEmpty()) return "Voyageur Wanderly";
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT prenom, nom FROM utilisateur WHERE email = ?",
                new String[]{email});
        String nomComplet = "";
        if (c.moveToFirst()) {
            String prenom = c.getString(0);
            String nom = c.getString(1);
            if (prenom != null && nom != null) {
                nomComplet = prenom + " " + nom;
            }
        }
        c.close();
        return nomComplet.isEmpty() ? "Voyageur Wanderly" : nomComplet;
    }

    // ---------- Expériences ----------

    public Cursor listerExperiences(String categorie, int budgetMax,
                                    boolean disponiblesSeulement, String destination) {
        StringBuilder sql = new StringBuilder(
                "SELECT id AS _id, nom, destination, categorie, prix, disponible " +
                "FROM experience WHERE prix <= ? AND destination LIKE ?");
        ArrayList<String> args = new ArrayList<>();
        args.add(String.valueOf(budgetMax));
        args.add("%" + destination + "%");
        if (categorie != null && !categorie.equals("Toutes les catégories")) {
            sql.append(" AND categorie = ?");
            args.add(categorie);
        }
        if (disponiblesSeulement) sql.append(" AND disponible = 1");
        return getReadableDatabase().rawQuery(sql.toString(), args.toArray(new String[0]));
    }

    public Cursor getExperience(long id) {
        return getReadableDatabase().rawQuery(
                "SELECT * FROM experience WHERE id = ?", new String[]{String.valueOf(id)});
    }

    // ---------- Réservations ----------

    public long ajouterReservation(String reference, long experienceId, String nomClient,
                                   String email, String telephone, String date,
                                   int participants, int total) {
        ContentValues v = new ContentValues();
        v.put("reference", reference);
        v.put("experience_id", experienceId);
        v.put("nom_client", nomClient);
        v.put("email", email);
        v.put("telephone", telephone);
        v.put("date_experience", date);
        v.put("participants", participants);
        v.put("total", total);
        return getWritableDatabase().insert("reservation", null, v);
    }

    public Cursor listerReservations(String statut) {
        String sql = "SELECT r.id AS _id, r.reference, e.nom AS experience, " +
                "r.date_experience, r.total, r.statut " +
                "FROM reservation r JOIN experience e ON e.id = r.experience_id" +
                (statut != null ? " WHERE r.statut = ?" : "") +
                " ORDER BY r.id DESC";
        return getReadableDatabase().rawQuery(sql, statut != null ? new String[]{statut} : null);
    }

    public int annulerReservation(long id) {
        ContentValues v = new ContentValues();
        v.put("statut", "Annulée");
        return getWritableDatabase().update("reservation", v, "id = ?",
                new String[]{String.valueOf(id)});
    }

    // ---------- Favoris ----------

    public boolean basculerFavori(long experienceId) {
        SQLiteDatabase db = getWritableDatabase();
        int supprimes = db.delete("favori", "experience_id = ?",
                new String[]{String.valueOf(experienceId)});
        if (supprimes > 0) return false;
        ContentValues v = new ContentValues();
        v.put("experience_id", experienceId);
        db.insert("favori", null, v);
        return true;
    }

    public Cursor listerFavoris() {
        return getReadableDatabase().rawQuery(
                "SELECT e.id AS _id, e.nom, e.prix FROM favori f " +
                "JOIN experience e ON e.id = f.experience_id", null);
    }
}
