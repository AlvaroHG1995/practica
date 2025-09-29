package com.example.pokedex.Fragmentos;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.example.pokedex.Adapters.AdapterMovimientos;
import com.example.pokedex.ClasesDB.Movimiento;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

import java.util.ArrayList;

// Fragmento para mostrar los movimientos de un Pokémon
public class Movimientos extends Fragment {

    // Variables de la clase
    AdapterMovimientos adapter;
    ListView listView;
    ArrayList<Movimiento> listaMovimientosPokemon;
    Database db;
    Context context;
    int id = Utilidades_Database.getIdPokemon();
    Pokemon pokemon;
    String nombrePokemon;

    // Constructor vacío
    public Movimientos() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflar el layout del fragmento
        View view = inflater.inflate(R.layout.fragment_movimientos, container, false);
        context = getActivity();
        db = new Database(context);
        pokemon = db.obtenerPokemonPorId(id);
        nombrePokemon = pokemon.getNombre();

        // Obtener los movimientos del Pokémon y sus niveles asociados
        String[] temporalArray = pokemon.getMovimientos().split(",");
        listaMovimientosPokemon = new ArrayList<>();
        String[] niveles = pokemon.getNiveles().split(",");

        // Obtener los detalles de cada movimiento y agregarlo a la lista de movimientos del Pokémon
        for (String string : temporalArray) {
            Movimiento temporalMovimiento = db.getMovimientoPokemon(string.trim());
            listaMovimientosPokemon.add(temporalMovimiento);
        }

        // Asociar el ListView del layout con la variable listView
        listView = view.findViewById(R.id.listViewMovimientos);

        // Crear y establecer el adaptador para la lista de movimientos
        adapter = new AdapterMovimientos(context, listaMovimientosPokemon, niveles);
        listView.setAdapter(adapter);

        return view;
    }
}
