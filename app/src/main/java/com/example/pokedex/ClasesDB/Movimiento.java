package com.example.pokedex.ClasesDB;

public class Movimiento {
    /**
     * Declaración de atributos.
     */

    private String nombre;
    private String descripcion;
    private String tipo;
    private String potencia;
    private String precision;

    /**
     * Constructor.
     */
    public Movimiento(String nombre, String descripcion, String tipo, String potencia, String precision) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.potencia = potencia;
        this.precision = precision;
    }

    /**
     *  Obtiene el nombre del objeto.
     *
     * @return El nombre del objeto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el nombre del objeto.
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
     * Obtiene el tipo del objeto.
     *
     * @return El tipo del objeto.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo del objeto.
     *
     * @param tipo El nuevo tipo del objeto.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene la potencia del objeto.
     *
     * @return La potencia del objeto.
     */
    public String getPotencia() {
        return potencia;
    }

    /**
     * Establece la potencia del objeto.
     *
     * @param potencia La nueva potencia del objeto.
     */
    public void setPotencia(String potencia) {
        this.potencia = potencia;
    }

    /**
     * Obtiene la precisión del objeto.
     *
     * @return La precisión del objeto.
     */
    public String getPrecision() {
        return precision;
    }

    /**
     * Establece la precisión del objeto.
     *
     * @param precision La nueva precisión del objeto.
     */
    public void setPrecision(String precision) {
        this.precision = precision;
    }

}
