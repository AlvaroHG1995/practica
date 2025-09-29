package com.example.pokedex.Adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pokedex.ClasesDB.Movimiento;
import com.example.pokedex.R;

import java.util.ArrayList;

/**
 * Adaptador personalizado para mostrar la lista de movimientos en la aplicación.
 */
public class AdapterMovimientos extends BaseAdapter {

    private Context context;
    private ArrayList<Movimiento> listaMovimientos;
    private String[] niveles;

    /**
     * Constructor del adaptador de movimientos.
     *
     * @param context          El contexto de la aplicación.
     * @param listaMovimientos La lista de movimientos a mostrar.
     * @param niveles          Los niveles de los movimientos.
     */
    public AdapterMovimientos(Context context, ArrayList<Movimiento> listaMovimientos, String[] niveles) {
        this.context = context;
        this.listaMovimientos = listaMovimientos;
        this.niveles = niveles;
    }

    @Override
    public int getCount() {
        return listaMovimientos.size();
    }

    @Override
    public Object getItem(int position) {
        return listaMovimientos.get(position);
    }

    @Override
    public long getItemId(int i) {
        return listaMovimientos.indexOf(getItem(i));
    }

    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.celda_movimiento, null);
        }

        // Asociamos las variables.
        TextView nombre = convertView.findViewById(R.id.textViewCell);
        TextView descripcion = convertView.findViewById(R.id.textViewCell2);
        TextView potencia = convertView.findViewById(R.id.textViewCellPotencia);
        TextView precision = convertView.findViewById(R.id.textViewCellPrecision);
        TextView potenciaNumero = convertView.findViewById(R.id.textViewCellPotenciaNumero);
        TextView precisionNumero = convertView.findViewById(R.id.textViewCellPrecisionNumero);
        TextView nivelText = convertView.findViewById(R.id.textViewCellNivel);
        TextView nivel = convertView.findViewById(R.id.textViewCellNivelNumero);

        ImageView tipo = convertView.findViewById(R.id.imagenTipo);

        // Establecemos los datos en las vistas.
        try {
            // Obtener el identificador del recurso de la imagen del tipo.
            String nombreImagen = "pokemon_";
            String tipoName = listaMovimientos.get(position).getTipo().toLowerCase().trim();
            int id = context.getResources().getIdentifier(nombreImagen + tipoName, "drawable", context.getPackageName());
            tipo.setImageResource(id);
        } catch (Exception e) {
            Log.e("MyTag", "Error al obtener el identificador del recurso drawable.", e);
        }
        // Establecer los datos de los movimientos en las vistas.
        nombre.setText(listaMovimientos.get(position).getNombre());
        descripcion.setText(listaMovimientos.get(position).getDescripcion());
        potencia.setText(R.string.potencia);
        precision.setText(R.string.precision);
        potenciaNumero.setText(listaMovimientos.get(position).getPotencia());
        precisionNumero.setText(listaMovimientos.get(position).getPrecision());
        nivelText.setText(R.string.nivel);
        nivel.setText(niveles[position]);

        return convertView;
    }
}
