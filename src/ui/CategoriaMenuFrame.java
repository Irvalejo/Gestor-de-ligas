package ui;

import util.UiStyle;

import javax.swing.*;
import java.awt.*;

/**
 * Menú de opciones relacionadas con la gestión de categorías.
 */
public class CategoriaMenuFrame extends JFrame {

    private final JFrame ventanaAnterior;

    public CategoriaMenuFrame(JFrame ventanaAnterior) {
        this.ventanaAnterior = ventanaAnterior;

        setTitle("SportCore - Categorías");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearBarraSuperior();
        crearPanelCentral();
    }

    private void crearBarraSuperior() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UiStyle.AZUL_MARINO);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        JButton btnBack = new JButton("←");
        btnBack.setBackground(UiStyle.AZUL_MARINO_OSCURO);
        btnBack.setForeground(UiStyle.BLANCO);
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(e -> {
            ventanaAnterior.setVisible(true);
            dispose();
        });

        JLabel lblTitulo = new JLabel("Categorías");
        lblTitulo.setForeground(UiStyle.BLANCO);
        lblTitulo.setFont(UiStyle.fontTitle());
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblUser = new JLabel("👤");
        lblUser.setForeground(UiStyle.BLANCO);

        topBar.add(btnBack, BorderLayout.WEST);
        topBar.add(lblTitulo, BorderLayout.CENTER);
        topBar.add(lblUser, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
    }

    private void crearPanelCentral() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(UiStyle.BEIGE_SUAVE);

        JPanel grid = new JPanel(new GridLayout(2, 3, 16, 16));
        grid.setOpaque(false);

        JButton btnCrear = crearBotonAccion("Crear");
        JButton btnEditar = crearBotonAccion("Editar");
        JButton btnVer = crearBotonAccion("Ver");
        JButton btnEstadisticas = crearBotonAccion("Estadísticas");
        JButton btnReglas = crearBotonAccion("Reglas");
        JButton btnHistorial = crearBotonAccion("Historial");

        grid.add(btnCrear);
        grid.add(btnEditar);
        grid.add(btnVer);
        grid.add(btnEstadisticas);
        grid.add(btnReglas);
        grid.add(btnHistorial);

        btnCrear.addActionListener(e -> new CategoriaFormDialog(this, null).setVisible(true));

        btnVer.addActionListener(e -> {
            CategoriaListFrame clf = new CategoriaListFrame(this);
            clf.setVisible(true);
            this.setVisible(false);
        });

        btnEditar.addActionListener(e -> {
            CategoriaListFrame clf = new CategoriaListFrame(this);
            clf.setVisible(true);
            this.setVisible(false);
        });

        panel.add(grid);
        add(panel, BorderLayout.CENTER);
    }

    private JButton crearBotonAccion(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(UiStyle.AZUL_MARINO);
        btn.setForeground(UiStyle.BLANCO);
        btn.setFont(UiStyle.fontButton());
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        return btn;
    }
}
