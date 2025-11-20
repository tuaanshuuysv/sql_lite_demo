package com.example.storageandsqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHandler extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "notes.sqlite";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_NOTES = "Notes";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";

    public DatabaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sqlCreate = "CREATE TABLE IF NOT EXISTS " + TABLE_NOTES + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " VARCHAR(200))";
        db.execSQL(sqlCreate);

        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Việc 1')");
        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Việc 2')");
        db.execSQL("INSERT INTO " + TABLE_NOTES + " VALUES(null, 'Việc 3')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);
        onCreate(db);
    }
}
