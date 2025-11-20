package com.example.storageandsqlite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnNotes, btnInternal, btnExternal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnNotes = findViewById(R.id.btnNotes);
        btnInternal = findViewById(R.id.btnInternal);
        btnExternal = findViewById(R.id.btnExternal);

        btnNotes.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, NotesActivity.class)));

        btnInternal.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, InternalStorageActivity.class)));

        btnExternal.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ExternalStorageActivity.class)));
    }
}
