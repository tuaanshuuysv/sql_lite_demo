package com.example.storageandsqlite;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class InternalStorageActivity extends AppCompatActivity {

    EditText editName, editPass;
    TextView txtResult;
    Button btnSave, btnLoad;

    final String FILE_NAME = "Code.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internal_storage);

        editName = findViewById(R.id.editName);
        editPass = findViewById(R.id.editPass);
        txtResult = findViewById(R.id.txtResultInternal);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);

        btnSave.setOnClickListener(this::saveMe);
        btnLoad.setOnClickListener(this::loadMe);
    }

    public void saveMe(View view) {
        File file;
        String name = editName.getText().toString();
        String password = editPass.getText().toString();
        FileOutputStream fileOutputStream = null;

        try {
            name = name + " ";
            file = getFilesDir();
            fileOutputStream = openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            fileOutputStream.write(name.getBytes());
            fileOutputStream.write(password.getBytes());
            Toast.makeText(this, "Saved\nPath -- " + file + "/" + FILE_NAME,
                    Toast.LENGTH_SHORT).show();
            editName.setText("");
            editPass.setText("");
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (fileOutputStream != null) fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void loadMe(View view) {
        try {
            FileInputStream fileInputStream = openFileInput(FILE_NAME);
            int read;
            StringBuilder buffer = new StringBuilder();
            while ((read = fileInputStream.read()) != -1) {
                buffer.append((char) read);
            }
            fileInputStream.close();

            Log.d("Code", buffer.toString());
            String name = buffer.substring(0, buffer.indexOf(" "));
            String pass = buffer.substring(buffer.indexOf(" ") + 1);

            txtResult.setText("Name: " + name + "\nPass: " + pass);

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Không đọc được file", Toast.LENGTH_SHORT).show();
        }
    }
}
