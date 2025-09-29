package com.example.pokedex.ClasesDB;

import androidx.annotation.NonNull;

public class Equipo {
    private final Pokemon pokemon;
    private final Objeto objeto;

    /**
     * Representa un equipo formado por un Pokémon y un objeto.
     *
     * @param pokemon El Pokémon del equipo.
     * @param objeto  El objeto del equipo.
     */
    public Equipo(Pokemon pokemon, Objeto objeto) {
        this.pokemon = pokemon;
        this.objeto = objeto;
    }

    /**
     * Obtiene el Pokémon del equipo.
     *
     * @return El Pokémon del equipo.
     */
    public Pokemon getPokemon() {
        return pokemon;
    }

    /**
     * Obtiene el objeto del equipo.
     *
     * @return El objeto del equipo.
     */
    public Objeto getObjeto() {
        return objeto;
    }

    /**
     * Obtiene el nombre del Pokémon del equipo.
     *
     * @return El nombre del Pokémon del equipo.
     */
    public String getNombrePokemon() {
        return pokemon.getNombre();
    }

    /**
     * Devuelve una representación en cadena del equipo.
     *
     * @return Una cadena que contiene el nombre del Pokémon y el ID del objeto.
     */
    @NonNull
    public String toString() {
        return this.pokemon.getNombre() + ", " + this.objeto.getID();
    }
}


