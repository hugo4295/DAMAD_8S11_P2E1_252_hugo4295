package DAO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.security.PublicKey;

public class Datoshelper extends SQLiteOpenHelper {
    private static String NOMBREBD="G8S11";
    private static int VERSIONBD=1;

    public static class TABLA{
        public static String NOMBRETABLA ="Datos";
        public static String ID = "Id";
        public static String NOMBRE = "nombre";
        public static String EDAD = "edad";
        public static String CORREO = "correo";
    }

    public static String CONSULTA_CREAR_TABLA="create table " + TABLA.NOMBRETABLA +
            "(" + TABLA.ID + " integer not null primary key autoincrement, " + TABLA.NOMBRE + " varchar, " +
            TABLA.EDAD + " varchar, " + TABLA.CORREO + " varchar)";

    public static String CONSULTA_ELIMINA_TABLA = "drop table if exists " + TABLA.NOMBRETABLA;
    public Datoshelper(Context context) {
        super(context, NOMBREBD, null, VERSIONBD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CONSULTA_CREAR_TABLA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(CONSULTA_ELIMINA_TABLA);
        this.onCreate(db);
    }
}
