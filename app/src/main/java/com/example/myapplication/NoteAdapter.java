package com.example.myapplication;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private List<Note> notesList;

    public NoteAdapter(Context context, List<Note> notesList) {
        this.context = context;
        this.notesList = notesList;
    }

    @Override
    public int getCount() {
        return notesList.size();
    }

    @Override
    public Object getItem(int position) {
        return notesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_note, parent, false);
        }

        Note note = notesList.get(position);

        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvDate = convertView.findViewById(R.id.tvDate);
        View colorIndicator = convertView.findViewById(R.id.colorIndicator);

        tvNom.setText(note.getNom());
        tvDate.setText(note.getDate());

        int color;
        switch (note.getPriorite()) {
            case "Haute":
                color = Color.RED;
                break;
            case "Moyenne":
                color = Color.rgb(255, 165, 0);
                break;
            case "Basse":
                color = Color.GREEN;
                break;
            default:
                color = Color.GRAY;
                break;
        }
        colorIndicator.setBackgroundColor(color);

        return convertView;
    }
}
