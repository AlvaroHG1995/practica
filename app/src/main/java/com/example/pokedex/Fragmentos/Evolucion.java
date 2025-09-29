package com.example.pokedex.Fragmentos;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.Tabs.pokemonTab;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

// Fragmento que muestra la información de la evolución de un Pokémon
public class Evolucion extends Fragment {

    // Variables comunes
    Database db;
    Context context;
    Pokemon pokemon;
    Pokemon pokemonEvolucionado;
    TextView textViewEvolucion;
    ImageButton imageButtonEvolucion;
    TextView textViewNivelEvolucion;

    // Variables específicas para Eevee
    ImageButton imageButtonEvolucion2;
    ImageButton imageButtonEvolucion3;
    TextView textViewEvolucion2;
    TextView textViewEvolucion3;
    TextView textViewNivelEvolucion2;
    TextView textViewNivelEvolucion3;

    // Variable para almacenar el ID del Pokémon inspeccionado
    int id = Utilidades_Database.getIdPokemon();
    View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        context = getActivity();
        db = new Database(context);
        pokemon = db.obtenerPokemonPorId(id);
        String resourceName = "pokemon_";

        // Vista para Pokémon que no son Eevee
        if (pokemon.getId() != 133) {
            view = inflater.inflate(R.layout.fragment_evolucion, container, false);

            imageButtonEvolucion = view.findViewById(R.id.imageButtonEvolucion);
            textViewEvolucion = view.findViewById(R.id.textViewEvolucion);
            textViewNivelEvolucion = view.findViewById(R.id.textViewNivelEvolucion);

            int evolucion = pokemon.getEvolucion();
            resourceName += evolucion;

            // Asignar imagen de la evolución
            int resourceId = getResources().getIdentifier(resourceName, "drawable", getContext().getPackageName());
            imageButtonEvolucion.setImageResource(resourceId);

            // Método onClick para ir al Pokémon evolucionado
            imageButtonEvolucion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (evolucion != 0) {
                        irPokemon(pokemonEvolucionado.getId());
                    } else {
                        Toast.makeText(getContext(), "Este pokemon no evoluciona", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            if (evolucion != 0) {
                // Obtener información del Pokémon evolucionado
                pokemonEvolucionado = db.obtenerPokemonPorId(evolucion);
                textViewEvolucion.setText(pokemonEvolucionado.getNombre());
                textViewNivelEvolucion.setText(pokemon.getNivel_evolucion());
            } else {
                textViewEvolucion.setText(R.string.no_tiene_evolucion);
            }
            return view;

            // Vista específica para Eevee
        } else {
            view = inflater.inflate(R.layout.fragment_evolucion_eevee, container, false);

            // Asociar variables
            imageButtonEvolucion = view.findViewById(R.id.imageButtonEvolucion);
            textViewEvolucion = view.findViewById(R.id.textViewEvolucion);
            textViewNivelEvolucion = view.findViewById(R.id.textViewNivelEvolucion);
            imageButtonEvolucion2 = view.findViewById(R.id.imageButtonEvolucion2);
            textViewEvolucion2 = view.findViewById(R.id.textViewEvolucion2);
            imageButtonEvolucion3 = view.findViewById(R.id.imageButtonEvolucion3);
            textViewEvolucion3 = view.findViewById(R.id.textViewEvolucion3);

            // Asignar imágenes de las evoluciones de Eevee
            imageButtonEvolucion.setImageResource(getResources().getIdentifier(resourceName + 134, "drawable", getContext().getPackageName()));
            imageButtonEvolucion2.setImageResource(getResources().getIdentifier(resourceName + 135, "drawable", getContext().getPackageName()));
            imageButtonEvolucion3.setImageResource(getResources().getIdentifier(resourceName + 136, "drawable", getContext().getPackageName()));

            textViewNivelEvolucion2 = view.findViewById(R.id.textViewNivelEvolucion2);
            textViewNivelEvolucion3 = view.findViewById(R.id.textViewNivelEvolucion3);

            int evolucion = 1;

            // Métodos onClick para las imágenes de las evoluciones de Eevee
            imageButtonEvolucion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (evolucion != 0) {
                        irPokemon(134);
                    } else {
                        Toast.makeText(getContext(), "Este pokemon no evoluciona", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            imageButtonEvolucion2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (evolucion != 0) {
                        irPokemon(135);
                    } else {
                        Toast.makeText(getContext(), "Este pokemon no evoluciona", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            imageButtonEvolucion3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (evolucion != 0) {
                        irPokemon(136);
                    } else {
                        Toast.makeText(getContext(), "Este pokemon no evoluciona", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            return view;
        }
    }

    // Método para abrir el tab del Pokémon a evolucionar
    void irPokemon(int id) {
        Pokemon pokemon = db.obtenerPokemonPorId(id);
        Intent intent = new Intent(getContext(), pokemonTab.class);
        intent.putExtra("ID", pokemon.getId());
        startActivity(intent);
    }
}
