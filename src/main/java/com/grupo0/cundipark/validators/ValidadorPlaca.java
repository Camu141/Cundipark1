package com.grupo0.cundipark.validators;

public class ValidadorPlaca {
    
    public static boolean esValida(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return false;
        }
        // Formato: 3 letras, opcional guion, y 3 caracteres (soporta ABC-123 y ABC-12D de motos)
        return placa.toUpperCase().matches("^[A-Z]{3}[-]?\\d{2}[A-Z0-9]$");
    }

    public static String formatear(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }
        String limpia = placa.replaceAll("-", "").toUpperCase().trim();
        if (limpia.length() != 6) {
            throw new IllegalArgumentException("La placa debe tener exactamente 6 caracteres.");
        }
        if (!limpia.matches("^[A-Z]{3}\\d{2}[A-Z0-9]$")) {
            throw new IllegalArgumentException("Formato inválido. Use 3 letras y 3 caracteres (Ej: ABC-123 o ABC-12D).");
        }
        return limpia.substring(0, 3) + "-" + limpia.substring(3);
    }
}
