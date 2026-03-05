package com.example.library.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "biblioteca.db";
    private static final int DATABASE_VERSION = 1;

    // Constructor

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {

        // TABLA LIBROS
        String CREATE_LIBROS_TABLE = "CREATE TABLE libros (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titulo TEXT NOT NULL, " +
                "autor TEXT NOT NULL, " +
                "categoria TEXT NOT NULL, " +
                "disponible INTEGER DEFAULT 1)";

        // TABLA ESTUDIANTES
        String CREATE_ESTUDIANTES_TABLE = "CREATE TABLE estudiantes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "grado TEXT NOT NULL)";

        // TABLA PRESTAMOS
        String CREATE_PRESTAMOS_TABLE = "CREATE TABLE prestamos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "libro_id INTEGER, " +
                "estudiante_id INTEGER, " +
                "fecha_prestamo TEXT, " +
                "fecha_devolucion TEXT, " +
                "estado TEXT, " +
                "FOREIGN KEY(libro_id) REFERENCES libros(id), " +
                "FOREIGN KEY(estudiante_id) REFERENCES estudiantes(id))";

        db.execSQL(CREATE_LIBROS_TABLE);
        db.execSQL(CREATE_ESTUDIANTES_TABLE);
        db.execSQL(CREATE_PRESTAMOS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS prestamos");
        db.execSQL("DROP TABLE IF EXISTS libros");
        db.execSQL("DROP TABLE IF EXISTS estudiantes");

        onCreate(db);
    }
}
