package com.example.pokedex.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pokedex.ClasesDB.Usuario;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;

import java.util.ArrayList;

/**
 * Adaptador personalizado para mostrar la lista de usuarios en la aplicación.
 */
public class AdapterUsuarios extends BaseAdapter implements Filterable {
    Context context;
    ArrayList<Usuario> usuarios;
    AdapterUsuarios.Filtros filtro;
    ArrayList<Usuario> filtrado;
    Database db;

    /**
     *
     * @param context El contexto de la aplicación.
     * @param usuarios La lista de usuarios a mostrar.
     */
    public AdapterUsuarios(Context context, ArrayList<Usuario> usuarios) {
        this.context = context;
        this.usuarios = usuarios;
        this.filtrado = usuarios;
    }

    public int getCount() {
        return usuarios.size();
    }


    public Object getItem(int position) {

        return usuarios.get(position);
    }

    @Override
    public long getItemId(int i) {
        return usuarios.indexOf(getItem(i));
    }


    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        db = new Database(context);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.celda_usuario, null);
        }
        TextView idUsuario = convertView.findViewById(R.id.textViewIdUser);
        TextView nombreUsuario = convertView.findViewById(R.id.textViewCell);
        TextView nombreEquipo = convertView.findViewById(R.id.textViewCell2);

        idUsuario.setText("ID:\n" + usuarios.get(position).getIdUsuario());
        nombreUsuario.setText(usuarios.get(position).getNombre());
        nombreEquipo.setText(db.getNombreEquipoFromId(usuarios.get(position).getIdEquipo()));

        return convertView;
    }
    @Override
    public Filter getFilter() {
        if (filtro == null) {
            filtro = new AdapterUsuarios.Filtros();
        }
        return filtro;
    }
    class Filtros extends Filter {


        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            FilterResults filterResults = new FilterResults();

            if (constraint != null && constraint.length() > 0) {
                constraint = constraint.toString().toUpperCase();

                ArrayList<Usuario> lista = new ArrayList<Usuario>();

                for (int i = 0; i < filtrado.size(); i++) {
                    if (filtrado.get(i).getNombre().toUpperCase().contains(constraint)) {
                        Usuario p = new Usuario(filtrado.get(i).getIdUsuario(), filtrado.get(i).getNombre(), filtrado.get(i).getIdEquipo());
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

            usuarios = (ArrayList<Usuario>) results.values;
            notifyDataSetChanged();
        }
    }

}
