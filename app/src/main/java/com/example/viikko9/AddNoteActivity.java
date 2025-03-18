package com.example.viikko9;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    private EditText titleEdit;
    private EditText contentEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        titleEdit = findViewById(R.id.TitleEdit);
        contentEdit = findViewById(R.id.ContentEdit);
    }

    public void addNote(View view) {
        String title = titleEdit.getText().toString();
        String content = contentEdit.getText().toString();

        // source: stackoverflow.com
        if (title.isEmpty()) {
            finish();
            return;
        }

        Note newNote = new Note(title, content);
        NoteStorage.getInstance().addNote(newNote);

        finish();
    }
}