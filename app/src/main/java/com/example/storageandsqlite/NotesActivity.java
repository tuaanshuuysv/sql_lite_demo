package com.example.storageandsqlite;

import android.app.Dialog;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class NotesActivity extends AppCompatActivity {

    DatabaseHandler databaseHandler;
    ListView listView;
    ArrayList<NotesModel> arrayList;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        databaseHandler = new DatabaseHandler(this);
        listView = findViewById(R.id.listViewNotes);

        arrayList = new ArrayList<>();
        adapter = new NotesAdapter(this, R.layout.item_note, arrayList);
        listView.setAdapter(adapter);

        loadDataFromDatabase();
    }

    private void loadDataFromDatabase() {
        arrayList.clear();
        SQLiteDatabase db = databaseHandler.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHandler.TABLE_NOTES, null);
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHandler.COL_ID));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHandler.COL_NAME));
            arrayList.add(new NotesModel(id, name));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_notes, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuAddNotes) {
            showAddDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showAddDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_note);

        EditText edtName = dialog.findViewById(R.id.edtNoteName);
        Button btnAdd = dialog.findViewById(R.id.btnAdd);
        Button btnCancel = dialog.findViewById(R.id.btnCancel);

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập nội dung", Toast.LENGTH_SHORT).show();
                return;
            }
            SQLiteDatabase db = databaseHandler.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHandler.COL_NAME, name);
            db.insert(DatabaseHandler.TABLE_NOTES, null, values);
            db.close();
            Toast.makeText(this, "Đã thêm", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
            loadDataFromDatabase();
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    public void showUpdateDialog(int idNote, String oldName) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_note);

        EditText edtName = dialog.findViewById(R.id.edtNoteName);
        Button btnAdd = dialog.findViewById(R.id.btnAdd);
        Button btnCancel = dialog.findViewById(R.id.btnCancel);

        edtName.setText(oldName);
        btnAdd.setText("Cập nhật");

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập nội dung", Toast.LENGTH_SHORT).show();
                return;
            }
            SQLiteDatabase db = databaseHandler.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put(DatabaseHandler.COL_NAME, name);
            db.update(DatabaseHandler.TABLE_NOTES, values,
                    DatabaseHandler.COL_ID + " = ?",
                    new String[]{String.valueOf(idNote)});
            db.close();
            Toast.makeText(this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
            loadDataFromDatabase();
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    public void showDeleteDialog(int idNote, String name) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Xóa note");
        builder.setMessage("Bạn có chắc muốn xóa \"" + name + "\" ?");
        builder.setPositiveButton("Có", (dialog, which) -> {
            SQLiteDatabase db = databaseHandler.getWritableDatabase();
            db.delete(DatabaseHandler.TABLE_NOTES,
                    DatabaseHandler.COL_ID + " = ?",
                    new String[]{String.valueOf(idNote)});
            db.close();
            Toast.makeText(this, "Đã xóa", Toast.LENGTH_SHORT).show();
            loadDataFromDatabase();
        });
        builder.setNegativeButton("Không", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
