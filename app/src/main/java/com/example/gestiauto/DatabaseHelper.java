package com.example.gestiauto;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "gestiauto.db";
    private static final int DB_VERSION = 1 ;

    public static final String TABLE_VOITURE = "voiture";
    public static final String COL_ID = "idvoit";
    public static final String COL_NOM = "nom";
    public static final String COL_DATENAIS = "datenais";
    public static final String COL_PHOTO = "photo";

    public DatabaseHelper (Context context){
        super(context, DB_NAME, null, DB_VERSION);
    }
@Override
    public void onCreate(SQLiteDatabase db){
        String sql = "CREATE TABLE " + TABLE_VOITURE + "("+
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOM + " TEXT NOT NULL, " +
                COL_DATENAIS + " TEXT, " +
                COL_PHOTO + " TEXT)";
        db.execSQL(sql);
}
@Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VOITURE);
        onCreate(db);
}

//CREATE
    public long ajouterVoiture (Voiture v){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOM, v.getNom());
        values.put(COL_DATENAIS, v.getDatenais());
        values.put(COL_PHOTO, v.getPhoto());
        long id = db.insert(TABLE_VOITURE, null, values);
        db.close();
        return id;
    }
//READ TOUT
    public List<Voiture> getToutesLesVoitures(){
        List<Voiture> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_VOITURE, null, null, null, null, null, COL_NOM + " ASC");
        if (c.moveToFirst()) {
            do {
                Voiture v = new Voiture();
                v.setIdvoit(c.getInt(c.getColumnIndexOrThrow(COL_ID)));
                v.setNom(c.getString(c.getColumnIndexOrThrow(COL_NOM)));
                v.setDatenais(c.getString(c.getColumnIndexOrThrow(COL_DATENAIS)));
                v.setPhoto(c.getString(c.getColumnIndexOrThrow(COL_PHOTO)));
                liste.add(v);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return liste;
    }
//UPDATE
    public int modifierVoiture(Voiture v){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOM, v.getNom());
        values.put(COL_DATENAIS, v.getDatenais());
        values.put(COL_PHOTO, v.getPhoto());
        int lignes = db.update(TABLE_VOITURE, values, COL_ID + "=?", new String[]{String.valueOf(v.getIdvoit())});

        db.close();
        return lignes;
    }
//DELETE
    public int supprimerVoiture(Voiture v){
        SQLiteDatabase db = this.getWritableDatabase();
        int lignes = db.delete(TABLE_VOITURE, COL_ID + "=?", new String[]{String.valueOf(v.getIdvoit())});
        db.close();
        return lignes;

    }
    public Voiture getVoitureParId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_VOITURE, null, COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        Voiture v = null;
        if (c.moveToFirst()) {
            v = new Voiture();
            v.setIdvoit(c.getInt(c.getColumnIndexOrThrow(COL_ID)));
            v.setNom(c.getString(c.getColumnIndexOrThrow(COL_NOM)));
            v.setDatenais(c.getString(c.getColumnIndexOrThrow(COL_DATENAIS)));
            v.setPhoto(c.getString(c.getColumnIndexOrThrow(COL_PHOTO)));
        }
        c.close();
        db.close();
        return v;
    }
    public List<Voiture> rechercherParNom(String motCle) {
        List<Voiture> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_VOITURE, null, COL_NOM + " LIKE ?",
                new String[]{"%" + motCle + "%"}, null, null, COL_NOM + " ASC");

        if (c.moveToFirst()) {
            do {
                Voiture v = new Voiture();
                v.setIdvoit(c.getInt(c.getColumnIndexOrThrow(COL_ID)));
                v.setNom(c.getString(c.getColumnIndexOrThrow(COL_NOM)));
                v.setDatenais(c.getString(c.getColumnIndexOrThrow(COL_DATENAIS)));
                v.setPhoto(c.getString(c.getColumnIndexOrThrow(COL_PHOTO)));
                liste.add(v);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return liste;
    }
}
