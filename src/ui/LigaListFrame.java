package ui;

import dao.LigaDAO;
import model.Liga;
import util.UiStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LigaListFrame extends JFrame {

    private final JFrame ventanaAnterior;
    private final JTable tabla = new JTable();
    private final LigaDAO ligaDAO = new LigaDAO();

    public LigaListFrame(JFrame ventanaAnterior) {
        this.ventanaAnterior = ventanaAnterior;

        setTitle("SportCore - Ligas");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearBarraSuperior();
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        crearPanelInferior();

        cargarLigas();
    }

    private void crearBarraSuperior() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UiStyle.AZUL_MARINO);
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        JButton btnBack = new JButton("←");
        btnBack.setBackground(UiStyle.AZUL_MARINO_OSCURO);
        btnBack.setForeground(UiStyle.BLANCO);
        btnBack.addActionListener(e -> {
            ventanaAnterior.setVisible(true);
            dispose();
        });

        JLabel lblTitulo = new JLabel("Ver ligas", SwingConstants.CENTER);
        lblTitulo.setFont(UiStyle.fontTitle());
        lblTitulo.setForeground(UiStyle.BLANCO);

        JLabel lblUser = new JLabel("👤");
        lblUser.setForeground(UiStyle.BLANCO);

        topBar.add(btnBack, BorderLayout.WEST);
        topBar.add(lblTitulo, BorderLayout.CENTER);
        topBar.add(lblUser, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
    }

    private void crearPanelInferior() {
        JPanel bottom = new JPanel();

        JButton btnRefrescar = new JButton("Refrescar");
        JButton btnNuevo = new JButton("Nueva liga");
        JButton btnEditar = new JButton("Editar selección");
        JButton btnEliminar = new JButton("Eliminar selección");

        btnRefrescar.addActionListener(e -> cargarLigas());

        btnNuevo.addActionListener(e -> {
            new LigaFormDialog(this, null).setVisible(true);
            cargarLigas();
        });

        btnEditar.addActionListener(e -> editarSeleccion());
        btnEliminar.addActionListener(e -> eliminarSeleccion());

        bottom.add(btnRefrescar);
        bottom.add(btnNuevo);
        bottom.add(btnEditar);
        bottom.add(btnEliminar);

        add(bottom, BorderLayout.SOUTH);
    }

    private void cargarLigas() {
        List<Liga> ligas = ligaDAO.listarTodas();

        String[] columnas = {"ID", "Código", "Nombre", "Descripción", "Fecha creación", "Estado"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Liga l : ligas) {
            model.addRow(new Object[]{
                    l.getIdLiga(),
                    l.getCodigoLiga(),
                    l.getNombre(),
                    l.getDescripcion(),
                    l.getFechaCreacion(),
                    l.getEstado()
            });
        }

        tabla.setModel(model);
    }

    private void editarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una liga primero.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        Liga liga = ligaDAO.buscarPorId(id);
        if (liga != null) {
            new LigaFormDialog(this, liga).setVisible(true);
            cargarLigas();
        }
    }

    private void eliminarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una liga primero.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);

        int resp = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar la liga seleccionada?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            boolean ok = ligaDAO.eliminar(id);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Liga eliminada.");
                cargarLigas();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar la liga.");
            }
        }
    }
}
