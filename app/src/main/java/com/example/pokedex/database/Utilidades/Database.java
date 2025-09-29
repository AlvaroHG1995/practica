package com.example.pokedex.database.Utilidades;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import com.example.pokedex.ClasesDB.Movimiento;
import com.example.pokedex.ClasesDB.Objeto;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.ClasesDB.Usuario;

import java.util.ArrayList;

public class Database extends SQLiteOpenHelper {

    //TODO DATABASE
    public static final String DATABASE_NAME = "Pokedex";
    public static final int DATABASE_VERSION = 4;

    //TODO TABLA POKEMON
    public static final String TABLE_NAME_POKEMON = "Pokemons";
    public static final String COLUMN_PKM_ID = "ID_Pokemon";
    public static final String COLUMN_PKM_NAME = "Nombre_Pokemon";
    public static final String COLUMN_PKM_DESCRIPTION = "Descripción_Pokemon";
    public static final String COLUMN_PKM_CATEGORIA = "Categoría";
    public static final String COLUMN_PKM_ALTURA = "Altura";
    public static final String COLUMN_PKM_PESO = "Peso";
    public static final String COLUMN_PKM_SEXO = "Sexo";
    public static final String COLUMN_PKM_HABILIDAD = "Habilidad";
    public static final String COLUMN_PKM_TIPO1 = "Tipo1";
    public static final String COLUMN_PKM_TIPO2 = "Tipo2";
    public static final String COLUMN_PKM_PS = "PS";
    public static final String COLUMN_PKM_ATAQUE = "Ataque";
    public static final String COLUMN_PKM_DEFENSA = "Defensa";
    public static final String COLUMN_PKM_ATAQUES = "AtaqueS";
    public static final String COLUMN_PKM_DEFENSAS = "DefensaS";
    public static final String COLUMN_PKM_VELOCIDAD = "Velocidad";
    public static final String COLUMN_PKM_MOVIMIENTOS = "Movimientos";
    public static final String COLUMN_PKM_EVOLUCION = "Evolucion";
    public static final String COLUMN_PKM_NIVEL_EVOLUCION = "Nivel";
    public static final String COLUMN_PKM_NIVELES = "Niveles";


    //TODO TABLA MOVIMIENTOS
    public static final String TABLE_NAME_MOVIMIENTOS = "Movimientos";
    public static final String COLUMN_MOVIMIENTOS_NOMBRE = "Nombre";
    public static final String COLUMN_MOVIMIENTOS_DESCRIPCION = "Descripción";
    public static final String COLUMN_MOVIMIENTOS_TIPO = "Tipo";
    public static final String COLUMN_MOVIMIENTOS_POTENCIA = "Potencia";
    public static final String COLUMN_MOVIMIENTOS_PRECISION = "Precisión";


    //TODO TABLA USUARIOS
    public static final String TABLE_NAME_USUARIOS = "Usuarios";
    public static final String COLUMN_USUARIOS_ID = "ID";
    public static final String COLUMN_USUARIOS_NOMBRE = "Nombre";
    public static final String COLUMN_USUARIOS_PASS = "Cotnraseña";
    public static final String COLUMN_USUARIOS_EQUIPO = "Equipo";

    //TODO TABLA EQUIPOS
    public static final String TABLE_NAME_EQUIPOS = "Equipos";
    public static final String COLUMN_EQUIPOS_ID = "ID";
    public static final String COLUMN_EQUIPOS_NOMBRE = "Nombre";
    public static final String COLUMN_EQUIPOS_PKM1 = "Pokemon_1";
    public static final String COLUMN_EQUIPOS_PKM2 = "Pokemon_2";
    public static final String COLUMN_EQUIPOS_PKM3 = "Pokemon_3";
    public static final String COLUMN_EQUIPOS_PKM4 = "Pokemon_4";
    public static final String COLUMN_EQUIPOS_PKM5 = "Pokemon_5";
    public static final String COLUMN_EQUIPOS_PKM6 = "Pokemon_6";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM1 = "Objeto_Pokemon_1";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM2 = "Objeto_Pokemon_2";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM3 = "Objeto_Pokemon_3";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM4 = "Objeto_Pokemon_4";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM5 = "Objeto_Pokemon_5";
    public static final String COLUMN_EQUIPOS_OBJETO_PKM6 = "Objeto_Pokemon_6";

    //TODO TABLA OBJETOS
    public static final String TABLE_NAME_OBJETOS = "Objetos";
    public static final String COLUMN_OBJETOS_ID = "ID";
    public static final String COLUMN_OBJETOS_NOMBRE = "Nombre";
    public static final String COLUMN_OBJETOS_DESCRIPCION = "Descripción";
    public static final String COLUMN_OBJETOS_IMAGEN = "Nombre_imagen";

    //TODO -------------- QUERY DE TABLAS -------------- TODO//

    //TABLA OBJETOS
    String query_tabla_objetos = "CREATE TABLE " + TABLE_NAME_OBJETOS + "(" +
            COLUMN_OBJETOS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_OBJETOS_NOMBRE + " TEXT, " +
            COLUMN_OBJETOS_DESCRIPCION + " TEXT, " +
            COLUMN_OBJETOS_IMAGEN + " TEXT, " +
            "UNIQUE(" + COLUMN_OBJETOS_NOMBRE + ") ON CONFLICT IGNORE" +
            ")";
    // TABLA POKEMON
    String query_tabla_pokemons = "CREATE TABLE " + TABLE_NAME_POKEMON + "(" +
            COLUMN_PKM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_PKM_NAME + " TEXT, " +
            COLUMN_PKM_DESCRIPTION + " TEXT, " +
            COLUMN_PKM_CATEGORIA + " TEXT, " +
            COLUMN_PKM_ALTURA + " TEXT, " +
            COLUMN_PKM_PESO + " TEXT, " +
            COLUMN_PKM_SEXO + " TEXT, " +
            COLUMN_PKM_HABILIDAD + " TEXT, " +
            COLUMN_PKM_TIPO1 + " TEXT, " +
            COLUMN_PKM_TIPO2 + " TEXT, " +
            COLUMN_PKM_PS + " TEXT, " +
            COLUMN_PKM_ATAQUE + " TEXT, " +
            COLUMN_PKM_DEFENSA + " TEXT, " +
            COLUMN_PKM_ATAQUES + " TEXT, " +
            COLUMN_PKM_DEFENSAS + " TEXT, " +
            COLUMN_PKM_VELOCIDAD + " TEXT, " +
            COLUMN_PKM_EVOLUCION + " INTEGER," +
            COLUMN_PKM_NIVEL_EVOLUCION + " TEXT, " +
            COLUMN_PKM_MOVIMIENTOS + " TEXT, " +
            COLUMN_PKM_NIVELES + " TEXT, " +
            "FOREIGN KEY(" + COLUMN_PKM_EVOLUCION + ") REFERENCES " + TABLE_NAME_POKEMON + "(" + COLUMN_PKM_ID + ")," +
            "UNIQUE(" + COLUMN_PKM_NAME + ") ON CONFLICT IGNORE" +
            ")";

    // TABLA USUARIOS
    String query_tabla_usuarios =
            "CREATE TABLE " + TABLE_NAME_USUARIOS + " (" +
                    COLUMN_USUARIOS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    COLUMN_USUARIOS_NOMBRE + " TEXT, " +
                    COLUMN_USUARIOS_PASS + " TEXT, " +
                    COLUMN_USUARIOS_EQUIPO + " INTEGER, " +
                    "FOREIGN KEY(" + COLUMN_USUARIOS_EQUIPO + ") REFERENCES " + TABLE_NAME_EQUIPOS + "(" + COLUMN_EQUIPOS_ID + ")," +
                    "UNIQUE(" + COLUMN_USUARIOS_NOMBRE + ") ON CONFLICT IGNORE" +
                    ");";

    // TABLA EQUIPOS
    String query_tabla_equipos =
            "CREATE TABLE " + TABLE_NAME_EQUIPOS + " (" +
                    COLUMN_EQUIPOS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    COLUMN_EQUIPOS_NOMBRE + " TEXT, " +
                    COLUMN_EQUIPOS_PKM1 + " TEXT, " +
                    COLUMN_EQUIPOS_PKM2 + " TEXT, " +
                    COLUMN_EQUIPOS_PKM3 + " TEXT, " +
                    COLUMN_EQUIPOS_PKM4 + " TEXT, " +
                    COLUMN_EQUIPOS_PKM5 + " TEXT, " +
                    COLUMN_EQUIPOS_PKM6 + " TEXT, " +
                    COLUMN_EQUIPOS_OBJETO_PKM1 + " INTEGER, " +
                    COLUMN_EQUIPOS_OBJETO_PKM2 + " INTEGER, " +
                    COLUMN_EQUIPOS_OBJETO_PKM3 + " INTEGER, " +
                    COLUMN_EQUIPOS_OBJETO_PKM4 + " INTEGER, " +
                    COLUMN_EQUIPOS_OBJETO_PKM5 + " INTEGER, " +
                    COLUMN_EQUIPOS_OBJETO_PKM6 + " INTEGER, " +
                    "UNIQUE(" + COLUMN_EQUIPOS_NOMBRE + ") ON CONFLICT IGNORE" +
                    ");";


    // TABLA MOVIMIENTOS
    String query_tabla_movimientos = "CREATE TABLE " + TABLE_NAME_MOVIMIENTOS + "(" +
            COLUMN_MOVIMIENTOS_NOMBRE + " TEXT PRIMARY KEY UNIQUE, " +
            COLUMN_MOVIMIENTOS_DESCRIPCION + " TEXT, " +
            COLUMN_MOVIMIENTOS_TIPO + " TEXT," +
            COLUMN_MOVIMIENTOS_POTENCIA + " TEXT, " +
            COLUMN_MOVIMIENTOS_PRECISION + " TEXT, " +
            "UNIQUE(" + COLUMN_MOVIMIENTOS_NOMBRE + ") ON CONFLICT IGNORE" +
            ")";

    // Constructor
    public Database(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(query_tabla_usuarios);
        db.execSQL(query_tabla_equipos);
        db.execSQL(query_tabla_pokemons);
        db.execSQL(query_tabla_movimientos);
        db.execSQL(query_tabla_objetos);

        // Insertamos el usuario SuperUsuario al crear la Base de Datos.
        ContentValues valuesEquipo = new ContentValues();
        valuesEquipo.put(COLUMN_EQUIPOS_NOMBRE, "Equipo de SuperUsuario");
        long idEquipo = db.insert(TABLE_NAME_EQUIPOS, null, valuesEquipo);
        String password = PasswordHasher.hashPassword("SuperUsuarioPKM");

        ContentValues valuesUsuario = new ContentValues();
        valuesUsuario.put(COLUMN_USUARIOS_NOMBRE, "SuperUsuario");
        valuesUsuario.put(COLUMN_USUARIOS_PASS, password);
        valuesUsuario.put(COLUMN_USUARIOS_EQUIPO, idEquipo);
        db.insert(TABLE_NAME_USUARIOS, null, valuesUsuario);
        for (int i = 1; i < 7; i++) {
            //Metemos los Pokemons.
            ContentValues valuesPokemon = new ContentValues();
            valuesPokemon.put("Pokemon_" + i, "VACIO");
            db.update(TABLE_NAME_EQUIPOS, valuesPokemon, COLUMN_EQUIPOS_ID + " = ?", new String[]{String.valueOf(idEquipo)});
            //Metemos los objetos.
            ContentValues valuesObjeto = new ContentValues();
            valuesObjeto.put("Objeto_Pokemon_" + i, 1);
            db.update(TABLE_NAME_EQUIPOS, valuesObjeto, COLUMN_EQUIPOS_ID + " = ?", new String[]{String.valueOf(idEquipo)});
        }
    }

    public String getDbName() {
        return DATABASE_NAME;
    }

    public int getDatabaseVersion() {
        return DATABASE_VERSION;
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        // Si se necesita una actualización de la base de datos (cambios en la estructura), se puede manejar aquí.
        // Por ejemplo, eliminar la tabla y volver a crearla

        onCreate(sqLiteDatabase);
    }

    //TODO -------------- MÉTODOS PARA INGRESAR DATOS -------------- TODO//

    // Ingresar usuario
    public long registrarUsuario(String nombre, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Crear un nuevo equipo con nombre predeterminado
        ContentValues valuesEquipo = new ContentValues();
        valuesEquipo.put(COLUMN_EQUIPOS_NOMBRE, "Equipo de " + nombre);
        long idEquipo = db.insert(TABLE_NAME_EQUIPOS, null, valuesEquipo);


        if (idEquipo != -1) {
            // Asociar el equipo al nuevo usuario
            ContentValues valuesUsuario = new ContentValues();
            valuesUsuario.put(COLUMN_USUARIOS_NOMBRE, nombre);
            valuesUsuario.put(COLUMN_USUARIOS_PASS, password);
            valuesUsuario.put(COLUMN_USUARIOS_EQUIPO, idEquipo);

            long resultado = db.insert(TABLE_NAME_USUARIOS, null, valuesUsuario);
            db.close();

            return idEquipo; // Devuelve el ID del equipo recién insertado
        } else {
            db.close();
            return -1; // Indica que hubo un error al crear el equipo
        }
    }

    // Ingresar Objetos
    public void insertarObjetos(ArrayList<ArrayList<String>> objetos) {
        SQLiteDatabase db = this.getWritableDatabase();
        String nombre = "";
        String descripcion = "";
        String urlImagen = "";

        for (int i = 0; i < objetos.size(); i++) {
            nombre = objetos.get(i).get(0);
            descripcion = objetos.get(i).get(1);
            urlImagen = objetos.get(i).get(2);

            ContentValues values = new ContentValues();

            values.put(COLUMN_OBJETOS_NOMBRE, nombre);
            values.put(COLUMN_OBJETOS_DESCRIPCION, descripcion);
            values.put(COLUMN_OBJETOS_IMAGEN, urlImagen);

            db.insert(TABLE_NAME_OBJETOS, null, values);
        }
    }

    // Ingresar Movimientos.
    public void insertarMovimientos(ArrayList<ArrayList<String>> movimientos) {
        SQLiteDatabase db = this.getWritableDatabase();
        String nombre = "";
        String descripcion = "";
        String tipo = "";
        String potencia = "";
        String precision = "";
        for (int i = 0; i < movimientos.size(); i++) {
            nombre = movimientos.get(i).get(0);
            descripcion = movimientos.get(i).get(1);
            tipo = movimientos.get(i).get(2);
            potencia = movimientos.get(i).get(3);
            precision = movimientos.get(i).get(4);

            ContentValues values = new ContentValues();

            values.put(COLUMN_MOVIMIENTOS_NOMBRE, nombre);
            values.put(COLUMN_MOVIMIENTOS_DESCRIPCION, descripcion);
            values.put(COLUMN_MOVIMIENTOS_TIPO, tipo);
            values.put(COLUMN_MOVIMIENTOS_POTENCIA, potencia);
            values.put(COLUMN_MOVIMIENTOS_PRECISION, precision);
            db.insert(TABLE_NAME_MOVIMIENTOS, null, values);
        }
    }

    // Método para insertar pokemons en los equipos.
    public void ingresarPokemonColumna(int idEquipo, String columna, String nombrePokemon) {
        SQLiteDatabase db = this.getReadableDatabase();
        ContentValues valuesPokemon = new ContentValues();
        valuesPokemon.put(columna, nombrePokemon);

        db.update(TABLE_NAME_EQUIPOS, valuesPokemon, COLUMN_EQUIPOS_ID + " = ?", new String[]{String.valueOf(idEquipo)});

        db.close();

    }

    // Método para insertar objetos en los equipos.
    public void ingresarObjetoColumna(int idEquipo, String columna, int idObjeto) {
        SQLiteDatabase db = this.getReadableDatabase();
        ContentValues valuesObjeto = new ContentValues();
        valuesObjeto.put(columna, idObjeto);

        db.update(TABLE_NAME_EQUIPOS, valuesObjeto, COLUMN_EQUIPOS_ID + " = ?", new String[]{String.valueOf(idEquipo)});
    }

    // Ingresar Pokemons.
    public void insertarPokemon(ArrayList<String> pokemons, ArrayList<ArrayList<String>> datos, String movimientos_pokemon, String niveles) {
        SQLiteDatabase db = this.getWritableDatabase();

        if (151 == pokemons.size()) {
            String nombre = "";
            String descripcion = "";
            String categoria = "";
            String altura = "";
            String peso = "";
            String sexo = "";
            String habilidad = "";
            String tipo1 = "-";
            String tipo2 = "-";
            String ps = "";
            String ataque = "";
            String defensa = "";
            String ataque_especial = "";
            String defensa_especial = "";
            String velocidad = "";
            String id = "";  //id del pokemon al que evoluciona
            String nivel_evolucion = "-";

            String[] movimientos_pokemon_lista = movimientos_pokemon.split("\\r?\\n");
            String movimientos = "";
            String[] niveles_lista = niveles.split("\\r?\\n");
            String nivel = "";

            for (int i = 0; i < pokemons.size(); i++) {
                ArrayList<String> temporalDatos = datos.get(i);
                nombre = pokemons.get(i).split(":")[0];
                descripcion = pokemons.get(i).split(":")[1];
                categoria = temporalDatos.get(0);
                altura = temporalDatos.get(1);
                peso = temporalDatos.get(2);
                sexo = temporalDatos.get(3);
                habilidad = temporalDatos.get(4);

                tipo1 = temporalDatos.get(5);
                tipo2 = temporalDatos.get(6);
                ps = temporalDatos.get(7);
                ataque = temporalDatos.get(8);
                defensa = temporalDatos.get(9);
                ataque_especial = temporalDatos.get(10);
                defensa_especial = temporalDatos.get(11);
                velocidad = temporalDatos.get(12);
                id = temporalDatos.get(13);
                nivel_evolucion = temporalDatos.get(14);
                movimientos = movimientos_pokemon_lista[i];
                nivel = niveles_lista[i];


                ContentValues values = new ContentValues();
                values.put(COLUMN_PKM_NAME, nombre);
                values.put(COLUMN_PKM_DESCRIPTION, descripcion);
                values.put(COLUMN_PKM_CATEGORIA, categoria);
                values.put(COLUMN_PKM_ALTURA, altura);
                values.put(COLUMN_PKM_PESO, peso);
                values.put(COLUMN_PKM_SEXO, sexo);
                values.put(COLUMN_PKM_HABILIDAD, habilidad);
                values.put(COLUMN_PKM_TIPO1, tipo1);
                values.put(COLUMN_PKM_TIPO2, tipo2);
                values.put(COLUMN_PKM_PS, ps);
                values.put(COLUMN_PKM_ATAQUE, ataque);
                values.put(COLUMN_PKM_DEFENSA, defensa);
                values.put(COLUMN_PKM_ATAQUES, ataque_especial);
                values.put(COLUMN_PKM_DEFENSAS, defensa_especial);
                values.put(COLUMN_PKM_VELOCIDAD, velocidad);
                values.put(COLUMN_PKM_EVOLUCION, id);
                values.put(COLUMN_PKM_NIVEL_EVOLUCION, nivel_evolucion);
                values.put(COLUMN_PKM_MOVIMIENTOS, movimientos);
                values.put(COLUMN_PKM_NIVELES, nivel);

                db.insert(TABLE_NAME_POKEMON, null, values);
            }
        } else {
            throw new IllegalArgumentException("Ha ocurrido un error al insertar la base de datos de pokemons");
        }
        db.close();
    }

    //TODO -------------- MÉTODOS PARA ACTUALIZAR DATOS -------------- TODO//

    // MÉTODOS REFERENTES A USUARIOS.
    public void actualizarNombreUsuario(String usuarioActual, String nuevoNombreUsuario) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_USUARIOS_NOMBRE, nuevoNombreUsuario);

        // Actualizar el nombre de usuario en la base de datos
        db.update(TABLE_NAME_USUARIOS, values, COLUMN_USUARIOS_NOMBRE + " = ?", new String[]{usuarioActual});

        db.close();
    }

    public void actualizarPassword(String usuario, String nuevaPassword) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_USUARIOS_PASS, nuevaPassword);

        // Actualizar la contraseña en la base de datos
        db.update(TABLE_NAME_USUARIOS, values, COLUMN_USUARIOS_NOMBRE + " = ?", new String[]{usuario});

        db.close();
    }

    // MÉTODO REFERENTE A EQUIPOS.
    public void actualizarNombreEquipo(int idEquipo, String nuevoNombreEquipo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EQUIPOS_NOMBRE, nuevoNombreEquipo);

        // Actualiza el nombre del equipo en la tabla de equipos
        db.update(TABLE_NAME_EQUIPOS, values, COLUMN_EQUIPOS_ID + " = ?", new String[]{String.valueOf(idEquipo)});

        db.close();
    }


    //TODO -------------- MÉTODOS PARA OBTENER DATOS -------------- TODO//

    // ********************* MÉTODOS REFERENTES A POKEMONS. ********************* //

    // Método que devuelve un constructor más básico de los pokemons.
    public ArrayList<Pokemon> obtenerTodosLosPokemonsSimple() {
        ArrayList<Pokemon> listaPokemons = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_NAME_POKEMON,
                new String[]{COLUMN_PKM_ID, COLUMN_PKM_NAME, COLUMN_PKM_DESCRIPTION},
                null,
                null,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PKM_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_NAME));
                String descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_DESCRIPTION));

                Pokemon pokemon = new Pokemon(nombre, descripcion, id);
                listaPokemons.add(pokemon);
            } while (cursor.moveToNext());

            cursor.close();
        }
        Log.d("Extraer", "Los pokemons han sido extraídos correctamente");

        db.close();
        return listaPokemons;
    }

    public ArrayList<Pokemon> obtenerPokemonsPorEquipo(int equipoId) {
        ArrayList<Pokemon> listaPokemons = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Definir las columnas de los Pokémon en el equipo
        String[] columnasPokemon = {
                COLUMN_EQUIPOS_PKM1,
                COLUMN_EQUIPOS_PKM2,
                COLUMN_EQUIPOS_PKM3,
                COLUMN_EQUIPOS_PKM4,
                COLUMN_EQUIPOS_PKM5,
                COLUMN_EQUIPOS_PKM6
        };

        // Crear la cláusula WHERE para seleccionar el equipo específico
        String selection = COLUMN_EQUIPOS_ID + " = ?";
        String[] selectionArgs = {String.valueOf(equipoId)};

        Cursor cursor = db.query(
                TABLE_NAME_EQUIPOS,
                columnasPokemon,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                // Iterar a través de las columnas para obtener los nombres de los Pokémon
                for (String columna : columnasPokemon) {
                    String nombrePokemon = cursor.getString(cursor.getColumnIndexOrThrow(columna));

                    // Obtener el id del Pokémon desde la tabla de Pokémon
                    int idPokemon = 0; // Por defecto, el ID es 0 si el nombre es "VACIO"
                    if (!nombrePokemon.equals("VACIO")) {
                        idPokemon = obtenerIdPokemonPorNombre(nombrePokemon);
                    }

                    Pokemon pokemon = new Pokemon(nombrePokemon, idPokemon);
                    listaPokemons.add(pokemon);
                }
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return listaPokemons;
    }

    private int obtenerIdPokemonPorNombre(String nombrePokemon) {
        SQLiteDatabase db = this.getReadableDatabase();
        int idPokemon = 0; // Por defecto, el ID es 0 si no se encuentra el Pokémon

        String[] columnas = {COLUMN_PKM_ID};
        String seleccion = COLUMN_PKM_NAME + " = ?";
        String[] seleccionArgs = {nombrePokemon};

        Cursor cursor = db.query(
                TABLE_NAME_POKEMON,
                columnas,
                seleccion,
                seleccionArgs,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            idPokemon = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PKM_ID));
            cursor.close();
        }

        db.close();
        return idPokemon;
    }

    public String getNombrePkmFromColumna(int equipoId, String columna) {
        SQLiteDatabase db = this.getReadableDatabase();
        String output = "";

        Cursor cursor = db.query(
                TABLE_NAME_EQUIPOS,
                new String[]{columna},
                COLUMN_EQUIPOS_ID + " =?",
                new String[]{String.valueOf(equipoId)},
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            output = cursor.getString(cursor.getColumnIndexOrThrow(columna));
            cursor.close();
        }
        db.close();
        return output;
    }

    public Pokemon obtenerPokemonPorId(int pokemonId) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_NAME_POKEMON,
                new String[]{COLUMN_PKM_ID, COLUMN_PKM_NAME, COLUMN_PKM_DESCRIPTION,
                        COLUMN_PKM_CATEGORIA, COLUMN_PKM_ALTURA, COLUMN_PKM_PESO,
                        COLUMN_PKM_SEXO, COLUMN_PKM_HABILIDAD, COLUMN_PKM_TIPO1,
                        COLUMN_PKM_TIPO2, COLUMN_PKM_PS, COLUMN_PKM_ATAQUE,
                        COLUMN_PKM_DEFENSA, COLUMN_PKM_ATAQUES, COLUMN_PKM_DEFENSAS,
                        COLUMN_PKM_VELOCIDAD, COLUMN_PKM_EVOLUCION, COLUMN_PKM_NIVEL_EVOLUCION, COLUMN_PKM_MOVIMIENTOS, COLUMN_PKM_NIVELES},
                COLUMN_PKM_ID + " = ?",
                new String[]{String.valueOf(pokemonId)},
                null,
                null,
                null
        );

        Pokemon pokemon = null;
        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PKM_ID));
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_NAME));
            String descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_DESCRIPTION));
            String categoria = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_CATEGORIA));
            String altura = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_ALTURA));
            String peso = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_PESO));
            String sexo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_SEXO));
            String habilidad = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_HABILIDAD));
            String tipo1 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_TIPO1));
            String tipo2 = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_TIPO2));
            String ps = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_PS));
            String ataque = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_ATAQUE));
            String defensa = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_DEFENSA));
            String ataqueS = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_ATAQUES));
            String defensaS = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_DEFENSAS));
            String velocidad = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_VELOCIDAD));
            // si es null, obtenemos un 0 para evitar errores.
            int evolucion = cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_PKM_EVOLUCION)) ? 0 : cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PKM_EVOLUCION));
            String nivel = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_NIVEL_EVOLUCION));
            String movimientos = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_MOVIMIENTOS));
            String niveles = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PKM_NIVELES));

            pokemon = new Pokemon(id, nombre, descripcion, categoria, altura, peso,
                    sexo, habilidad, tipo1, tipo2, ps, ataque, defensa, ataqueS, defensaS,
                    velocidad, evolucion, nivel, movimientos, niveles);

            cursor.close();
        }

        db.close();
        return pokemon;
    }

    // ********************* MÉTODOS REFERENTES A EQUIPOS. ********************* //

    public int getIdEquipo(String nombreUsuario) {
        SQLiteDatabase db = this.getReadableDatabase();
        int idEquipo = -1; // Valor predeterminado si no se encuentra ningún equipo

        // Cláusula WHERE para filtrar por nombre de usuario
        String seleccion = COLUMN_USUARIOS_NOMBRE + " = ?";
        String[] seleccionArgs = {nombreUsuario};

        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS, // Tabla de la base de datos
                new String[]{COLUMN_USUARIOS_EQUIPO}, // Columnas que deseamos obtener
                seleccion, // Cláusula WHERE
                seleccionArgs, // Valores de la cláusula WHERE
                null,
                null,
                null
        );

        // Verifica si se encontró un resultado y obtén el ID del equipo
        if (cursor != null && cursor.moveToFirst()) {
            idEquipo = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_EQUIPO));
            cursor.close();
        }
        db.close();

        return idEquipo;
    }

    public String getNombreEquipo(String nombreUsuario) {
        SQLiteDatabase db = this.getReadableDatabase();
        String output = "";

        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS, // Nombre de la tabla de usuarios
                new String[]{COLUMN_USUARIOS_EQUIPO}, // Columnas que deseas obtener
                COLUMN_USUARIOS_NOMBRE + " = ?", // Condición de selección basada en el nombre del usuario
                new String[]{nombreUsuario}, // Argumentos de la condición
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            int equipoId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_EQUIPO));
            cursor.close();

            // Ahora necesitas obtener el nombre del equipo basado en el equipoId
            output = getNombreEquipoFromId(equipoId); // Método para obtener el nombre del equipo basado en su ID
        }
        db.close();
        return output;
    }

    public String getNombreEquipoFromId(int equipoId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String output = "";

        Cursor cursor = db.query(
                TABLE_NAME_EQUIPOS, // Nombre de la tabla de equipos
                new String[]{COLUMN_EQUIPOS_NOMBRE}, // Columna que deseas obtener
                COLUMN_EQUIPOS_ID + " = ?", // Condición de selección basada en el ID del equipo
                new String[]{String.valueOf(equipoId)}, // Argumentos de la condición
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            output = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EQUIPOS_NOMBRE));
            cursor.close();
        }
        db.close();
        return output;
    }

    // ********************* MÉTODOS REFERENTES A USUARIOS. ********************* //

    public boolean usuarioExiste(String username) {
        // Consultar la base de datos para verificar si el usuario existe
        SQLiteDatabase db = this.getReadableDatabase();
        String[] projection = {COLUMN_USUARIOS_NOMBRE};
        String selection = COLUMN_USUARIOS_NOMBRE + " = ?";
        String[] selectionArgs = {username};

        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        );
        boolean existe = cursor != null && cursor.getCount() > 0;

        if (cursor != null) {
            cursor.close();
        }
        db.close();

        return existe;
    }

    public ArrayList<Usuario> obtenerTodosLosUsuarios() {
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS,
                new String[]{COLUMN_USUARIOS_ID, COLUMN_USUARIOS_NOMBRE, COLUMN_USUARIOS_EQUIPO},
                null,
                null,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_ID));

                // Saltar la primera fila (objeto con id = 1)
                if (id == 1) {
                    continue;
                }
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_NOMBRE));
                int idEquipo = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_EQUIPO));

                Usuario usuario = new Usuario(id, nombre, idEquipo);
                listaUsuarios.add(usuario);
            } while (cursor.moveToNext());

            cursor.close();
        }
        Log.d("Extraer", "Los pokemons han sido extraídos correctamente");

        db.close();
        return listaUsuarios;
    }

    public int getUsuarioId(String nombreUsuario) {
        SQLiteDatabase db = this.getReadableDatabase();
        int idUsuario = -1;  // Valor por defecto si no se encuentra el usuario

        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS,
                new String[]{COLUMN_USUARIOS_ID},
                COLUMN_USUARIOS_NOMBRE + " = ?",
                new String[]{nombreUsuario},
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            idUsuario = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_ID));
            cursor.close();
        }

        db.close();
        return idUsuario;
    }
    // ********************* MÉTODOS REFERENTES A MOVIMIENTOS ********************* //

    public Movimiento getMovimientoPokemon(String nombre) {
        SQLiteDatabase db = this.getWritableDatabase();
        String nombreMovimiento = "";
        String descripcion = "";
        String tipo = "";
        String potencia = "";
        String precision = "";
        Movimiento movimiento = null;

        String[] projection = {
                COLUMN_MOVIMIENTOS_NOMBRE,
                COLUMN_MOVIMIENTOS_DESCRIPCION,
                COLUMN_MOVIMIENTOS_TIPO,
                COLUMN_MOVIMIENTOS_POTENCIA,
                COLUMN_MOVIMIENTOS_PRECISION
        };

        String selection = COLUMN_MOVIMIENTOS_NOMBRE + " = ?";
        String[] selectionArgs = {nombre};

        Cursor cursor = db.query(
                TABLE_NAME_MOVIMIENTOS,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            nombreMovimiento = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOVIMIENTOS_NOMBRE));
            descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOVIMIENTOS_DESCRIPCION));
            tipo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOVIMIENTOS_TIPO));
            potencia = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOVIMIENTOS_POTENCIA));
            precision = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOVIMIENTOS_PRECISION));

            movimiento = new Movimiento(nombreMovimiento, descripcion, tipo, potencia, precision);

            cursor.close();
        }
        db.close();

        return movimiento;
    }

    // ********************* MÉTODOS REFERENTES A OBJETOS. ********************* //
    public ArrayList<Objeto> obtenerTodosLosObjetos() {
        ArrayList<Objeto> listaObjetos = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_NAME_OBJETOS,
                new String[]{COLUMN_OBJETOS_ID, COLUMN_OBJETOS_NOMBRE, COLUMN_OBJETOS_DESCRIPCION, COLUMN_OBJETOS_IMAGEN},
                null,
                null,
                null,
                null,
                null
        );

        // Verificar si el cursor tiene datos
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_ID));

                // Saltar la primera fila (objeto con id = 1)
                if (id == 1) {
                    continue;
                }

                // Obtener los valores de cada fila
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_NOMBRE));
                String descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_DESCRIPCION));
                String urlImagen = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_IMAGEN));

                // Crear un objeto Objeto y agregarlo a la lista
                Objeto objeto = new Objeto(id, nombre, descripcion, urlImagen);
                listaObjetos.add(objeto);
            } while (cursor.moveToNext());
            // Cerrar el cursor
            cursor.close();
        }
        // Retornar la lista de objetos
        return listaObjetos;
    }

    public String getImagen(int idObjeto) {
        SQLiteDatabase db = this.getReadableDatabase();
        String imagen = null;

        // Columnas que deseas recuperar
        String[] columnas = {COLUMN_OBJETOS_IMAGEN};

        // Clausula WHERE para filtrar por idObjeto
        String seleccion = COLUMN_OBJETOS_ID + " = ?";
        String[] seleccionArgs = {String.valueOf(idObjeto)};

        // Realizar la consulta SQL
        Cursor cursor = db.query(
                TABLE_NAME_OBJETOS,
                columnas,
                seleccion,
                seleccionArgs,
                null,
                null,
                null
        );
        // Verificar si el cursor tiene datos
        if (cursor != null && cursor.moveToFirst()) {
            // Obtener la imagen de la primera fila
            imagen = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBJETOS_IMAGEN));
            cursor.close();
        }
        // Retornar la imagen
        return imagen;
    }

    public ArrayList<Objeto> obtenerObjetosPorEquipo(int equipoId) {
        ArrayList<Objeto> listaObjetos = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Definir las columnas de los objetos en el equipo
        String[] columnasObjetos = {
                COLUMN_EQUIPOS_OBJETO_PKM1,
                COLUMN_EQUIPOS_OBJETO_PKM2,
                COLUMN_EQUIPOS_OBJETO_PKM3,
                COLUMN_EQUIPOS_OBJETO_PKM4,
                COLUMN_EQUIPOS_OBJETO_PKM5,
                COLUMN_EQUIPOS_OBJETO_PKM6
        };

        // Crear la cláusula WHERE para seleccionar el equipo específico
        String selection = COLUMN_EQUIPOS_ID + " = ?";
        String[] selectionArgs = {String.valueOf(equipoId)};

        Cursor cursor = db.query(
                TABLE_NAME_EQUIPOS,
                columnasObjetos,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                // Iterar a través de las columnas para obtener el id de los objetos
                for (String columna : columnasObjetos) {
                    int idObjeto = cursor.getInt(cursor.getColumnIndexOrThrow(columna));
                    Objeto objeto = new Objeto(idObjeto);
                    listaObjetos.add(objeto);
                }
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();

        return listaObjetos;

    }

    //TODO -------------- MÉTODOS PARA ELIMINAR DATOS -------------- TODO//

    public void eliminarUsuario(int idUsuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME_USUARIOS, COLUMN_USUARIOS_ID + " = ?", new String[]{String.valueOf(idUsuario)});
        db.close();
    }

    // Método para eliminar una tabla de la base de datos
    public void eliminarTabla(String nombreTabla) {
        SQLiteDatabase db = this.getWritableDatabase();
        if (existeTabla(nombreTabla, db)) {
            db.execSQL("DROP TABLE IF EXISTS " + nombreTabla);
            Log.d("Tabla eliminada", "La tabla se ha eliminado correctamente.");
        } else {
            Log.d("Tabla no existe", "La tabla no existe, no se puede eliminar.");
        }
        db.close();
    }
    //TODO -------------- MÉTODOS DE CATEGORÍA OFFTOPIC -------------- TODO//

    // Método para obtener el tamaño de la tabla.
    public int getSizeTable(String tabla) {
        int count = 0;
        Cursor cursor = null;
        try {
            SQLiteDatabase db = this.getReadableDatabase();
            String query = "SELECT COUNT(*) FROM " + tabla;
            cursor = db.rawQuery(query, null);

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return count;
    }

    // Método para comprobar si la tabla existe.
    private boolean existeTabla(String nombreTabla, SQLiteDatabase db) {
        Cursor cursor = db.rawQuery("SELECT DISTINCT tbl_name FROM sqlite_master WHERE tbl_name = '" + nombreTabla + "'", null);
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        return existe;
    }

    // Método para obtener la contraseña del usuario y descifrarla.
    public String getHashedPassword(String usuario) {
        String hashedPassword = null;
        SQLiteDatabase db = this.getReadableDatabase();

        // Define la columna de la contraseña hasheada
        String[] projection = {COLUMN_USUARIOS_PASS};

        // Define la cláusula WHERE para seleccionar el usuario específico
        String selection = COLUMN_USUARIOS_NOMBRE + " = ?";
        String[] selectionArgs = {usuario};

        // Realiza la consulta SQL para obtener la contraseña hasheada del usuario
        Cursor cursor = db.query(
                TABLE_NAME_USUARIOS,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        // Verifica si se encontró un resultado y obtén la contraseña hasheada
        if (cursor != null && cursor.moveToFirst()) {
            hashedPassword = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USUARIOS_PASS));
            cursor.close();
        }

        return hashedPassword;
    }

}
