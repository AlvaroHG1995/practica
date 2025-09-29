package com.example.pokedex.ClasesDB;

/**
 * Clase que representa un Pokemon en la Pokedex.
 */
public class Pokemon {

    private int id;
    private String nombre;
    private String descripcion;
    private String imagen;
    private String categoria;
    private String altura;
    private String peso;
    private String sexo;
    private String habilidad;
    private String tipo1;
    private String tipo2;
    private String hp;
    private String ataque;
    private String defensa;
    private String ataqueS;
    private String defensaS;
    private String velocidad;
    private int evolucion;
    private String nivel_evolucion;
    private String movimientos;
    private String niveles;

    /**
     * Crea un nuevo Pokémon con un nombre y un ID.
     *
     * @param nombre El nombre del Pokémon.
     * @param id     El ID del Pokémon.
     */
    public Pokemon(String nombre, int id) {
        this.id = id;
        this.nombre = nombre;
    }

    /**
     * Crea un nuevo Pokémon con un nombre, descripción y un ID.
     *
     * @param nombre      El nombre del Pokémon.
     * @param descripcion La descripción del Pokémon.
     * @param id          El ID del Pokémon.
     */
    public Pokemon(String nombre, String descripcion, int id) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = "pokemon_" + id;
    }

    /**
     * Crea un nuevo Pokémon con un nombre específico.
     *
     * @param nombrePokemon El nombre del Pokémon.
     */
    public Pokemon(String nombrePokemon) {
        this.nombre = nombrePokemon;
    }

    /**
     * Crea un nuevo Pokémon con todos sus atributos especificados.
     *
     * @param id             El ID del Pokémon.
     * @param nombre         El nombre del Pokémon.
     * @param descripcion    La descripción del Pokémon.
     * @param categoria      La categoría del Pokémon.
     * @param altura         La altura del Pokémon.
     * @param peso           El peso del Pokémon.
     * @param sexo           El sexo del Pokémon.
     * @param habilidad      La habilidad del Pokémon.
     * @param tipo1          El primer tipo del Pokémon.
     * @param tipo2          El segundo tipo del Pokémon.
     * @param hp             Los puntos de vida del Pokémon.
     * @param ataque         El ataque del Pokémon.
     * @param defensa        La defensa del Pokémon.
     * @param ataqueS        El ataque especial del Pokémon.
     * @param defensaS       La defensa especial del Pokémon.
     * @param velocidad      La velocidad del Pokémon.
     * @param evolucion      La evolución del Pokémon.
     * @param nivel_evolucion El nivel de evolución del Pokémon.
     * @param movimientos    Los movimientos del Pokémon.
     * @param niveles        Los niveles del Pokémon.
     */
    public Pokemon(int id, String nombre, String descripcion, String categoria, String altura, String peso,
                   String sexo, String habilidad, String tipo1, String tipo2, String hp, String ataque,
                   String defensa, String ataqueS, String defensaS, String velocidad, int evolucion, String nivel_evolucion, String movimientos, String niveles) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = "pokemon_" + id;
        this.categoria = categoria;
        this.altura = altura;
        this.peso = peso;
        this.sexo = sexo;
        this.habilidad = habilidad;
        this.tipo1 = tipo1;
        this.tipo2 = tipo2;
        this.hp = hp;
        this.ataque = ataque;
        this.defensa = defensa;
        this.ataqueS = ataqueS;
        this.defensaS = defensaS;
        this.velocidad = velocidad;
        this.evolucion = evolucion;
        this.nivel_evolucion = nivel_evolucion;
        this.movimientos = movimientos;
        this.niveles = niveles;
    }

    /**
     * Obtiene el ID del Pokémon.
     *
     * @return El ID del Pokémon.
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene la imagen del Pokémon.
     *
     * @return La imagen del Pokémon.
     */
    String getImagen() {
        return this.imagen;
    }

    /**
     * Obtiene la evolución del Pokémon.
     *
     * @return La evolución del Pokémon.
     */
    public int getEvolucion() {
        return evolucion;
    }


    /**
     * Establece la evolución del Pokémon.
     *
     * @param evolucion La evolución del Pokémon.
     */
    public void setEvolucion(int evolucion) {
        this.evolucion = evolucion;
    }

    /**
     * Establece el ID del Pokémon.
     *
     * @param id El ID del Pokémon.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del Pokémon.
     *
     * @return El nombre del Pokémon.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del Pokémon.
     *
     * @param nombre El nombre del Pokémon.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción del Pokémon.
     *
     * @return La descripción del Pokémon.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del Pokémon.
     *
     * @param descripcion La descripción del Pokémon.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la categoría del Pokémon.
     *
     * @return La categoría del Pokémon.
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Establece la categoría del Pokémon.
     *
     * @param categoria La categoría del Pokémon.
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Obtiene la altura del Pokémon.
     *
     * @return La altura del Pokémon.
     */
    public String getAltura() {
        return altura;
    }

    /**
     * Establece la altura del Pokémon.
     *
     * @param altura La altura del Pokémon.
     */
    public void setAltura(String altura) {
        this.altura = altura;
    }

    /**
     * Obtiene el peso del Pokémon.
     *
     * @return El peso del Pokémon.
     */
    public String getPeso() {
        return peso;
    }

    /**
     * Establece el peso del Pokémon.
     *
     * @param peso El peso del Pokémon.
     */
    public void setPeso(String peso) {
        this.peso = peso;
    }

    /**
     * Obtiene el sexo del Pokémon.
     *
     * @return El sexo del Pokémon.
     */
    public String getSexo() {
        return sexo;
    }


    /**
     * Establece el sexo del Pokémon.
     *
     * @param sexo El sexo del Pokémon.
     */
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    /**
     * Obtiene la habilidad del Pokémon.
     *
     * @return La habilidad del Pokémon.
     */
    public String getHabilidad() {
        return habilidad;
    }

    /**
     * Establece la habilidad del Pokémon.
     *
     * @param habilidad La habilidad del Pokémon.
     */
    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }

    /**
     * Obtiene el primer tipo del Pokémon.
     *
     * @return El primer tipo del Pokémon.
     */
    public String getTipo1() {
        return tipo1;
    }

    /**
     * Establece el primer tipo del Pokémon.
     *
     * @param tipo1 El primer tipo del Pokémon.
     */
    public void setTipo1(String tipo1) {
        this.tipo1 = tipo1;
    }

    /**
     * Obtiene el segundo tipo del Pokémon.
     *
     * @return El segundo tipo del Pokémon.
     */
    public String getTipo2() {
        return tipo2;
    }

    /**
     * Establece el segundo tipo del Pokémon.
     *
     * @param tipo2 El segundo tipo del Pokémon.
     */
    public void setTipo2(String tipo2) {
        this.tipo2 = tipo2;
    }

    /**
     * Obtiene los puntos de vida del Pokémon.
     *
     * @return Los puntos de vida del Pokémon.
     */
    public String getHp() {
        return hp;
    }

    /**
     * Establece los puntos de vida del Pokémon.
     *
     * @param hp Los puntos de vida del Pokémon.
     */
    public void setHp(String hp) {
        this.hp = hp;
    }


    /**
     * Obtiene el valor del atributo "ataque" del Pokémon.
     *
     * @return El valor del atributo "ataque".
     */
    public String getAtaque() {
        return ataque;
    }

    /**
     * Establece el valor del atributo "ataque" del Pokémon.
     *
     * @param ataque El nuevo valor del atributo "ataque".
     */
    public void setAtaque(String ataque) {
        this.ataque = ataque;
    }

    /**
     * Obtiene el valor del atributo "defensa" del Pokémon.
     *
     * @return El valor del atributo "defensa".
     */
    public String getDefensa() {
        return defensa;
    }

    /**
     * Establece el valor del atributo "defensa" del Pokémon.
     *
     * @param defensa El nuevo valor del atributo "defensa".
     */
    public void setDefensa(String defensa) {
        this.defensa = defensa;
    }

    /**
     * Obtiene el valor del atributo "ataqueS" del Pokémon.
     *
     * @return El valor del atributo "ataqueS".
     */
    public String getAtaqueS() {
        return ataqueS;
    }

    /**
     * Establece el valor del atributo "ataqueS" del Pokémon.
     *
     * @param ataqueS El nuevo valor del atributo "ataqueS".
     */
    public void setAtaqueS(String ataqueS) {
        this.ataqueS = ataqueS;
    }

    /**
     * Obtiene el valor del atributo "defensaS" del Pokémon.
     *
     * @return El valor del atributo "defensaS".
     */
    public String getDefensaS() {
        return defensaS;
    }

    /**
     * Establece el valor del atributo "defensaS" del Pokémon.
     *
     * @param defensaS El nuevo valor del atributo "defensaS".
     */
    public void setDefensaS(String defensaS) {
        this.defensaS = defensaS;
    }

    /**
     * Obtiene el valor del atributo "velocidad" del Pokémon.
     *
     * @return El valor del atributo "velocidad".
     */
    public String getVelocidad() {
        return velocidad;
    }

    /**
     * Establece el valor del atributo "velocidad" del Pokémon.
     *
     * @param velocidad El nuevo valor del atributo "velocidad".
     */
    public void setVelocidad(String velocidad) {
        this.velocidad = velocidad;
    }

    /**
     * Obtiene los movimientos del Pokémon.
     *
     * @return Los movimientos del Pokémon.
     */
    public String getMovimientos() {
        return movimientos;
    }


    /**
     * Establece los movimientos del Pokémon.
     *
     * @param movimientos Los movimientos del Pokémon.
     */
    public void setMovimientos(String movimientos) {
        this.movimientos = movimientos;
    }

    /**
     * Obtiene los niveles del Pokémon.
     *
     * @return Los niveles del Pokémon.
     */
    public String getNiveles() {
        return niveles;
    }

    /**
     * Establece los niveles del Pokémon.
     *
     * @param niveles Los niveles del Pokémon.
     */
    public void setNiveles(String niveles) {
        this.niveles = niveles;
    }

    /**
     * Obtiene el nivel de evolución del Pokémon.
     *
     * @return El nivel de evolución del Pokémon.
     */
    public String getNivel_evolucion() {
        return nivel_evolucion;
    }

    /**
     * Calcula y devuelve el total de estadísticas del Pokémon.
     *
     * @return El total de estadísticas del Pokémon.
     */
    public int statsTotales() {
        int output = 0;

        int hp = Integer.parseInt(getHp());
        int ataque = Integer.parseInt(getAtaque());
        int defensa = Integer.parseInt(getDefensa());
        int ataqueS = Integer.parseInt(getAtaqueS());
        int defensaS = Integer.parseInt(getDefensaS());
        int velocidad = Integer.parseInt(getVelocidad());

        output = hp + ataque + defensa + ataqueS + defensaS + velocidad;

        return output;
    }

    /**
     * Establece el nivel de evolución del Pokémon.
     *
     * @param nivel_evolucion El nivel de evolución del Pokémon.
     */
    public void setNivel_evolucion(String nivel_evolucion) {
        this.nivel_evolucion = nivel_evolucion;
    }

}
