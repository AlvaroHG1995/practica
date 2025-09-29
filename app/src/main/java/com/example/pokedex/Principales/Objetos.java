package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

import com.example.pokedex.Adapters.AdapterObjetos;
import com.example.pokedex.ClasesDB.Objeto;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;

import java.util.ArrayList;

/**
 * Clase que representa la actividad que muestra una lista de objetos en la aplicación.
 */
public class Objetos extends AppCompatActivity {

    /** Instancia de la base de datos utilizada para obtener los objetos. */
    Database db;

    /** Adaptador para manejar la lista de objetos. */
    AdapterObjetos adapterObjetos;

    /** Vista de lista para mostrar los objetos. */
    ListView listView;

    /** Lista de objetos que se mostrarán en la actividad. */
    ArrayList<Objeto> objetos;

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Instancia previamente guardada del estado de la actividad, si existe.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_objetos);
        db = new Database(this);

        // Asociamos variables.
        listView = findViewById(R.id.listViewObjetos);

        objetos = db.obtenerTodosLosObjetos();

        adapterObjetos = new AdapterObjetos(this, objetos);
        listView.setAdapter(adapterObjetos);
    }
}
