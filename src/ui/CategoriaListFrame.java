package ui;

import dao.CategoriaDAO;
import model.Categoria;
import util.UiStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Ventana para visualizar y gestionar categorías.
 */
public class CategoriaListFrame extends JFrame {

    private final JFrame ventanaAnterior;
    private final JTable tabla = new JTable();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    public CategoriaListFrame(JFrame ventanaAnterior) {
        this.ventanaAnterior = ventanaAnterior;

        setTitle("SportCore - Categorías");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearBarraSuperior();
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        crearPanelInferior();

        cargarCategorias();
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

        JLabel lblTitulo = new JLabel("Ver categorías", SwingConstants.CENTER);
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
        JButton btnNuevo = new JButton("Nueva categoría");
        JButton btnEditar = new JButton("Editar selección");
        JButton btnEliminar = new JButton("Eliminar selección");

        btnRefrescar.addActionListener(e -> cargarCategorias());

        btnNuevo.addActionListener(e -> {
            new CategoriaFormDialog(this, null).setVisible(true);
            cargarCategorias();
        });

        btnEditar.addActionListener(e -> editarSeleccion());
        btnEliminar.addActionListener(e -> eliminarSeleccion());

        bottom.add(btnRefrescar);
        bottom.add(btnNuevo);
        bottom.add(btnEditar);
        bottom.add(btnEliminar);

        add(bottom, BorderLayout.SOUTH);
    }

    private void cargarCategorias() {
        List<Categoria> categorias = categoriaDAO.listarTodas();

        String[] columnas = {
                "ID", "Código", "Nombre",
                "Edad min", "Edad max",
                "Máx. especiales",
                "Pts. victoria", "Pts. empate", "Pts. derrota",
                "ID Liga"
        };

        DefaultTableModel model = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Categoria c : categorias) {
            model.addRow(new Object[]{
                    c.getIdCategoria(),
                    c.getCodigoCategoria(),
                    c.getNombre(),
                    c.getEdadMin(),
                    c.getEdadMax(),
                    c.getMaxEspeciales(),
                    c.getPuntosVictoria(),
                    c.getPuntosEmpate(),
                    c.getPuntosDerrota(),
                    c.getIdLiga()
            });
        }

        tabla.setModel(model);
    }

    private void editarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una categoría primero.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        Categoria c = categoriaDAO.buscarPorId(id);
        if (c != null) {
            new CategoriaFormDialog(this, c).setVisible(true);
            cargarCategorias();
        }
    }

    private void eliminarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una categoría primero.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);

        int resp = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar la categoría seleccionada?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            boolean ok = categoriaDAO.eliminar(id);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Categoría eliminada.");
                cargarCategorias();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar la categoría.");
            }
        }
    }
}
