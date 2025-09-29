package com.example.pokedex.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.ClasesDB.Equipo;
import com.example.pokedex.ClasesDB.Objeto;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * El adaptador personalizado para mostrar la lista de equipos en la aplicación.
 */
public class AdapterEquipos extends BaseAdapter {
    private final Context context;
    private final ArrayList<Equipo> equipos;
    private final Database db;

    /**
     * Constructor del adaptador de equipos.
     *
     * @param context  El contexto de la aplicación.
     * @param equipos  La lista de equipos a mostrar.
     */
    public AdapterEquipos(Context context, ArrayList<Equipo> equipos) {
        this.context = context;
        this.equipos = equipos;
        db = new Database(context);
    }

    @Override
    public int getCount() {
        return equipos.size();
    }

    @Override
    public Equipo getItem(int position) {
        return equipos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    /**
     * Obtiene el nombre del Pokémon en la posición dada.
     *
     * @param position La posición del Pokémon en la lista.
     * @return El nombre del Pokémon.
     */
    public String getNombrePokemon(int position) {
        Equipo equipo = equipos.get(position);
        return equipo.getNombrePokemon();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(context);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.celda_equipos, parent, false);
        }
        // Asociamos las variables.
        ImageView imagenPokemon = convertView.findViewById(R.id.imageViewPokemon);
        ImageView imagenObjeto = convertView.findViewById(R.id.imageViewObjeto);
        TextView nombrePokemon = convertView.findViewById(R.id.textViewNombrePokemon);

        Equipo equipo = getItem(position);

        // Obtener datos del Pokémon
        Pokemon pokemon = equipo.getPokemon();
        int idPokemon = pokemon.getId();
        String nombre = pokemon.getNombre();

        // Obtener datos del Objeto
        Objeto objeto = equipo.getObjeto();
        int idObjeto = objeto.getID();
        String urlObjeto = db.getImagen(idObjeto).toLowerCase();

        // Establecer datos en las vistas
        try {
            Class<?> res = R.drawable.class;

            String drawableNamePokemon = "pokemon_" + idPokemon;
            Field fieldPokemon = res.getField(drawableNamePokemon);
            int drawableIdPokemon = fieldPokemon.getInt(null);
            imagenPokemon.setImageResource(drawableIdPokemon);

            String drawableNameObjeto = "objeto_" + urlObjeto;
            Field fieldObjeto = res.getField(drawableNameObjeto);
            int drawableIdObjeto = fieldObjeto.getInt(null);
            imagenObjeto.setImageResource(drawableIdObjeto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        nombrePokemon.setText(nombre);

        return convertView;
    }
}
