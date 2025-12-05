package ui;

import util.UiStyle;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal del sistema con el menú de módulos.
 */
public class MainMenuFrame extends JFrame {

    public MainMenuFrame() {
        setTitle("SportCore - Menú principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        crearBarraSuperior();
        crearPanelCentral();
    }

    private void crearBarraSuperior() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UiStyle.AZUL_MARINO);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        JLabel lblTitulo = new JLabel("SPORTCORE");
        lblTitulo.setForeground(UiStyle.BLANCO);
        lblTitulo.setFont(UiStyle.fontTitle());

        JLabel lblUser = new JLabel("👤");
        lblUser.setForeground(UiStyle.BLANCO);
        lblUser.setHorizontalAlignment(SwingConstants.RIGHT);

        topBar.add(lblTitulo, BorderLayout.WEST);
        topBar.add(lblUser, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
    }

    private void crearPanelCentral() {
        JPanel center = new JPanel();
        center.setBackground(UiStyle.BEIGE_SUAVE);
        center.setLayout(new GridBagLayout());

        JPanel grid = new JPanel(new GridLayout(3, 4, 16, 16));
        grid.setOpaque(false);

        grid.add(crearBotonModulo("Jugador"));
        grid.add(crearBotonModulo("Liga"));
        grid.add(crearBotonModulo("Categorías"));
        grid.add(crearBotonModulo("Equipos"));
        grid.add(crearBotonModulo("Manager"));
        grid.add(crearBotonModulo("Campos"));
        grid.add(crearBotonModulo("Árbitros"));
        grid.add(crearBotonModulo("Partidos"));
        grid.add(crearBotonModulo("Jornadas"));
        grid.add(crearBotonModulo("Estadísticas"));
        grid.add(crearBotonModulo("Credencial"));
        grid.add(new JLabel(""));

        for (Component c : grid.getComponents()) {
            if (c instanceof JButton b) {
                if ("Liga".equals(b.getText())) {
                    b.addActionListener(e -> {
                        LigaMenuFrame lm = new LigaMenuFrame(this);
                        lm.setVisible(true);
                        this.setVisible(false);
                    });
                } else if ("Categorías".equals(b.getText())) {
                    b.addActionListener(e -> {
                        CategoriaMenuFrame cm = new CategoriaMenuFrame(this);
                        cm.setVisible(true);
                        this.setVisible(false);
                    });
                }
            }
        }

        center.add(grid);
        add(center, BorderLayout.CENTER);
    }

    private JButton crearBotonModulo(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(UiStyle.AZUL_MARINO);
        btn.setForeground(UiStyle.BLANCO);
        btn.setFont(UiStyle.fontButton());
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        return btn;
    }
}
