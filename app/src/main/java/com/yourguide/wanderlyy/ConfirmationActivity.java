/*
 * Projet : Wanderly
 * Fichier : ConfirmationActivity.java
 * Description : Affichage de la confirmation de réservation, QR Code et exportation PDF
 * Responsable : Aya Oufdou
 */

package com.yourguide.wanderlyy;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

import java.io.File;
import java.io.FileOutputStream;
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

        ImageView imgQrCode = findViewById(R.id.imgQrCode);
        Button btnExportPdf = findViewById(R.id.btnExportPdf);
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

        if (experience == null) experience = "Expérience Wanderly";
        if (destination == null) destination = "Maroc";
        if (date == null) date = "Prochainement";
        if (nom == null) nom = "Client";
        if (email == null || email.isEmpty()) {
            email = SessionManager.currentUserEmail;
        }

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

        // Génération du QR Code

        String qrData = "Wanderly Confirmation\nRef: " + reference + "\nExp: " + experience + "\nDate: " + date + "\nTotal: " + total + " MAD";
        Bitmap qrBitmap = generateQRCode(qrData, 300, 300);
        if (qrBitmap != null) {
            imgQrCode.setImageBitmap(qrBitmap);
        }

        final String finalExp = experience;
        final String finalDest = destination;
        final String finalDate = date;
        final String finalNom = nom;
        final int finalParts = participants;
        final int finalTotal = total;
        final Bitmap finalQrBitmap = qrBitmap;

        // Exportation en PDF

        btnExportPdf.setOnClickListener(v -> {
            exportToPdf(reference, finalExp, finalDest, finalDate, finalNom, finalParts, finalTotal, finalQrBitmap);
        });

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

    private void exportToPdf(String ref, String exp, String dest, String dt, String client, int parts, int total, Bitmap qrBmp) {
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();

        // En-tête avec le logo Wanderly (proportions originales conservées)
        Bitmap logoBmp = BitmapFactory.decodeResource(getResources(), R.drawable.wanderly_logo);
        int logoHeight = 60;
        if (logoBmp != null) {
            int originalWidth = logoBmp.getWidth();
            int originalHeight = logoBmp.getHeight();
            int targetWidth = 140;
            logoHeight = (int) (((float) originalHeight / originalWidth) * targetWidth);
            Bitmap scaledLogo = Bitmap.createScaledBitmap(logoBmp, targetWidth, logoHeight, true);
            canvas.drawBitmap(scaledLogo, 50, 35, paint);
        }

        int titleY = 35 + logoHeight + 20;
        paint.setColor(Color.parseColor("#1A2B49"));
        paint.setTextSize(20);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        canvas.drawText("Récépissé de Réservation", 50, titleY, paint);

        Paint linePaint = new Paint();
        linePaint.setColor(Color.parseColor("#DDDDDD"));
        linePaint.setStrokeWidth(2);
        canvas.drawLine(50, titleY + 15, 545, titleY + 15, linePaint);

        // Informations de réservation
        paint.setTextSize(14);
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
        int y = titleY + 50;

        canvas.drawText("Référence : " + ref, 50, y, paint); y += 30;
        canvas.drawText("Expérience : " + exp, 50, y, paint); y += 30;
        canvas.drawText("Destination : " + dest, 50, y, paint); y += 30;
        canvas.drawText("Date : " + dt, 50, y, paint); y += 30;
        canvas.drawText("Client : " + client, 50, y, paint); y += 30;
        canvas.drawText("Participants : " + parts + " personne(s)", 50, y, paint); y += 30;

        paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        paint.setColor(Color.parseColor("#FF5533"));
        canvas.drawText("Montant total : " + total + " MAD", 50, y, paint); y += 30;

        // Image QR Code centrée horizontalement
        if (qrBmp != null) {
            int qrSize = 190;
            int qrX = (595 - qrSize) / 2;
            Bitmap scaledQr = Bitmap.createScaledBitmap(qrBmp, qrSize, qrSize, false);
            canvas.drawBitmap(scaledQr, qrX, y, paint);

            String caption = "Scannez ce QR Code pour valider votre réservation";
            paint.setTextSize(12);
            paint.setColor(Color.parseColor("#757575"));
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.NORMAL));
            float textWidth = paint.measureText(caption);
            float textX = (595 - textWidth) / 2;
            canvas.drawText(caption, textX, y + qrSize + 25, paint);
        }

        pdfDocument.finishPage(page);

        File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File pdfFile = new File(downloadsDir, "Wanderly_" + ref + ".pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(pdfFile));
            Toast.makeText(this, "PDF téléchargé dans Downloads : " + pdfFile.getName(), Toast.LENGTH_LONG).show();

            Intent intent = new Intent(Intent.ACTION_VIEW);
            Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", pdfFile);
            intent.setDataAndType(uri, "application/pdf");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(intent, "Ouvrir le PDF..."));
        } catch (Exception e) {
            try {
                File internalFile = new File(getExternalFilesDir(null), "Wanderly_" + ref + ".pdf");
                pdfDocument.writeTo(new FileOutputStream(internalFile));
                Toast.makeText(this, "PDF enregistré dans vos fichiers : " + internalFile.getName(), Toast.LENGTH_LONG).show();
            } catch (Exception ex) {
                Toast.makeText(this, "Erreur lors de la génération du PDF", Toast.LENGTH_SHORT).show();
            }
        } finally {
            pdfDocument.close();
        }
    }

    private Bitmap generateQRCode(String text, int width, int height) {
        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, width, height);
            Bitmap bmp = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bmp.setPixel(x, y, bitMatrix.get(x, y) ? Color.BLACK : Color.WHITE);
                }
            }
            return bmp;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Conservation de la référence lors de la rotation

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putString("reference", reference);

        super.onSaveInstanceState(outState);
    }
}
