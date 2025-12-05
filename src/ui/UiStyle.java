package util;

import java.awt.*;

/**
 * Paleta de colores y estilos reutilizables en la interfaz gráfica.
 * Colores nombrados según su aspecto real.
 */
public class UiStyle {

    // Colores principales
    public static final Color AZUL_MARINO = new Color(0, 76, 112);
    public static final Color AZUL_MARINO_OSCURO = new Color(0, 60, 90);
    public static final Color BEIGE_SUAVE = new Color(238, 236, 230);
    public static final Color BLANCO = Color.WHITE;
    public static final Color GRIS_OBSCURO = new Color(30, 30, 30);

    // Fuentes
    public static Font fontTitle() {
        return new Font("Segoe UI", Font.BOLD, 20);
    }

    public static Font fontSubtitle() {
        return new Font("Segoe UI", Font.PLAIN, 16);
    }

    public static Font fontButton() {
        return new Font("Segoe UI", Font.BOLD, 14);
    }

    public static Font fontNormal() {
        return new Font("Segoe UI", Font.PLAIN, 13);
    }
}
