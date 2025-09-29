package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.example.pokedex.R;

/**
 * Actividad que muestra las preguntas frecuentes (FAQ) de la aplicación.
 */
public class Faq extends AppCompatActivity {

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Los datos de la instancia guardada, si los hay.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faq); // Establece el diseño de la actividad
    }
}
