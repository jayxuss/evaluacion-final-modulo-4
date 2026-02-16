package com.app.evaluacionfinal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        Button btnLinkedin = findViewById(R.id.btnLinkedin);
        Button btnWhatsapp = findViewById(R.id.btnWhatsapp);
        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnBack = findViewById(R.id.btnBack);

        // 🔹 LinkedIn
        btnLinkedin.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://www.linkedin.com"));
            startActivity(intent);
        });

        // 🔹 WhatsApp
        btnWhatsapp.setOnClickListener(v -> {
            String numero = "56942962318"; // numero movil
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://wa.me/" + numero));
            startActivity(intent);
        });

        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"donpipetito@gmail.com"});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contacto desde mi App");
            intent.putExtra(Intent.EXTRA_TEXT, "Hola, te escribo desde tu aplicación.");

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
