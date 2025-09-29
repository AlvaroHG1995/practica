package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.appcompat.widget.SearchView;

import com.example.pokedex.Adapters.AdapterPokemon;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.Tabs.pokemonTab;
import com.example.pokedex.database.Utilidades.Database;

import java.util.ArrayList;

/**
 * Clase que representa la actividad principal de la Pokédex en la aplicación.
 */
public class Pokedex extends AppCompatActivity {

    /** Adaptador para manejar la lista de Pokémon. */
    AdapterPokemon adapter;

    /** Vista de lista para mostrar la lista de Pokémon. */
    ListView listView;

    /** Barra de búsqueda para filtrar la lista de Pokémon. */
    SearchView searchView;

    /** Instancia de la base de datos utilizada para obtener la lista de Pokémon. */
    Database db = new Database(this);

    /** Lista de Pokémon que se mostrarán en la Pokédex. */
    ArrayList<Pokemon> listaPokemon;

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Instancia previamente guardada del estado de la actividad, si existe.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokedex);

        // Asociamos variables.
        listView = findViewById(R.id.listViewEquipo);
        listaPokemon = db.obtenerTodosLosPokemonsSimple();
        adapter = new AdapterPokemon(this, listaPokemon);
        searchView = findViewById(R.id.search);
        listView.setAdapter(adapter);

        // Configuramos la barra de búsqueda.
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String s) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String s) {
                adapter.getFilter().filter(s);
                return false;
            }
        });

        // Configuramos el listener para los clics en los elementos de la lista.
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Pokemon pokemon = (Pokemon) parent.getAdapter().getItem(position);
                Intent intent = new Intent(getApplicationContext(), pokemonTab.class);
                intent.putExtra("ID", pokemon.getId());
                startActivity(intent);
            }
        });
    }
}
