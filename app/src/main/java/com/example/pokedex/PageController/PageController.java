package com.example.pokedex.PageController;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.pokedex.Fragmentos.Detalles;
import com.example.pokedex.Fragmentos.Evolucion;
import com.example.pokedex.Fragmentos.Movimientos;
import com.example.pokedex.Fragmentos.Stats;

// Clase que controla los fragmentos en un ViewPager
public class PageController extends FragmentStateAdapter {
    private static final int NUM_TABS = 4; // Número total de fragmentos

    // Constructor de la clase
    public PageController(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    // Método para crear el fragmento correspondiente según la posición
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new Detalles(); // Fragmento para detalles del Pokémon
            case 1:
                return new Stats(); // Fragmento para estadísticas del Pokémon
            case 2:
                return new Evolucion(); // Fragmento para evolución del Pokémon
            case 3:
                return new Movimientos(); // Fragmento para movimientos del Pokémon
            default:
                throw new IllegalArgumentException("Invalid position: " + position);
        }
    }

    // Método para obtener el número total de fragmentos
    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}
