package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
/**
 * Esta clase representa la actividad de ajustes en la aplicación. Permite al usuario realizar acciones como
 * borrar la base de datos, acceder a la gestión de usuarios, entre otras opciones.
 * Extiende AppCompatActivity y proporciona una interfaz de usuario para interactuar con los ajustes de la aplicación.
 */
public class Ajustes extends AppCompatActivity {

    TextView nombredb;
    TextView nombredbRepuesta;
    TextView nombredbRepuesta2;
    TextView nPokemon;
    TextView nPokemon151;
    TextView nPokemonRepuesta;
    TextView nObjetos;
    TextView nObjetos10;
    TextView nObjetosRepuesta;

    Button dropDB;
    Button usuarios;
    Database db = new Database(this);
    SharedPreferences sh;
    SharedPreferences sh2;
    /**
     * Método llamado al crear la actividad. Configura la interfaz de usuario y define el comportamiento
     * de los elementos de la actividad.
     * @param savedInstanceState El estado previamente guardado de la actividad, si está disponible.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajustes);

        // Inicialización de variables.
        nombredb = findViewById(R.id.textViewDbName);
        nombredbRepuesta = findViewById(R.id.textViewDbName2);
        nombredbRepuesta2 = findViewById(R.id.textViewDbName3);
        nPokemon = findViewById(R.id.textViewDbNPokemons);
        nPokemon151 = findViewById(R.id.textViewNPokemons151);
        nPokemonRepuesta = findViewById(R.id.textViewNPokemonsRepuesta);
        nObjetos = findViewById(R.id.textViewDNObjetos);
        nObjetos10 = findViewById(R.id.textViewNObjetos10);
        nObjetosRepuesta = findViewById(R.id.textViewNObjetosRepuesta);
        dropDB = findViewById(R.id.buttonBorrarDB);
        usuarios = findViewById(R.id.buttonBorrarUsuario);

        //Asignamos los valores nombre y versión de la DB.
        nombredbRepuesta.setText(db.getDbName() + " / ");
        nombredbRepuesta2.setText(db.getDatabaseVersion() + ".0");

        nPokemonRepuesta.setText(String.valueOf(db.getSizeTable("Pokemons")));
        nObjetosRepuesta.setText(String.valueOf((db.getSizeTable("Objetos")) - 1));

        dropDB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getApplicationContext().deleteDatabase(db.getDbName());
                // Limpiamos el sharedPreferences que guarda el inicio de usuario.
                sh2 = getSharedPreferences("checkActivado", MODE_PRIVATE);
                SharedPreferences.Editor editor2 = sh2.edit();
                editor2.clear();
                editor2.apply();
                // Ponemos el valor true para que la próxima vez que la aplicación arranque cargue la DB.
                sh = getSharedPreferences("db_inicializado", MODE_PRIVATE);
                SharedPreferences.Editor editor = sh.edit();
                editor.putBoolean("database_initialized", true);
                editor.apply();

                Toast.makeText(getApplicationContext(), "Base de datos borrada, finalizando aplicación...", Toast.LENGTH_LONG).show();
                finishAffinity();
            }
        });

        usuarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irUsuarios();
            }
        });
    }
    /**
     * Método utilizado para iniciar la actividad de gestión de usuarios.
     * Inicia una nueva actividad de Usuarios.
     */
    void irUsuarios() {
        Intent intent = new Intent(this, Usuarios.class);
        startActivity(intent);
    }
}