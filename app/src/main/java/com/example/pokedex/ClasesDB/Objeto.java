package com.example.pokedex.ClasesDB;

/**
 * Clase que representa un objeto en la Pokédex.
 */
public class Objeto {
    private final int ID;
    private String nombre;
    private String descripcion;
    private String urlImagen;

    /**
     * Constructor que inicializa un objeto con su ID.
     *
     * @param id El ID del objeto.
     */
    public Objeto(int id) {
        this.ID = id;
    }

    /**
     * Constructor que inicializa un objeto con su ID, nombre, descripción y URL de imagen.
     *
     * @param id          El ID del objeto.
     * @param nombre      El nombre del objeto.
     * @param descripcion La descripción del objeto.
     * @param urlImagen   La URL de la imagen asociada al objeto.
     */
    public Objeto(int id, String nombre, String descripcion, String urlImagen) {
        this.ID = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
    }

    /**
     * Obtiene el nombre del objeto.
     *
     * @return El nombre del objeto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el ID del objeto.
     *
     * @return El ID del objeto.
     */
    public int getID() {
        return ID;
    }

    /**
     * Establece el nombre del objeto.
     *
     * @param nombre El nuevo nombre del objeto.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción del objeto.
     *
     * @return La descripción del objeto.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del objeto.
     *
     * @param descripcion La nueva descripción del objeto.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la URL de la imagen asociada al objeto.
     *
     * @return La URL de la imagen asociada al objeto.
     */
    public String getUrlImagen() {
        return urlImagen;
    }
}
