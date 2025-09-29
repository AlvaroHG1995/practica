package com.example.pokedex.Fragmentos;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

// Fragmento que muestra los detalles de un Pokémon
public class Detalles extends Fragment {
    TextView categoriaText;
    TextView sexoText;
    TextView pesoText;
    TextView alturaText;
    TextView habilidadesText;

    Database db;
    Context context;

    // Variable utilizada para almacenar el ID del Pokémon que se está inspeccionando
    int id = Utilidades_Database.getIdPokemon();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflar el diseño del fragmento
        View view = inflater.inflate(R.layout.fragment_detalles, container, false);
        // Obtener el contexto de la actividad
        context = getActivity();
        // Inicializar la base de datos
        db = new Database(context);
        // Obtener el Pokémon de la base de datos utilizando su ID
        Pokemon pokemon = db.obtenerPokemonPorId(id);

        // Asociar las vistas con las variables
        categoriaText = view.findViewById(R.id.categoriaText);
        sexoText = view.findViewById(R.id.sexoText);
        pesoText = view.findViewById(R.id.pesoText);
        alturaText = view.findViewById(R.id.alturaText);
        habilidadesText = view.findViewById(R.id.habilidadesText);

        // Actualizar las vistas con los datos del Pokémon
        categoriaText.setText(pokemon.getCategoria());
        alturaText.setText(String.valueOf(pokemon.getAltura()));
        pesoText.setText(String.valueOf(pokemon.getPeso()));
        sexoText.setText(pokemon.getSexo());
        habilidadesText.setText(pokemon.getHabilidad());

        return view; // Devolver la vista inflada y configurada
    }
}
