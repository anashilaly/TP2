package com.example.myapplication;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {
    private ListView listView;
    private NoteAdapter adapter;
    private static ArrayList<Note> notesList = new ArrayList<>();
    private FrameLayout btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        listView = findViewById(R.id.listViewNotes);
        btnAdd = findViewById(R.id.btnAdd);

        adapter = new NoteAdapter(this, notesList);
        listView.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
                startActivity(intent);
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note selectedNote = notesList.get(position);
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);
                intent.putExtra("nom", selectedNote.getNom());
                intent.putExtra("description", selectedNote.getDescription());
                intent.putExtra("date", selectedNote.getDate());
                intent.putExtra("priorite", selectedNote.getPriorite());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }

    public static void addNote(Note note) {
        notesList.add(note);
    }
}