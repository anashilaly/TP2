package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView tvNomDetail, tvDescriptionDetail, tvDateDetail, tvPrioriteDetail;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        tvNomDetail = findViewById(R.id.tvNomDetail);
        tvDescriptionDetail = findViewById(R.id.tvDescriptionDetail);
        tvDateDetail = findViewById(R.id.tvDateDetail);
        tvPrioriteDetail = findViewById(R.id.tvPrioriteDetail);
        btnRetour = findViewById(R.id.btnRetour);

        String nom = getIntent().getStringExtra("nom");
        String description = getIntent().getStringExtra("description");
        String date = getIntent().getStringExtra("date");
        String priorite = getIntent().getStringExtra("priorite");

        tvNomDetail.setText("Nom: " + nom);
        tvDescriptionDetail.setText("Description: " + description);
        tvDateDetail.setText("Date: " + date);
        tvPrioriteDetail.setText("Priorité: " + priorite);

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
