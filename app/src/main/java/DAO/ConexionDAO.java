package DAO;

import static DAO.Datoshelper.*;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import Conversiones.Json_Clase;
import DTO.DatosDTO;

public class ConexionDAO {
    private SQLiteDatabase sqLiteDatabase;
    private Datoshelper datoshelper;

    private Context ctx;
    List<String> ListaDatos = new ArrayList<>();

    public ConexionDAO(Context ctx){
        this.ctx = ctx;
    }

    public ConexionDAO open(){
        datoshelper = new Datoshelper(ctx);
        sqLiteDatabase = datoshelper.getWritableDatabase();
        return this;
    }

    public void close(){
        datoshelper.close();
    }

    public boolean LeerTodos(){
        boolean estado = true;
        DatosDTO datosDTO;
        Json_Clase conversion = new Json_Clase();
        String[] columnas = new String[]{TABLA.ID, TABLA.NOMBRE, TABLA.EDAD,TABLA.CORREO};
        Cursor cursor = sqLiteDatabase.query(TABLA.NOMBRETABLA,columnas,null,null,null,null,null);
        if (cursor.getColumnCount()>0){
            cursor.moveToFirst();
            while (!cursor.isAfterLast()){
                datosDTO = new DatosDTO();
                datosDTO.setId(cursor.getInt(0));
                datosDTO.setNombre(cursor.getString(1));
                datosDTO.setEdad(cursor.getString(2));
                datosDTO.setCorreo(cursor.getString(3));
                ListaDatos.add(conversion.toJson(datosDTO));
                cursor.moveToNext();
            }
        }
        return estado;
    }

    public boolean Inserta(ContentValues contentValues){
        boolean estado = true;
        int estadoconsulta = (int) sqLiteDatabase.insert(TABLA.NOMBRETABLA,null,contentValues);
        if (!(estadoconsulta > 0)) estado = false;
        return estado;
    }

    public boolean Actualiza(ContentValues contentValues, String[] condiciones){
        boolean estado = true;
        int estadoconsulta = (int) sqLiteDatabase.update(TABLA.NOMBRETABLA,contentValues, TABLA.ID + "=?",condiciones);
        if (!(estadoconsulta == 1)) estado=false;
        return estado;
    }

    public boolean Elimina(String[] condiciones){
        boolean estado = true;
        int estadoconsulta = sqLiteDatabase.delete(TABLA.NOMBRETABLA,TABLA.ID + "=?",condiciones);
        if (!(estadoconsulta == 1)) estado=false;
        return estado;
    }

    public List<String> RegresaLista(){
        return ListaDatos;
    }
}
