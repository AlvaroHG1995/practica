package com.example.pokedex.Tabs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.PageController.PageController;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;

/**
 * Clase que representa la actividad que muestra los detalles de un Pokémon en pestañas.
 */
public class pokemonTab extends AppCompatActivity {

    /** ID del Pokémon mostrado. */
    int id;

    /** Instancia de la base de datos utilizada para obtener datos del Pokémon. */
    Database db = new Database(this);

    /** Pokémon mostrado en la actividad. */
    Pokemon pokemon;

    /** Layout de pestañas. */
    TabLayout tabLayout;

    /** ViewPager para gestionar las pestañas. */
    ViewPager2 viewPager;

    /** Elemento de pestaña para los detalles del Pokémon. */
    TabItem detalles;

    /** Elemento de pestaña para las estadísticas del Pokémon. */
    TabItem stats;

    /** Elemento de pestaña para la evolución del Pokémon. */
    TabItem evolucion;

    /** Elemento de pestaña para los movimientos del Pokémon. */
    TabItem movimientos;

    /** Adaptador para manejar las pestañas. */
    PageController pageController;

    /** Botón para añadir el Pokémon al equipo. */
    Button buttonEquipo;

    /** Nombre del Pokémon. */
    String nombre;

    /** Imagen del Pokémon. */
    ImageView imagenPKM;

    /** Icono del tipo primario del Pokémon. */
    ImageView tipo1;

    /** Icono del tipo secundario del Pokémon. */
    ImageView tipo2;

    /** Nombre del recurso para acceder a las imágenes del Pokémon. */
    String resourceName;

    /** Nombre del tipo primario del Pokémon. */
    String nombreTipo1;

    /** Nombre del tipo secundario del Pokémon. */
    String nombreTipo2;

    /** ID del equipo actual. */
    int idEquipo;

    /** Color del tipo primario del Pokémon. */
    int color1;

    /** Color del tipo secundario del Pokémon. */
    int color2;

    /** Vista utilizada para mostrar el fondo con gradiente de colores según los tipos del Pokémon. */
    View view;

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Instancia previamente guardada del estado de la actividad, si existe.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_tab);

        // Cogemos el valor del pokemon seleccionado en la actividad Pokedex.
        Intent intent = getIntent();
        id = intent.getIntExtra("ID", 0);
        Utilidades_Database.setIdPokemon(id);
        String usuarioSesion = Utilidades_Database.getUser();

        // Asociamos el pokemon con el id anteriormente obtenido.
        pokemon = db.obtenerPokemonPorId(id);
        nombre = pokemon.getNombre();

        //OBTENEMOS EL ID DEL EQUIPO
        if (!usuarioSesion.isEmpty()) {
            idEquipo = db.getIdEquipo(usuarioSesion);
        } else {
            idEquipo = 0;
        }

        //Cogemos los tipos del pokemon:
        nombreTipo1 = pokemon.getTipo1().toLowerCase();
        if (pokemon.getTipo2().equals("-")) {
            nombreTipo2 = "neutro";
        } else {
            nombreTipo2 = pokemon.getTipo2().toLowerCase();
        }
        // Asociamos los colores.
        color1 = identificarColor(nombreTipo1);
        color2 = identificarColor(nombreTipo2);

        // Obtener referencia al view
        view = findViewById(R.id.backgroundView);

        // Crear el fondo con gradiente de dos colores
        GradientDrawable gradientDrawable = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{color1, color2});

        // Aplicar el gradiente como fondo
        view.setBackground(gradientDrawable);

        //Asociamos variables
        buttonEquipo = findViewById(R.id.buttonEquipo);

        buttonEquipo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!Utilidades_Database.isLogin()) {
                    Toast.makeText(pokemonTab.this, "No existe una sesión iniciada.", Toast.LENGTH_SHORT).show();
                } else {
                    PopupMenu popupMenu = new PopupMenu(pokemonTab.this, v);
                    popupMenu.getMenuInflater().inflate(R.menu.menu_equipo, popupMenu.getMenu());

                    // Manejar clics en las opciones del menú
                    popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {
                            int itemId = item.getItemId();

                            if (itemId == R.id.action_pokemon1) {
                                // Lógica para la opción Pokemon1
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_1", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.action_pokemon2) {
                                // Lógica para la opción Pokemon2
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_2", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.action_pokemon3) {
                                // Lógica para la opción Pokemon3
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_3", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.action_pokemon4) {
                                // Lógica para la opción Pokemon4
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_4", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.action_pokemon5) {
                                // Lógica para la opción Pokemon5
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_5", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.action_pokemon6) {
                                // Lógica para la opción Pokemon6
                                db.ingresarPokemonColumna(idEquipo, "Pokemon_6", nombre);
                                Toast.makeText(pokemonTab.this, "Pokemon añadido", Toast.LENGTH_SHORT).show();
                                return true;
                            }
                            return false;
                        }
                    });
                    // Mostrar el PopupMenu
                    popupMenu.show();
                }
            }
        });

        // Asociamos el resto de variables.
        imagenPKM = findViewById(R.id.imagenTabObjeto);
        tipo1 = findViewById(R.id.tipo1);
        tipo2 = findViewById(R.id.tipo2);
        resourceName = "pokemon_";
        int resourceId = getResources().getIdentifier((resourceName + id), "drawable", getPackageName());
        imagenPKM.setImageResource(resourceId);
        tipo1.setImageResource(getResources().getIdentifier((resourceName + nombreTipo1), "drawable", getPackageName()));
        tipo2.setImageResource(getResources().getIdentifier((resourceName + nombreTipo2), "drawable", getPackageName()));

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        detalles = findViewById(R.id.tabDetalles);
        stats = findViewById(R.id.tabStats);
        evolucion = findViewById(R.id.tabEvolucion);
        movimientos = findViewById(R.id.tabMovimientos);
        pageController = new PageController(getSupportFragmentManager(), getLifecycle());
        viewPager.setAdapter(pageController);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
            }
        });

    }

    //Método para asignar el color según el tipo.
    int identificarColor(String tipo) {
        switch (tipo.toLowerCase()) {
            case "acero":
                return Color.parseColor("#B8B8D0"); // Color gris azulado
            case "agua":
                return Color.parseColor("#6890F0"); // Color azul claro
            case "bicho":
                return Color.parseColor("#A8B820"); // Color verde oliva
            case "dragon":
                return Color.parseColor("#7038F8"); // Color púrpura
            case "electrico":
                return Color.parseColor("#F8D030"); // Color amarillo claro
            case "fantasma":
                return Color.parseColor("#705898"); // Color morado oscuro
            case "fuego":
                return Color.parseColor("#F08030"); // Color naranja
            case "hielo":
                return Color.parseColor("#98D8D8"); // Color celeste claro
            case "lucha":
                return Color.parseColor("#C03028"); // Color rojo oscuro
            case "normal":
                return Color.parseColor("#A8A878"); // Color marrón claro
            case "planta":
                return Color.parseColor("#78C850"); // Color verde claro
            case "psiquico":
                return Color.parseColor("#F85888"); // Color rosa claro
            case "roca":
                return Color.parseColor("#B8A038"); // Color amarillo oscuro
            case "siniestro":
                return Color.parseColor("#705848"); // Color gris oscuro
            case "tierra":
                return Color.parseColor("#E0C068"); // Color marrón claro
            case "veneno":
                return Color.parseColor("#A040A0"); // Color morado oscuro
            case "volador":
                return Color.parseColor("#A890F0"); // Color azul claro
            default:
                return Color.BLACK; // Color por defecto
        }
    }
}