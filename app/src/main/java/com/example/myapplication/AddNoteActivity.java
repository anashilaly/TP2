package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AddNoteActivity extends AppCompatActivity {
    private EditText etNom, etDescription;
    private TextView tvSelectedDate;
    private LinearLayout datePickerButton;
    private Spinner spinnerPriorite;
    private Button btnSave;
    private String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etNom = findViewById(R.id.etNom);
        etDescription = findViewById(R.id.etDescription);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        datePickerButton = findViewById(R.id.datePickerButton);
        spinnerPriorite = findViewById(R.id.spinnerPriorite);
        btnSave = findViewById(R.id.btnSave);

        // Configuration du Spinner
        String[] priorites = {"Basse", "Moyenne", "Haute"};
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, priorites);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriorite.setAdapter(adapterSpinner);

        // DatePicker au clic
        datePickerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        // Bouton Enregistrer
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = etNom.getText().toString().trim();
                String description = etDescription.getText().toString().trim();
                String priorite = spinnerPriorite.getSelectedItem().toString();

                if (nom.isEmpty() || description.isEmpty() || selectedDate.isEmpty()) {
                    Toast.makeText(AddNoteActivity.this,
                            "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                Note newNote = new Note(nom, description, selectedDate, priorite);
                NoteListActivity.addNote(newNote);

                Toast.makeText(AddNoteActivity.this,
                        "Note ajoutée avec succès", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                        tvSelectedDate.setText(selectedDate);
                        tvSelectedDate.setTextColor(getResources().getColor(R.color.navy_dark));
                    }
                },
                year, month, day
        );

        datePickerDialog.show();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (v instanceof EditText) {
                int[] outRect = new int[2];
                v.getLocationOnScreen(outRect);
                if (!isPointInsideView(event.getRawX(), event.getRawY(), v)) {
                    v.clearFocus();
                    hideKeyboard(v);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    private boolean isPointInsideView(float x, float y, View view) {
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        int viewX = location[0];
        int viewY = location[1];
        return (x > viewX && x < (viewX + view.getWidth()) &&
                y > viewY && y < (viewY + view.getHeight()));
    }

    private void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}