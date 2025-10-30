package mx.edu.tesoem.isc.damad_8s11_p2e1_252_hugo4295;

import android.content.ContentValues;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import Conversiones.Json_Clase;
import DAO.ConexionDAO;
import DTO.DatosDTO;
import kotlin.experimental.ExperimentalObjCName;

public class PrincipalActivity extends AppCompatActivity {

    GridView gvDatos;
    List<String> infoDatos = new ArrayList<>();
    List<String> datosgv = new ArrayList<>();
    ArrayAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        gvDatos = findViewById(R.id.GVDatos);
        //inserta();
        //actualizar();
        //elimina();
        ConexionDAO conexion = new ConexionDAO(this);
        conexion.open();
        DatosDTO datos;
        datosgv.add("Id");
        datosgv.add("Nombre");
        datosgv.add("Edad");
        datosgv.add("Correo");
        Json_Clase conversion = new Json_Clase();
        if (conexion.LeerTodos()){
            infoDatos = conexion.RegresaLista();
            if (infoDatos.size()>0){
                for(String sdatos : infoDatos){
                    datos = new DatosDTO();
                    datos = conversion.toClase(sdatos);
                    datosgv.add(String.valueOf(datos.getId()));
                    datosgv.add(datos.getNombre());
                    datosgv.add(datos.getEdad());
                    datosgv.add(datos.getCorreo());
                }
            }
        }
        conexion.close();
        Log.i("resultado","informacion: "+datosgv);
        adaptador = new ArrayAdapter(this, android.R.layout.simple_list_item_1,datosgv);
        gvDatos.setAdapter(adaptador);
    }

    public void inserta(){
        ContentValues contentValues = new ContentValues();
        contentValues.put("nombre","Ximena Martinez"); //txtnombre.getText().toString();
        contentValues.put("edad","22");
        contentValues.put("correo","xime.mart@tesoem.edu.mx");
        ConexionDAO conexion = new ConexionDAO(this);
        conexion.open();
        if (conexion.Inserta(contentValues)){
            Toast.makeText(this, "se inserto", Toast.LENGTH_LONG).show();
        }
        conexion.close();
    }

    public void actualizar(){
        ContentValues contentValues = new ContentValues();
        contentValues.put("nombre","Jorge Jimenez");
        contentValues.put("edad","30");
        contentValues.put("correo","jorge.jimenez@tesoem.edu.mx");
        String[] condicion = new String[]{"3"};
        ConexionDAO conexionDAO = new ConexionDAO(this);
        conexionDAO.open();
        if (conexionDAO.Actualiza(contentValues,condicion)){
            Toast.makeText(this, "Se actualizaron los datos correctamente", Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this, "No se puede actualizar los datos", Toast.LENGTH_LONG).show();
        }
    }

    public void elimina(){
        ConexionDAO conexionDAO = new ConexionDAO(this);
        conexionDAO.open();
        if (conexionDAO.open().Elimina(new String[]{"5"})){
            Toast.makeText(this, "Se elimino correctamente", Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this, "No se puede realizar la eliminar el registro", Toast.LENGTH_LONG).show();
        }
    }
}