package com.example.pokedex.Tabs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pokedex.Adapters.AdapterCardView;
import com.example.pokedex.ClasesDB.Pokemon;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;
import java.util.ArrayList;

public class equipoTab extends AppCompatActivity {

    private int id;
    private Database db;
    private Pokemon pokemon;
    private ImageView imagenPKM;
    private ImageView tipo1;
    private ImageView tipo2;
    private String resourceName;
    private String nombreTipo1;
    private String nombreTipo2;
    private RecyclerView recyclerView;
    private AdapterCardView adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_equipo_tab);

        db = new Database(this);

        Intent intent = getIntent();
        id = intent.getIntExtra("ID", 0);
        Utilidades_Database.setIdPokemon(id);
        String usuarioSesion = Utilidades_Database.getUser();

        pokemon = db.obtenerPokemonPorId(id);

        imagenPKM = findViewById(R.id.imagenEquipoTab);
        tipo1 = findViewById(R.id.imagenEquipoTabTipo1);
        tipo2 = findViewById(R.id.imagenEquipoTabTipo2);

        nombreTipo1 = pokemon.getTipo1().toLowerCase();
        if (pokemon.getTipo2().equals("-")) {
            nombreTipo2 = "neutro";
        } else {
            nombreTipo2 = pokemon.getTipo2().toLowerCase();
        }

        resourceName = "pokemon_";
        int resourceId = getResources().getIdentifier((resourceName + id), "drawable", getPackageName());
        imagenPKM.setImageResource(resourceId);
        tipo1.setImageResource(getResources().getIdentifier((resourceName + nombreTipo1), "drawable", getPackageName()));
        tipo2.setImageResource(getResources().getIdentifier((resourceName + nombreTipo2), "drawable", getPackageName()));

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AdapterCardView(generateCardList());
        recyclerView.setAdapter(adapter);
    }

    private ArrayList<String> generateCardList() {
        ArrayList<String> cardList = new ArrayList<>();
        // Aquí agregas los datos para cada tarjeta, puedes cambiar el tipo de datos según tus necesidades
        cardList.add("Movimiento 1");
        cardList.add("Movimiento 2");
        cardList.add("Movimiento 3");
        cardList.add("Movimiento 4");
        return cardList;
    }
}
