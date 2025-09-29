package com.example.pokedex.Fragmentos;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

// Fragmento para mostrar las estadísticas de un Pokémon
public class Stats extends Fragment {

    // Variables de la clase
    ProgressBar hp;
    ProgressBar atk;
    ProgressBar def;
    ProgressBar atks;
    ProgressBar defs;
    ProgressBar vel;
    TextView total;
    TextView valor;
    TextView hpNumero;
    TextView atkNumero;
    TextView defNumero;
    TextView atksNumero;
    TextView defsNumero;
    TextView velNumero;
    Database db;
    Context context;

    // ID del Pokémon
    int id = Utilidades_Database.getIdPokemon();

    // Constructor vacío
    public Stats() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflar el layout del fragmento
        View view = inflater.inflate(R.layout.fragment_stats, container, false);
        context = getActivity();
        db = new Database(context);
        Pokemon pokemon = db.obtenerPokemonPorId(id);

        // Inicializar las variables de la vista
        hp = view.findViewById(R.id.progressBarHP);
        atk = view.findViewById(R.id.progressBarATK);
        def = view.findViewById(R.id.progressBarDEF);
        atks = view.findViewById(R.id.progressBarATKS);
        defs = view.findViewById(R.id.progressBarDEFS);
        vel = view.findViewById(R.id.progressBarVEL);
        total = view.findViewById(R.id.textViewTabPkmTotal);
        valor = view.findViewById(R.id.textViewTabPkmTotalRespuesta);
        hpNumero = view.findViewById(R.id.textViewTabPkmHpNumero);
        atkNumero = view.findViewById(R.id.textViewTabPkmAtkNumero);
        defNumero = view.findViewById(R.id.textViewTabPkmDefNumero);
        atksNumero = view.findViewById(R.id.textViewTabPkmAtksNumero);
        defsNumero = view.findViewById(R.id.textViewTabPkmDefsNumero);
        velNumero = view.findViewById(R.id.textViewTabPkmVelNumero);

        // Aplicar los colores y valores de las estadísticas del Pokémon a las ProgressBar
        hp.setProgress(Integer.parseInt(pokemon.getHp()));
        hp.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getHp())), PorterDuff.Mode.SRC_IN);

        atk.setProgress(Integer.parseInt(pokemon.getAtaque()));
        atk.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getAtaque())), PorterDuff.Mode.SRC_IN);

        def.setProgress(Integer.parseInt(pokemon.getDefensa()));
        def.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getDefensa())), PorterDuff.Mode.SRC_IN);

        atks.setProgress(Integer.parseInt(pokemon.getAtaqueS()));
        atks.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getAtaqueS())), PorterDuff.Mode.SRC_IN);

        defs.setProgress(Integer.parseInt(pokemon.getDefensaS()));
        defs.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getDefensaS())), PorterDuff.Mode.SRC_IN);

        vel.setProgress(Integer.parseInt(pokemon.getVelocidad()));
        vel.getProgressDrawable().setColorFilter(getColor(Integer.parseInt(pokemon.getVelocidad())), PorterDuff.Mode.SRC_IN);

        // Asignar valores a los TextView
        valor.setText(String.valueOf(pokemon.statsTotales()));
        hpNumero.setText(pokemon.getHp());
        atkNumero.setText(pokemon.getAtaque());
        defNumero.setText(pokemon.getDefensa());
        atksNumero.setText(pokemon.getAtaqueS());
        defsNumero.setText(pokemon.getDefensaS());
        velNumero.setText(pokemon.getVelocidad());

        return view;
    }

    // Método que asigna el color según los valores de cada estadística
    private int getColor(int statValue) {
        if (statValue >= 1 && statValue <= 50) {
            return Color.RED; // Rojo
        } else if (statValue >= 51 && statValue <= 89) {
            return Color.argb(255, 255, 204, 0); // Amarillo más oscuro
        } else if (statValue >= 90 && statValue <= 119) {
            return Color.argb(255, 124, 252, 0); // Verde claro
        } else if (statValue >= 120 && statValue <= 149) {
            return Color.argb(255, 60, 179, 113); // Verde oscuro
        } else {
            return Color.argb(255, 135, 206, 235); // Azul claro
        }
    }
}
