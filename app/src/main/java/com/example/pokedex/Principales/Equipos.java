package com.example.pokedex.Principales;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pokedex.Adapters.AdapterEquipos;
import com.example.pokedex.ClasesDB.Equipo;
import com.example.pokedex.ClasesDB.Objeto;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.Tabs.equipoTab;
import com.example.pokedex.Tabs.pokemonTab;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

import java.util.ArrayList;

/**
 * Actividad principal para administrar equipos en la aplicación.
 */
public class Equipos extends AppCompatActivity {

    // Variables de la actividad
    Database db; // Objeto para interactuar con la base de datos
    AdapterEquipos adapterEquipos; // Adaptador para la lista de equipos
    ListView listView; // Vista de lista para mostrar los equipos
    Button buttonObjetos; // Botón para acceder a la gestión de objetos
    Button buttonEliminarHueco; // Botón para eliminar un hueco de equipo
    ArrayList<Pokemon> listaPokemon; // Lista de pokémon asociados al equipo
    ArrayList<Objeto> objetos; // Lista de objetos disponibles
    ArrayList<Equipo> equipos; // Lista de equipos registrados
    TextView textViewNombreEquipo; // TextView para mostrar el nombre del equipo

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Los datos de la instancia guardada, si los hay.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo);
        db = new Database(this);
        // asociamos variables.
        listView = findViewById(R.id.listViewEquipo);
        buttonObjetos = findViewById(R.id.buttonVerObjetos);
        buttonEliminarHueco = findViewById(R.id.buttonVaciarHueco);

        listaPokemon = db.obtenerPokemonsPorEquipo(db.getIdEquipo(Utilidades_Database.getUser()));
        textViewNombreEquipo = findViewById(R.id.textViewNombreEquipo);
        textViewNombreEquipo.setText(db.getNombreEquipo(Utilidades_Database.getUser()));
        objetos = db.obtenerObjetosPorEquipo(db.getIdEquipo(Utilidades_Database.getUser()));
        equipos = new ArrayList<>();

        // Añadimos los pokemons dentro del equipo del usuario.
        for (int x = 0; x < 6; x++) {
            Pokemon temporalPokemon = listaPokemon.get(x);
            Objeto temporalObjeto = objetos.get(x);
            Equipo temporalEquipo = new Equipo(temporalPokemon, temporalObjeto);
            equipos.add(temporalEquipo);
        }

        // Inicializamos el adaptador.
        adapterEquipos = new AdapterEquipos(this, equipos);
        listView.setAdapter(adapterEquipos);

        buttonObjetos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irObjetos();
            }
        });

        buttonEliminarHueco.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(Equipos.this);

                    builder.setTitle("Eliminar Hueco");
                    builder.setMessage("Por favor, ingresa el número del hueco que deseas eliminar (1 al 6)");

                    // Agregar un campo de texto para que el usuario ingrese el número del hueco
                    final EditText input = new EditText(Equipos.this);
                    input.setInputType(InputType.TYPE_CLASS_NUMBER);
                    builder.setView(input);

                    builder.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            String inputValue = input.getText().toString().trim();
                            if (!TextUtils.isEmpty(inputValue)) {
                                int hueco = Integer.parseInt(inputValue);
                                if (hueco >= 1 && hueco <= 6) {
                                    // El número del hueco es válido (entre 1 y 6)
                                    int idEquipo = db.getIdEquipo(Utilidades_Database.getUser());
                                    if (idEquipo != -1) {
                                        String nombrePokemon = adapterEquipos.getNombrePokemon(hueco - 1);
                                        Log.d("nombrePokemon", nombrePokemon);
                                        if(nombrePokemon.equals("VACIO")) {
                                            Toast.makeText(getApplicationContext(), "Este hueco ya está vacío", Toast.LENGTH_SHORT).show();
                                        } else {
                                            // Eliminar el Pokémon y el objeto asociado al hueco seleccionado
                                            db.ingresarPokemonColumna(idEquipo, "Pokemon_" + hueco, "VACIO");
                                            db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_" + hueco, 1);
                                            actualizarAdapter();
                                            Toast.makeText(Equipos.this, "Hueco " + hueco + " eliminado correctamente.", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                } else {
                                    // El número del hueco no está en el rango válido
                                    Toast.makeText(Equipos.this, "Por favor, ingresa un número del 1 al 6.", Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                // No se ingresó ningún valor
                                Toast.makeText(Equipos.this, "Por favor, ingresa un número del 1 al 6.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss(); // Cierra el diálogo sin ejecutar ninguna acción
                    }
                });

                AlertDialog dialog = builder.create(); // Crear el diálogo sin mostrarlo inmediatamente
                dialog.show(); // Mostrar el diálogo después de configurarlo
            }
        });



        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Equipo equipo = (Equipo) parent.getAdapter().getItem(position);

                // Obtener el Pokémon del EquipoItem
                Pokemon pokemon = equipo.getPokemon();
                int idPkm = pokemon.getId();
                if (idPkm != 0) {
                    Intent intent;
                    //intent = new Intent(getApplicationContext(), pokemonTab.class);
                    intent = new Intent(getApplicationContext(), equipoTab.class);
                    intent.putExtra("ID", idPkm);
                    startActivity(intent);
                } else {
                    Toast.makeText(Equipos.this, "Este hueco está vacío.", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }

    void actualizarAdapter() {
        // Actualizar los datos del adaptador cuando la actividad vuelve a estar en primer plano
        listaPokemon = db.obtenerPokemonsPorEquipo(db.getIdEquipo(Utilidades_Database.getUser()));
        objetos = db.obtenerObjetosPorEquipo(db.getIdEquipo(Utilidades_Database.getUser()));
        equipos.clear(); // Limpiar la lista actual de equipos
        for (int x = 0; x < 6; x++) {
            Pokemon temporalPokemon = listaPokemon.get(x);
            Objeto temporalObjeto = objetos.get(x);
            Equipo temporalEquipo = new Equipo(temporalPokemon, temporalObjeto);
            equipos.add(temporalEquipo);
        }
        // Notificar al adaptador que los datos han cambiado
        adapterEquipos.notifyDataSetChanged();
    }
    @Override
    protected void onResume() {
        super.onResume();
        actualizarAdapter();
    }

    void irObjetos() {
        Intent intent = new Intent(this, Objetos.class);
        startActivity(intent);
    }

}