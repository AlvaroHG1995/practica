package com.example.pokedex.ClasesDB;

/**
 * La clase Usuario representa un usuario en la aplicación Pokedex.
 */
public class Usuario {

    private int idUsuario;
    private String nombre;
    private int idEquipo;

    /**
     * Constructor de la clase Usuario.
     *
     * @param idUsuario El ID del usuario.
     * @param nombre El nombre del usuario.
     * @param idEquipo El ID del equipo del usuario.
     */
    public Usuario(int idUsuario, String nombre, int idEquipo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.idEquipo = idEquipo;
    }

    /**
     * Obtiene el ID del usuario.
     *
     * @return El ID del usuario.
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el ID del usuario.
     *
     * @param idUsuario El ID del usuario.
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return El nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del usuario.
     *
     * @param nombre El nombre del usuario.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el ID del equipo del usuario.
     *
     * @return El ID del equipo del usuario.
     */
    public int getIdEquipo() {
        return idEquipo;
    }

    /**
     * Establece el ID del equipo del usuario.
     *
     * @param idEquipo El ID del equipo del usuario.
     */
    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }
}
