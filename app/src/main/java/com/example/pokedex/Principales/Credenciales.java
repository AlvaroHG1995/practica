package com.example.pokedex.Principales;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pokedex.R;
import com.example.pokedex.database.Utilidades.Database;
import com.example.pokedex.database.Utilidades.PasswordHasher;
import com.example.pokedex.database.Utilidades.Utilidades_Database;
/**
 * Esta clase representa la actividad para la gestión de credenciales de usuario, incluyendo el nombre de usuario,
 * contraseña y nombre del equipo. Permite al usuario actualizar sus credenciales si no es el SuperUsuario.
 * Extiende AppCompatActivity y proporciona una interfaz de usuario para interactuar con las credenciales.
 */
public class Credenciales extends AppCompatActivity {
    TextView nombreUsuario;
    TextView password;
    TextView nombreEquipo;
    EditText updateNombreUsuario;
    EditText updatePassword;
    EditText updateNombreEquipo;
    SharedPreferences sharedPreferences;
    Database db;
    Button confirmar;

    /**
     * Método llamado al crear la actividad. Configura la interfaz de usuario y define el comportamiento
     * de los elementos de la actividad.
     * @param savedInstanceState El estado previamente guardado de la actividad, si está disponible.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credenciales);
        db = new Database(this);

        sharedPreferences = getSharedPreferences("checkActivado", MODE_PRIVATE);

        // Asociamos variables
        nombreUsuario = findViewById(R.id.textViewCredencialesNombreUsuario);
        password = findViewById(R.id.textViewCredencialesPassword);
        nombreEquipo = findViewById(R.id.textViewCredencialesNombreEquipo);

        updateNombreUsuario = findViewById(R.id.editTextCredencialesNombreUsuario);
        updatePassword = findViewById(R.id.editTextCredencialesPassword);
        updateNombreEquipo = findViewById(R.id.editTextCredencialesNombreEquipo);
        confirmar = findViewById(R.id.buttonCredencialesConfirmar);

        // Si el id = 1 significa que el usuario conectado es el SuperUsuario el cual no podremos modificar su nombre ni contraseña.
        if (db.getUsuarioId(Utilidades_Database.getUser()) == 1) {
            updateNombreUsuario.setEnabled(false);
            updatePassword.setEnabled(false);
        }
        confirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarCredenciales();
            }
        });


    }
    /**
     * Método utilizado para actualizar las credenciales del usuario.
     * Se llama cuando se hace clic en el botón de confirmar.
     */
    private void actualizarCredenciales() {
        String nuevoNombreUsuario = updateNombreUsuario.getText().toString();
        String nuevaPassword = updatePassword.getText().toString();
        String nuevoNombreEquipo = updateNombreEquipo.getText().toString();
        String output = "";

        // Verificar que al menos un campo no esté vacío
        if (TextUtils.isEmpty(nuevoNombreUsuario) && TextUtils.isEmpty(nuevaPassword) && TextUtils.isEmpty(nuevoNombreEquipo)) {
            Toast.makeText(this, "Debe ingresar al menos un campo para actualizar.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Verificar y actualizar el nombre de usuario si es necesario
        if (!TextUtils.isEmpty(nuevoNombreUsuario)) {
            if (validarCampo(nuevoNombreUsuario)) {
                // Verificar si el nuevo nombre de usuario ya existe en la base de datos (debe ser único)
                if (db.usuarioExiste(nuevoNombreUsuario)) {
                    Toast.makeText(this, "El nuevo nombre de usuario ya existe.", Toast.LENGTH_SHORT).show();
                    return;
                } else {
                    // Actualizar el nombre de usuario en la base de datos
                    db.actualizarNombreUsuario(Utilidades_Database.getUser(), nuevoNombreUsuario);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("usuarioSesion", nuevoNombreUsuario);
                    editor.apply();
                    output += "Nombre de usuario actualizado correctamente.\n";
                }
            } else {
                Toast.makeText(this, "El nombre de usuario debe tener entre 6 y 20 caracteres alfanuméricos.", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // verificar la contraseña
        if (!TextUtils.isEmpty(nuevaPassword)) {
            if (validarCampo(nuevaPassword)) {
                // Actualizar la contraseña en la base de datos
                nuevaPassword = PasswordHasher.hashPassword(nuevaPassword);
                db.actualizarPassword(Utilidades_Database.getUser(), nuevaPassword);
                output += "La contraseña se ha actualizado correctamente.\n";

            } else {
                Toast.makeText(this, "La contraseña debe tener entre 6 y 20 caracteres alfanuméricos.", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Verificar y actualizar el nombre del equipo si es necesario
        if (!TextUtils.isEmpty(nuevoNombreEquipo)) {
            if (validarEquipo(nuevoNombreEquipo)) {
                // Actualizar el nombre del equipo en la base de datos
                db.actualizarNombreEquipo(db.getIdEquipo(Utilidades_Database.getUser()), nuevoNombreEquipo);
                output += "El nombre del equipo se ha actualizado correctamente\n";
            } else {
                Toast.makeText(this, "El nombre del equipo debe tener entre 6 y 20 caracteres alfanuméricos.", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        Toast.makeText(this, output,Toast.LENGTH_SHORT).show();
        updateNombreUsuario.setText("");
        updatePassword.setText("");
        updateNombreEquipo.setText("");
        Intent resultIntent = new Intent();
        String usuarioSesion = sharedPreferences.getString("usuarioSesion", "");
        Log.d("usuarioSesion", usuarioSesion);
        try {
            resultIntent.putExtra("nuevoNombreUsuario", usuarioSesion);
            setResult(RESULT_OK, resultIntent);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    /**
     * Método utilizado para validar el nombre del equipo.
     * @param string El nombre del equipo a validar.
     * @return true si el nombre del equipo es válido, false si no lo es.
     */
    private boolean validarEquipo(String string) {
        // Verificar si no está vacío.
        if (TextUtils.isEmpty(string)) {
            return false;
        }

        // Verificar la longitud del string
        if (string.length() < 6 || string.length() > 20) {
            return false;
        }

        // Verificar si el string permite letras, números y espacios en blanco entre palabras
        if (!string.matches("^[a-zA-Z0-9]+(\\s[a-zA-Z0-9]+)*$")) {
            return false;
        }

        // Si todas las condiciones se cumplen, retornar true
        return true;
    }

    /**
     * Método utilizado para validar un campo de texto genérico.
     * @param string El texto a validar.
     * @return true si el texto es válido, false si no lo es.
     */
    private boolean validarCampo(String string) {
        // Verificar si no está vacío.
        if (TextUtils.isEmpty(string)) {
            return false;
        }

        // Verificar la longitud del string
        if (string.length() < 6 || string.length() > 20) {
            return false;
        }
        // Verificar si el string permite letras, números
        if (!string.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }
        return true;
    }
}