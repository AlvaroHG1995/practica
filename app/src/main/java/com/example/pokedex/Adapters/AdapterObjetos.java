package com.example.pokedex.Adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.ClasesDB.Objeto;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * Adaptador personalizado para mostrar la lista de objetos.
 */
public class AdapterObjetos extends BaseAdapter {
    Database db;
    Context context;
    ArrayList<Objeto> objetos;

    /**
     *
     * @param context El contexto de la aplicación.
     * @param objetos La lista de objetos a mostrar.
     */
    public AdapterObjetos(Context context, ArrayList<Objeto> objetos) {
        this.context = context;
        this.objetos = objetos;
    }

    public int getCount() {
        return objetos.size();
    }


    public Object getItem(int position) {
        return objetos.get(position);
    }

    @Override
    public long getItemId(int i) {
        return objetos.indexOf(getItem(i));
    }


    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        Objeto objeto = objetos.get(position);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.celda_objetos, null);
        }

        // Asociamos variables.
        ImageView imagenObjeto = convertView.findViewById(R.id.imageViewObjetoCelda);
        TextView nombreObjeto = convertView.findViewById(R.id.textViewNombreObjeto);
        TextView descripcionObjeto = convertView.findViewById(R.id.textViewDescripcionObjeto);
        Button buttonAddObjeto = convertView.findViewById(R.id.buttonAddObjeto);
        String urlObjeto = objetos.get(position).getUrlImagen().toLowerCase();
        try {
            Class<R.drawable> res = R.drawable.class;
            String drawableNameObjeto = "objeto_" + urlObjeto;
            Field fieldObjeto = res.getField(drawableNameObjeto);
            int drawableIdObjeto = fieldObjeto.getInt(null);
            imagenObjeto.setImageResource(drawableIdObjeto);


        } catch (Exception e) {
            e.printStackTrace();
        }
        nombreObjeto.setText(objeto.getNombre());
        descripcionObjeto.setText(objeto.getDescripcion());
        buttonAddObjeto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addObjeto(v, objeto);
            }
        });
        return convertView;
    }

    // Método para añadir objetos a las columnas si existe un pokemon añadido.
    public void addObjeto(View v, Objeto objeto) {
        db = new Database(context);
        PopupMenu popupMenu = new PopupMenu(context, v);
        popupMenu.getMenuInflater().inflate(R.menu.menu_equipo, popupMenu.getMenu());
        int idEquipo = db.getIdEquipo(Utilidades_Database.getUser());

        // Manejar clics en las opciones del menú
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.action_pokemon1) {
                    if (!comprobarPKM(idEquipo, "Pokemon_1")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_1", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.action_pokemon2) {
                    if (!comprobarPKM(idEquipo, "Pokemon_2")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_2", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.action_pokemon3) {
                    if (!comprobarPKM(idEquipo, "Pokemon_3")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_3", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.action_pokemon4) {
                    if (!comprobarPKM(idEquipo, "Pokemon_4")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_4", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.action_pokemon5) {
                    if (!comprobarPKM(idEquipo, "Pokemon_5")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_5", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.action_pokemon6) {
                    if (!comprobarPKM(idEquipo, "Pokemon_6")) {
                        Toast.makeText(context, "No existe pokemon en este slot.", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                    db.ingresarObjetoColumna(idEquipo, "Objeto_Pokemon_6", objeto.getID());
                    Toast.makeText(context, "Objeto añadido correctamente.", Toast.LENGTH_SHORT).show();
                    return true;
                }

                Toast.makeText(context, "Ha ocurrido un error añadiendo el objeto.", Toast.LENGTH_SHORT).show();
                return false;
            }
        });
        // Mostrar el PopupMenu
        popupMenu.show();
    }
    boolean comprobarPKM(int idEquipo, String columna) {
        String vacio = "VACIO";
        return !vacio.equals(db.getNombrePkmFromColumna(idEquipo, columna));
    }


}


