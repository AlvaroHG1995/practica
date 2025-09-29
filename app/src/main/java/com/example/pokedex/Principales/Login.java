package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.pokedex.database.Utilidades.PasswordHasher;
import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.Utilidades_Database;

/**
 * Clase que representa la actividad de inicio de sesión en la aplicación.
 */
public class Login extends AppCompatActivity {

    /** Instancia de la base de datos utilizada para la autenticación. */
    Database db;

    /** Campo de texto para ingresar el nombre de usuario. */
    private EditText editTextUsername;

    /** Campo de texto para ingresar la contraseña del usuario. */
    private EditText editTextPassword;

    /** Casilla de verificación para recordar la sesión del usuario. */
    private CheckBox checkBoxSesion;

    /** Objeto para acceder a las preferencias compartidas de la aplicación. */
    private SharedPreferences sharedPreferences;

    /**
     * Método llamado cuando la actividad es creada.
     * @param savedInstanceState Instancia previamente guardada del estado de la actividad, si existe.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        db = new Database(this);

        // Asociar variables.
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        checkBoxSesion = findViewById(R.id.checkBoxLogin);

        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lógica para iniciar sesión
                String username = editTextUsername.getText().toString().trim();
                String password = editTextPassword.getText().toString();

                if (validarCampos(username, password)) {
                    if (autenticarUsuario(username, password)) {
                        if (checkBoxSesion.isChecked()) {
                            sharedPreferences = getSharedPreferences("checkActivado", MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("usuarioLogin", username);
                            editor.apply();
                        }
                        Toast.makeText(Login.this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(Login.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(Login.this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lógica para registrarse
                String username = editTextUsername.getText().toString();
                String password = editTextPassword.getText().toString();

                if (validarCampos(username, password)) {
                    if (registrarUsuario(username, password)) {
                        // Iniciar nueva actividad o realizar acciones después del registro
                        Toast.makeText(Login.this, "Registro exitoso", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Login.this, "Error al registrar", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(Login.this, "Mínimo 6 caracteres alfanúmeros (no permitido acentos ni especiales)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private boolean validarCampos(String username, String password) {
        // Verificar si el nombre de usuario y la contraseña no están vacíos
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            return false;
        }

        // Verificar la longitud del nombre de usuario y la contraseña
        if (username.length() < 6 || username.length() > 20 || password.length() < 6 || password.length() > 20) {
            Toast.makeText(this, "La longitud de los campos no es correcta (mínimo 6)", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Verificar si el nombre de usuario y la contraseña contienen caracteres no permitidos
        if (!username.matches("^[a-zA-Z0-9]+$") || !password.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }

        // Si todas las condiciones se cumplen, retornar true
        return true;
    }
    private boolean autenticarUsuario(String username, String password) {
        // Lógica para autenticar el usuario (usando tu DBHelper)
        // Retorna true si el usuario y la contraseña son válidos
        // De lo contrario, retorna false
        String hashedPassword = db.getHashedPassword(username);
        if (db.usuarioExiste(username) && (hashedPassword != null && PasswordHasher.checkPassword(password, hashedPassword))) {
            setResult(RESULT_OK);
            Utilidades_Database.setLogin(true);
            Utilidades_Database.setUser(username);
            return true;
        }
        return false;
    }

    private boolean registrarUsuario(String username, String password) {
        // Lógica para registrar el usuario (usando tu DBHelper)
        // Retorna true si el registro es exitoso
        if (db.usuarioExiste(username)) {
            // Si el usuario ya existe, no se puede registrar de nuevo
            Toast.makeText(this, "El usuario que intenta registrar ya existe.", Toast.LENGTH_SHORT).show();
            return false;
        }
        // El usuario no existe, proceder con el registro
        password = PasswordHasher.hashPassword(password);
        long idEquipo = db.registrarUsuario(username, password);
        if (idEquipo != -1) {
            // Registro exitoso, ingresar Pokémon en el equipo
            for (int i = 1; i < 7; i++) {
                db.ingresarPokemonColumna((int) idEquipo, "Pokemon_" + i, "VACIO");
                db.ingresarObjetoColumna((int) idEquipo, "Objeto_Pokemon_" + i, 1);
            }
            return true;
        } else {
            // Hubo un error al registrar el usuario
            return false;
        }
    }
}