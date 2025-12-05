package ui;

import dao.CategoriaDAO;
import dao.LigaDAO;
import model.Categoria;
import model.Liga;
import util.UiStyle;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Diálogo para crear o editar una categoría.
 */
public class CategoriaFormDialog extends JDialog {

    private final JTextField txtCodigo;
    private final JTextField txtNombre;
    private final JTextField txtEdadMin;
    private final JTextField txtEdadMax;
    private final JTextField txtMaxEspeciales;
    private final JTextField txtPuntosVictoria;
    private final JTextField txtPuntosEmpate;
    private final JTextField txtPuntosDerrota;
    private final JComboBox<Liga> cmbLiga;

    private final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private final LigaDAO ligaDAO = new LigaDAO();

    private Categoria categoriaEdicion;

    public CategoriaFormDialog(Frame owner, Categoria categoriaEdicion) {
        super(owner, true);
        this.categoriaEdicion = categoriaEdicion;

        setTitle(categoriaEdicion == null ? "Crear categoría" : "Editar categoría");
        setSize(650, 450);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JPanel campos = new JPanel(new GridBagLayout());
        campos.setBackground(UiStyle.BEIGE_SUAVE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtEdadMin = new JTextField();
        txtEdadMax = new JTextField();
        txtMaxEspeciales = new JTextField();
        txtPuntosVictoria = new JTextField();
        txtPuntosEmpate = new JTextField();
        txtPuntosDerrota = new JTextField();
        cmbLiga = new JComboBox<>();

        cargarLigasEnCombo();

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1;
        campos.add(txtCodigo, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        campos.add(txtNombre, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Edad mínima:"), gbc);
        gbc.gridx = 1;
        campos.add(txtEdadMin, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Edad máxima:"), gbc);
        gbc.gridx = 1;
        campos.add(txtEdadMax, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Máx. especiales:"), gbc);
        gbc.gridx = 1;
        campos.add(txtMaxEspeciales, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Puntos victoria:"), gbc);
        gbc.gridx = 1;
        campos.add(txtPuntosVictoria, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Puntos empate:"), gbc);
        gbc.gridx = 1;
        campos.add(txtPuntosEmpate, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Puntos derrota:"), gbc);
        gbc.gridx = 1;
        campos.add(txtPuntosDerrota, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila;
        campos.add(new JLabel("Liga:"), gbc);
        gbc.gridx = 1;
        campos.add(cmbLiga, gbc);

        add(campos, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setBackground(UiStyle.BEIGE_SUAVE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(180, 50, 50));
        btnCancelar.setForeground(UiStyle.BLANCO);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(40, 140, 40));
        btnGuardar.setForeground(UiStyle.BLANCO);

        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarCategoria());

        botones.add(btnCancelar);
        botones.add(btnGuardar);

        add(botones, BorderLayout.SOUTH);

        if (categoriaEdicion != null) {
            cargarDatosEnFormulario();
        } else {
            // código sugerido automático, por ejemplo "01", "02", "03"
            int siguiente = categoriaDAO.obtenerSiguienteCodigoNumerico();
            txtCodigo.setText(String.format("%02d", siguiente));
        }
    }
    private void cargarLigasEnCombo() {
        List<Liga> ligas = ligaDAO.listarTodas();
        DefaultComboBoxModel<Liga> model = new DefaultComboBoxModel<>();
        for (Liga l : ligas) {
            model.addElement(l);
        }
        cmbLiga.setModel(model);
    }

    private void cargarDatosEnFormulario() {
        txtCodigo.setText(categoriaEdicion.getCodigoCategoria());
        txtNombre.setText(categoriaEdicion.getNombre());
        txtEdadMin.setText(String.valueOf(categoriaEdicion.getEdadMin()));
        txtEdadMax.setText(String.valueOf(categoriaEdicion.getEdadMax()));
        txtMaxEspeciales.setText(String.valueOf(categoriaEdicion.getMaxEspeciales()));
        txtPuntosVictoria.setText(String.valueOf(categoriaEdicion.getPuntosVictoria()));
        txtPuntosEmpate.setText(String.valueOf(categoriaEdicion.getPuntosEmpate()));
        txtPuntosDerrota.setText(String.valueOf(categoriaEdicion.getPuntosDerrota()));

        for (int i = 0; i < cmbLiga.getItemCount(); i++) {
            Liga l = cmbLiga.getItemAt(i);
            if (l.getIdLiga() == categoriaEdicion.getIdLiga()) {
                cmbLiga.setSelectedIndex(i);
                break;
            }
        }
    }

    private void guardarCategoria() {
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            int edadMin = Integer.parseInt(txtEdadMin.getText().trim());
            int edadMax = Integer.parseInt(txtEdadMax.getText().trim());
            int maxEsp = Integer.parseInt(txtMaxEspeciales.getText().trim());
            int ptsVic = Integer.parseInt(txtPuntosVictoria.getText().trim());
            int ptsEmp = Integer.parseInt(txtPuntosEmpate.getText().trim());
            int ptsDer = Integer.parseInt(txtPuntosDerrota.getText().trim());
            Liga ligaSel = (Liga) cmbLiga.getSelectedItem();

            // si el usuario dejó el código vacío, generamos uno automático
            if (codigo.isEmpty()) {
                int siguiente = categoriaDAO.obtenerSiguienteCodigoNumerico();
                codigo = String.format("%02d", siguiente);
            }

            boolean ok;
            if (categoriaEdicion == null) {
                Categoria nueva = new Categoria(
                        codigo,
                        nombre,
                        edadMin,
                        edadMax,
                        maxEsp,
                        ptsVic,
                        ptsEmp,
                        ptsDer,
                        ligaSel.getIdLiga()
                );
                ok = categoriaDAO.insertar(nueva);
            } else {
                categoriaEdicion.setCodigoCategoria(codigo);
                categoriaEdicion.setNombre(nombre);
                categoriaEdicion.setEdadMin(edadMin);
                categoriaEdicion.setEdadMax(edadMax);
                categoriaEdicion.setMaxEspeciales(maxEsp);
                categoriaEdicion.setPuntosVictoria(ptsVic);
                categoriaEdicion.setPuntosEmpate(ptsEmp);
                categoriaEdicion.setPuntosDerrota(ptsDer);
                categoriaEdicion.setIdLiga(ligaSel.getIdLiga());
                ok = categoriaDAO.actualizar(categoriaEdicion);
            }

            if (ok) {
                JOptionPane.showMessageDialog(this, "Categoría guardada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo guardar la categoría.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Campos numéricos inválidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }
}
