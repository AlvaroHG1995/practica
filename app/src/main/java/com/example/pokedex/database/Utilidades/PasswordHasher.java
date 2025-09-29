package com.example.pokedex.database.Utilidades;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Clase utilitaria para el hash y verificación de contraseñas.
 */
public class PasswordHasher {

    /**
     * Método para hashear una contraseña utilizando el algoritmo SHA-256.
     *
     * @param password Contraseña a ser hasheada.
     * @return El hash de la contraseña en formato hexadecimal.
     */
    public static String hashPassword(String password) {
        try {
            // Crear una instancia de MessageDigest para SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Aplicar el algoritmo de hash a la contraseña
            byte[] hash = digest.digest(password.getBytes());

            // Convertir el hash a formato hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString(); // Devolver el hash en formato hexadecimal
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método para verificar si una contraseña ingresada coincide con la contraseña hasheada almacenada.
     *
     * @param password       Contraseña ingresada.
     * @param hashedPassword Contraseña hasheada almacenada.
     * @return true si la contraseña ingresada coincide con la contraseña hasheada almacenada, false de lo contrario.
     */
    public static boolean checkPassword(String password, String hashedPassword) {
        // Hash la contraseña sin hashear para compararla con la contraseña hasheada almacenada
        String hashedInputPassword = hashPassword(password);
        // Compara la contraseña hasheada ingresada con la contraseña hasheada almacenada
        return hashedInputPassword.equals(hashedPassword);
    }
}
