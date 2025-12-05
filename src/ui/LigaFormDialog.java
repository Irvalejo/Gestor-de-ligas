package ui;

import dao.LigaDAO;
import model.Liga;
import util.UiStyle;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class LigaFormDialog extends JDialog {

    private final JTextField txtCodigo;
    private final JTextField txtNombre;
    private final JTextField txtDescripcion;
    private final JTextField txtFechaCreacion;
    private final JComboBox<String> cmbEstado;

    private final LigaDAO ligaDAO = new LigaDAO();
    private Liga ligaEdicion;

    public LigaFormDialog(Frame owner, Liga ligaEdicion) {
        super(owner, true);
        this.ligaEdicion = ligaEdicion;

        setTitle(ligaEdicion == null ? "Crear liga" : "Editar liga");
        setSize(600, 400);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        JPanel campos = new JPanel(new GridBagLayout());
        campos.setBackground(UiStyle.BEIGE_SUAVE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtDescripcion = new JTextField();
        txtFechaCreacion = new JTextField();
        txtFechaCreacion.setEditable(false); // <- no editable
        cmbEstado = new JComboBox<>(new String[]{"ACTIVA", "INACTIVA"});

        int fila = 0;
        gbc.gridx=0; gbc.gridy=fila; campos.add(new JLabel("Código liga:"), gbc);
        gbc.gridx=1; campos.add(txtCodigo, gbc);

        fila++;
        gbc.gridx=0; gbc.gridy=fila; campos.add(new JLabel("Nombre:"), gbc);
        gbc.gridx=1; campos.add(txtNombre, gbc);

        fila++;
        gbc.gridx=0; gbc.gridy=fila; campos.add(new JLabel("Descripción:"), gbc);
        gbc.gridx=1; campos.add(txtDescripcion, gbc);

        fila++;
        gbc.gridx=0; gbc.gridy=fila; campos.add(new JLabel("Fecha creación:"), gbc);
        gbc.gridx=1; campos.add(txtFechaCreacion, gbc);

        fila++;
        gbc.gridx=0; gbc.gridy=fila; campos.add(new JLabel("Estado:"), gbc);
        gbc.gridx=1; campos.add(cmbEstado, gbc);

        add(campos, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setBackground(UiStyle.BEIGE_SUAVE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(180,50,50));
        btnCancelar.setForeground(UiStyle.BLANCO);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(40,140,40));
        btnGuardar.setForeground(UiStyle.BLANCO);

        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarLiga());

        botones.add(btnCancelar);
        botones.add(btnGuardar);

        add(botones, BorderLayout.SOUTH);

        if (ligaEdicion != null) {
            cargarDatos();
        } else {
            // Nueva liga: fecha actual automática
            txtFechaCreacion.setText(LocalDate.now().toString());
            // Código sugerido automático (el usuario lo puede cambiar si quiere)
            int siguiente = ligaDAO.obtenerSiguienteCodigo();
            txtCodigo.setText(String.valueOf(siguiente));
        }
    }

    private void cargarDatos() {
        txtCodigo.setText(String.valueOf(ligaEdicion.getCodigoLiga()));
        txtNombre.setText(ligaEdicion.getNombre());
        txtDescripcion.setText(ligaEdicion.getDescripcion());
        txtFechaCreacion.setText(ligaEdicion.getFechaCreacion());
        cmbEstado.setSelectedItem(ligaEdicion.getEstado());
    }

    private void guardarLiga() {
        try {
            String codigoTxt = txtCodigo.getText().trim();
            if (codigoTxt.isEmpty()) {
                // si está vacío, generamos uno
                codigoTxt = String.valueOf(ligaDAO.obtenerSiguienteCodigo());
            }

            int codigo = Integer.parseInt(codigoTxt);
            String nombre = txtNombre.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            String fecha = txtFechaCreacion.getText().trim();
            String estado = (String) cmbEstado.getSelectedItem();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean ok;
            if (ligaEdicion == null) {
                Liga nueva = new Liga(codigo, nombre, descripcion, null, fecha, estado);
                ok = ligaDAO.insertar(nueva);
            } else {
                ligaEdicion.setCodigoLiga(codigo);
                ligaEdicion.setNombre(nombre);
                ligaEdicion.setDescripcion(descripcion);
                ligaEdicion.setFechaCreacion(fecha); // normalmente no se cambia, pero se respeta
                ligaEdicion.setEstado(estado);
                ok = ligaDAO.actualizar(ligaEdicion);
            }

            if (ok) {
                JOptionPane.showMessageDialog(this, "Liga guardada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo guardar la liga.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El código debe ser un número entero.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }
}
