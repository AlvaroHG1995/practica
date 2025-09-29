package com.example.pokedex.Principales;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.example.pokedex.Adapters.AdapterUsuarios;
import com.example.pokedex.ClasesDB.Usuario;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;

import java.util.ArrayList;

/**
 * Clase que representa la actividad que muestra una lista de usuarios y permite eliminar usuarios.
 */
public class Usuarios extends AppCompatActivity {

    /** Adaptador para manejar la lista de usuarios. */
    AdapterUsuarios adapter;

    /** Vista de lista para mostrar los usuarios. */
    ListView listView;

    /** Barra de búsqueda para filtrar usuarios. */
    SearchView searchView;

    /** Instancia de la base de datos utilizada para obtener y eliminar usuarios. */
    Database db = new Database(this);

    /** Lista de usuarios que se mostrarán en la actividad. */
    ArrayList<Usuario> listaUsuarios;

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Instancia previamente guardada del estado de la actividad, si existe.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuarios);

        // Asociamos variables.
        listView = findViewById(R.id.listViewUsuarios);
        listaUsuarios = db.obtenerTodosLosUsuarios();
        adapter = new AdapterUsuarios(this, listaUsuarios);
        searchView = findViewById(R.id.search);
        listView.setAdapter(adapter);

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

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                confirmarEliminacionUsuario(listaUsuarios.get(position));
            }
        });
    }

    /**
     * Método para mostrar un diálogo de confirmación antes de eliminar un usuario.
     * @param usuario El usuario que se va a eliminar.
     */
    private void confirmarEliminacionUsuario(final Usuario usuario) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Eliminar usuario");
        builder.setMessage("¿Seguro que desea eliminar el usuario con el ID: " + usuario.getIdUsuario() + "?");
        builder.setPositiveButton("Confirmar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Eliminar el usuario
                db.eliminarUsuario(usuario.getIdUsuario());
                // Actualizar la lista de usuarios
                listaUsuarios.remove(usuario);
                adapter.notifyDataSetChanged();
                Toast.makeText(Usuarios.this, "Usuario eliminado correctamente", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss(); // Cierra el diálogo
            }
        });
        builder.show();
    }
}
