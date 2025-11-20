package com.example.storageandsqlite;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExternalStorageActivity extends AppCompatActivity {

    private static final int STORAGE_PERMISSION_CODE = 123;

    EditText editText;
    TextView txtShow;
    Button btnSavePublic, btnSavePrivate, btnGetPublic, btnGetPrivate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_external_storage);

        editText = findViewById(R.id.editTextExternal);
        txtShow = findViewById(R.id.txtShowExternal);
        btnSavePublic = findViewById(R.id.btnSavePublic);
        btnSavePrivate = findViewById(R.id.btnSavePrivate);
        btnGetPublic = findViewById(R.id.btnGetPublic);
        btnGetPrivate = findViewById(R.id.btnGetPrivate);

        btnSavePublic.setOnClickListener(v -> savePublic());
        btnSavePrivate.setOnClickListener(v -> savePrivate());
        btnGetPublic.setOnClickListener(v -> getPublic());
        btnGetPrivate.setOnClickListener(v -> getPrivate());

        checkPermission();
    }

    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    STORAGE_PERMISSION_CODE);
        }
    }

    private void savePublic() {
        String info = editText.getText().toString();
        File folder = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_ALARMS);
        File myFile = new File(folder, "myData1.txt");
        writeData(myFile, info);
        editText.setText("");
    }

    private void savePrivate() {
        String info = editText.getText().toString();
        File folder = getExternalFilesDir("Demo");
        File myFile = new File(folder, "myData2.txt");
        writeData(myFile, info);
        editText.setText("");
    }

    private void writeData(File myFile, String data) {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(myFile);
            fos.write(data.getBytes());
            Toast.makeText(this, "Done: " + myFile.getAbsolutePath(),
                    Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Lỗi ghi file", Toast.LENGTH_SHORT).show();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private String readData(File myFile) {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(myFile);
            int i;
            StringBuilder buffer = new StringBuilder();
            while ((i = fis.read()) != -1) {
                buffer.append((char) i);
            }
            return buffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    private void getPublic() {
        File folder = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_ALARMS);
        File myFile = new File(folder, "myData1.txt");
        String text = readData(myFile);
        if (text != null) {
            txtShow.setText(text);
        } else {
            txtShow.setText("No Data");
        }
    }

    private void getPrivate() {
        File folder = getExternalFilesDir("Demo");
        File myFile = new File(folder, "myData2.txt");
        String text = readData(myFile);
        if (text != null) {
            txtShow.setText(text);
        } else {
            txtShow.setText("No Data");
        }
    }
}
