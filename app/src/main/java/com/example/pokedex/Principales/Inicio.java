package com.example.pokedex.Principales;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

/**
 * Actividad principal de la aplicación, que muestra la pantalla de inicio con la imagen de una pokeball, opciones de ajustes y otros elementos visuales.
 */
public class Inicio extends AppCompatActivity {

    // VARIABLES //

    /** Botón que representa una pokeball. */
    ImageButton pokeball;

    /** Imagen de la barra de navegación. */
    ImageView imagenNavigationBar;

    /** TextView para mostrar un encabezado. */
    TextView textViewHeader;

    /** Lista de nombres de pokemons obtenidos de la base de datos. */
    ArrayList<String> pokemons = Utilidades_Database.devolverPokemons();

    /** Lista de datos de pokemons obtenidos de la base de datos. */
    ArrayList<ArrayList<String>> datos = Utilidades_Database.getPokemon_datos();

    /** Cadena de texto que representa los movimientos de los pokemons obtenidos de la base de datos. */
    String movimientos_pokemon = Utilidades_Database.getMovimientos_pokemon();

    /** Cadena de texto que representa los niveles de los pokemons obtenidos de la base de datos. */
    String niveles_pokemon = Utilidades_Database.getNiveles_pokemon();

    /** Botón para acceder a la pantalla de ajustes. */
    Button ajustes;

    /** Instancia de la base de datos. */
    Database db = new Database(this);

    /** Objeto para acceder a las preferencias compartidas de la aplicación. */
    SharedPreferences sharedPreferences;

    /** Objeto para acceder a las preferencias compartidas de la base de datos. */
    SharedPreferences sharedPreferencesdb;

    /** Booleano que indica si la base de datos ha sido inicializada. */
    boolean dbInicializada;

    /** Nombre de usuario en sesión. */
    String usuarioSesion;

    // DATOS PARA INSERTAR LOS MOVIMIENTOS EN LA TABLA MOVIMIENTOS //

    /** Lista de movimientos obtenidos de la base de datos. */
    ArrayList<ArrayList<String>> movimientos = Utilidades_Database.getMovimientos();

    /** Lista de objetos obtenidos de la base de datos. */
    ArrayList<ArrayList<String>> objetos = Utilidades_Database.getObjetos();

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Los datos de la instancia guardada, si los hay.
     */
    @Override
    public void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        // -------------- INICIALIZACIÓN DE LA BASE DE DATOS -------------- //


        // Obtenemos el valor por el cual nos dice si la variable ha sido inicializada.
        sharedPreferencesdb = getSharedPreferences("db_inicializado", MODE_PRIVATE);
        dbInicializada = sharedPreferencesdb.getBoolean("db_inicializado", false);

        // Si no ha sido inicializada (devuelve false), se inserta los datos.
        if (!dbInicializada) {
            db.getWritableDatabase();
            db.insertarPokemon(pokemons, datos, movimientos_pokemon, niveles_pokemon);
            db.insertarMovimientos(movimientos);
            db.insertarObjetos(objetos);
            // Marcar la base de datos como inicializada en SharedPreferences
            SharedPreferences.Editor editor = sharedPreferencesdb.edit();
            editor.putBoolean("database_initialized", true);
            editor.apply();
        }


        // Recuperamos el valor de mantener sesión iniciada
        sharedPreferences = getSharedPreferences("checkActivado", MODE_PRIVATE);


        // Barra de acción
        Toolbar toolbar = findViewById(R.id.toolbarInicio);
        setSupportActionBar(toolbar);

        // Menú deslizante
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0); // Obtener la vista del encabezado

        // -------------- INICIALIZACIÓN DE VARAIBLES -------------- //
        imagenNavigationBar = headerView.findViewById(R.id.imageViewNavigationBar);
        textViewHeader = headerView.findViewById(R.id.textViewHeader);
        ajustes = findViewById(R.id.buttonAjustes);
        pokeball = findViewById(R.id.pokeball);

        actualizarIconoNavigation();

        // Seleccionador de menuItem en el navegador
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Log.d("user", Utilidades_Database.getUser());
                int id = item.getItemId();
                if (id == R.id.menuItemLogin) {
                    if (Utilidades_Database.isLogin()) {
                        Toast.makeText(Inicio.this, "Hay una sesión iniciada.", Toast.LENGTH_SHORT).show();
                    } else {
                        irLogin();
                    }
                } else if (id == R.id.menuItemLogout) {
                    if (!Utilidades_Database.isLogin()) {
                        Toast.makeText(Inicio.this, "Actualmente no hay una sesión activa.", Toast.LENGTH_SHORT).show();
                    } else {
                        logout();
                        Toast.makeText(Inicio.this, "Sesión cerrada con éxito.", Toast.LENGTH_SHORT).show();
                    }
                } else if (id == R.id.menuItemEquipo) {
                    if (!Utilidades_Database.isLogin()) {
                        Toast.makeText(Inicio.this, "Actualmente no hay una sesión activa.", Toast.LENGTH_SHORT).show();
                    } else {
                        irEquipos();
                    }
                } else if (id == R.id.menuItemFaq) {
                    irFaq();

                } else if (id == R.id.menuItemCredenciales) {
                    if (!Utilidades_Database.isLogin()) {
                        Toast.makeText(Inicio.this, "Actualmente no hay una sesión activa.", Toast.LENGTH_SHORT).show();
                    } else {
                        irCredenciales();
                    }
                }
                drawer.closeDrawer(GravityCompat.START);
                return true;
            }
        });

        // Método onClick del botón ajustes
        ajustes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                irAjustes();
            }
        });


        // Crear la animación de rotación continua
        ObjectAnimator rotationAnimator = ObjectAnimator.ofFloat(pokeball, "rotation", 0f, 360f);
        rotationAnimator.setDuration(11000); // Duración de la animación en milisegundos
        rotationAnimator.setRepeatCount(ObjectAnimator.INFINITE); // Repetir la animación infinitamente
        rotationAnimator.setInterpolator(null); // Interpolador para la animación (null para interpolación lineal)

        // Iniciar la animación
        rotationAnimator.start();

        // Método onClick del botónImagen pokeball
        pokeball.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                irAPokedex();
            }
        });
    }

    // -------------- MÉTODOS PARA MOVERSE A OTRAS ACTIVIDADES -------------- //
    public void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        Utilidades_Database.setUser("");
        actualizarIconoNavigation();
    }

    void irAjustes() {
        Intent intent = new Intent(this, Ajustes.class);
        startActivity(intent);
    }

    public void irCredenciales() {
        Intent intent = new Intent(this, Credenciales.class);
        credencialesLauncher.launch(intent);
    }

    public void irLogin() {
        Intent intent = new Intent(this, Login.class);
        loginLauncher.launch(intent);
    }

    public void irEquipos() {
        Intent intent = new Intent(this, Equipos.class);
        startActivity(intent);
    }

    public void irFaq() {
        Intent intent = new Intent(this, Faq.class);
        startActivity(intent);
    }

    public void irAPokedex() {
        Intent intent = new Intent(this, Pokedex.class);
        startActivity(intent);
    }

    // -------- AcitivityResults para Login y Credenciales. --------- //
    ActivityResultLauncher<Intent> credencialesLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();
                    String nuevoNombreUsuario = data.getStringExtra("nuevoNombreUsuario");
                    textViewHeader.setText(nuevoNombreUsuario);
                    Utilidades_Database.setUser(nuevoNombreUsuario);
                }
            }
    );

    ActivityResultLauncher<Intent> loginLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    actualizarIconoNavigation();
                }
            }
    );


    // Método para actualizar el Header del navegador de la barra deslizante.
    private void actualizarIconoNavigation() {


        // Verificar si hay un usuario con la sesión mantenida tras cerrar la aplicación.
        usuarioSesion = sharedPreferences.getString("usuarioLogin", "");
        // Botón solo visible para el SuperUsuario, por lo que lo volvemos invisible.
        ajustes.setVisibility(View.INVISIBLE);
        Utilidades_Database.setUser(usuarioSesion);

        // Si la lista no está vacía, significa que hay un usuario en línea, por lo que copiamos el nombre.
        if (!Utilidades_Database.getUser().isEmpty()) {
            usuarioSesion = Utilidades_Database.getUser();
        }
        // Si no está vacía ponemos el valor true, si no false.
        if (!usuarioSesion.isEmpty()) {
            Utilidades_Database.setLogin(true);
        } else {
            Utilidades_Database.setLogin(false);
        }
        // Cuando el valor del login es true se actualiza los valores.
        if (Utilidades_Database.isLogin()) {
            // Si es el SuperUsuario quien tiene la sesión iniciada, el botón se vuelve visible.
            if (Utilidades_Database.getUser().equals("SuperUsuario")) {

                ajustes.setVisibility(View.VISIBLE);
            }
            imagenNavigationBar.setImageResource(R.drawable.pokeball_cerrada);
            Utilidades_Database.setUser(usuarioSesion);
            textViewHeader.setText(usuarioSesion.toUpperCase());
        }
        // Mostramos que no existe un usuario conectado si el login es false.
        else {
            imagenNavigationBar.setImageResource(R.drawable.pokeball_abierta);
            textViewHeader.setText(R.string.usuario_no_conectado);
        }
    }
}