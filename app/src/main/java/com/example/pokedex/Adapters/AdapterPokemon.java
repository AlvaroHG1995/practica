package com.example.pokedex.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * Adaptador personalizado para mostrar la lista de Pokemons en la aplicación.
 */
public class AdapterPokemon extends BaseAdapter implements Filterable {
    Context context;
    ArrayList<Pokemon> pkm;
    Filtros filtro;
    ArrayList<Pokemon> filtrado;

    /**
     *
     * @param context El contexto de la aplicación.
     * @param pkm La lista de pokemons a mostrar.
     */
    public AdapterPokemon(Context context, ArrayList<Pokemon> pkm) {
        this.context = context;
        this.pkm = pkm;
        this.filtrado = pkm;
    }

    public int getCount() {
        return pkm.size();
    }


    public Object getItem(int position) {

        return pkm.get(position);
    }

    @Override
    public long getItemId(int i) {
        return pkm.indexOf(getItem(i));
    }

    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.celda_pokemon, null);
        }

        // Asociamos variables
        ImageView imagenes = convertView.findViewById(R.id.imagen);
        TextView titulo = convertView.findViewById(R.id.textViewCell);
        TextView descripcion = convertView.findViewById(R.id.textViewCell2);
        String igpkm = String.valueOf(pkm.get(position).getId());

        // Esto lo hacemos para asociar la foto, obtenemos la id, la foto tiene como nombre "pokemon_id" donde id es el número del pokemon.
        try {
            Class res = R.drawable.class;
            String drawableName = "pokemon_" + igpkm;
            Field field = res.getField(drawableName);
            int drawableId = field.getInt(null);
            imagenes.setImageResource(drawableId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        titulo.setText(pkm.get(position).getNombre());
        descripcion.setText(pkm.get(position).getDescripcion());

        return convertView;
    }

    @Override
    public Filter getFilter() {
        if (filtro == null) {
            filtro = new Filtros();
        }
        return filtro;
    }
    class Filtros extends Filter {


        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            FilterResults filterResults = new FilterResults();

            if (constraint != null && constraint.length() > 0) {
                constraint = constraint.toString().toUpperCase();

                ArrayList<Pokemon> lista = new ArrayList<Pokemon>();

                // Aqui filtramos por nombre o por ID.
                for (int i = 0; i < filtrado.size(); i++) {
                    if (filtrado.get(i).getNombre().toUpperCase().contains(constraint)|| String.valueOf(filtrado.get(i).getId()).equals(constraint)) {
                        Pokemon p = new Pokemon(filtrado.get(i).getNombre(), filtrado.get(i).getDescripcion(), filtrado.get(i).getId());
                        lista.add(p);
                    }
                }
                filterResults.count = lista.size();
                filterResults.values = lista;
            } else {
                filterResults.count = filtrado.size();
                filterResults.values = filtrado;
            }

            return filterResults;
        }
        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            pkm = (ArrayList<Pokemon>) results.values;
            notifyDataSetChanged();
        }
    }
}


