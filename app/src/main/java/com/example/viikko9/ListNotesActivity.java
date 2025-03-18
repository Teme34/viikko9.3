package com.example.viikko9;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ListNotesActivity extends AppCompatActivity {

    private NoteStorage storage;
    private RecyclerView recyclerView;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_notes);

        storage = NoteStorage.getInstance();
        recyclerView = findViewById(R.id.ListNotesRV);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new NoteAdapter(this, storage.getNotes());
        recyclerView.setAdapter(adapter);

    }

}