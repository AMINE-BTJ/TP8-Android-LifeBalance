package com.example.apptp8.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.apptp8.models.Tache;
import java.util.ArrayList;

public class TacheDAO {
    private SQLiteDatabase db;
    private DatabaseHelper helper;

    public TacheDAO(Context context) {
        helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
    }

    // INSERT
    public void insertTache(Tache t) {
        ContentValues values = new ContentValues();
        values.put("titre", t.getTitre());
        values.put("description", t.getDescription());
        values.put("date", t.getDate());
        values.put("statut", t.getStatut());
        db.insert("Tache", null, values);
    }

    // SELECT ALL
    public ArrayList<Tache> getAllTaches() {
        ArrayList<Tache> liste = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM Tache ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Tache t = new Tache(
                        cursor.getString(1), // titre
                        cursor.getString(2), // description
                        cursor.getString(3), // date
                        cursor.getString(4)  // statut
                );
                t.setId(cursor.getInt(0)); // id
                liste.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return liste;
    }

    // UPDATE
    public void updateTache(Tache t) {
        ContentValues values = new ContentValues();
        values.put("titre", t.getTitre());
        values.put("description", t.getDescription());
        values.put("date", t.getDate());
        values.put("statut", t.getStatut());
        db.update("Tache", values, "id = ?", new String[]{String.valueOf(t.getId())});
    }


    public void deleteTache(int id) {
        db.delete("Tache", "id = ?", new String[]{String.valueOf(id)});
    }
}