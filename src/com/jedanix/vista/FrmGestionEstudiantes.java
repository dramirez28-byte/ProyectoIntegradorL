package com.jedanix.vista;

import com.jedanix.modelo.Estudiante;
import com.jedanix.servicio.GestionAcademicaServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmGestionEstudiantes extends JFrame {
    private final GestionAcademicaServicio servicio = new GestionAcademicaServicio();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre","Correo","Código","Programa"}, 0);
    private JTable table;
    private JTextField txtNombre, txtCorreo, txtCodigo, txtPrograma, txtBuscar;

    public FrmGestionEstudiantes() {
        setTitle("JEDANIX - Gestión de estudiantes");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "COORDINADOR", 5), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel form = UIHelper.whiteCard(20, 20, 1180, 230, "Gestión de estudiantes");
        addLabel(form, "Nombre:", 25, 70);
        txtNombre = field(160, 68, 350); form.add(txtNombre);
        addLabel(form, "Correo:", 560, 70);
        txtCorreo = field(690, 68, 420); form.add(txtCorreo);
        addLabel(form, "Código:", 25, 130);
        txtCodigo = field(160, 128, 220); form.add(txtCodigo);
        addLabel(form, "Programa:", 430, 130);
        txtPrograma = field(560, 128, 300); form.add(txtPrograma);

        JButton btnGuardar = UIHelper.blueButton("Guardar", 900, 126, 110, 40); form.add(btnGuardar);
        JButton btnActualizar = UIHelper.blueButton("Actualizar", 1015, 126, 110, 40); form.add(btnActualizar);

        addLabel(form, "Buscar:", 25, 185);
        txtBuscar = field(160, 183, 350); form.add(txtBuscar);
        JButton btnBuscar = UIHelper.blueButton("Buscar", 530, 183, 110, 38); form.add(btnBuscar);
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        btnEliminar.setBounds(900, 183, 225, 38);
        btnEliminar.setFont(UIHelper.FONT_BODY);
        form.add(btnEliminar);
        main.add(form);

        table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 280, 1180, 410);
        main.add(sp);

        cargarTabla(servicio.listarEstudiantes());

        table.getSelectionModel().addListSelectionListener(e -> cargarSeleccionado());

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> cargarTabla(servicio.buscarEstudiantes(txtBuscar.getText())));

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void guardar() {
        if (!validar()) return;
        String errCorreo = servicio.validarCorreo(txtCorreo.getText());
        if (errCorreo != null) { Mensajes.error(errCorreo); return; }
        String dupCorreo = servicio.existeCorreoEstudiante(txtCorreo.getText(), null);
        if (dupCorreo != null) { Mensajes.error(dupCorreo); return; }
        String dupCodigo = servicio.existeCodigoEstudiante(txtCodigo.getText(), null);
        if (dupCodigo != null) { Mensajes.error(dupCodigo); return; }
        servicio.agregarEstudiante(txtNombre.getText(), txtCorreo.getText(), txtCodigo.getText(), txtPrograma.getText());
        limpiar();
        cargarTabla(servicio.listarEstudiantes());
        Mensajes.info("Estudiante registrado correctamente.");
    }

    private void actualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un estudiante en la tabla."); return; }
        if (!validar()) return;
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        String errCorreo = servicio.validarCorreo(txtCorreo.getText());
        if (errCorreo != null) { Mensajes.error(errCorreo); return; }
        String dupCorreo = servicio.existeCorreoEstudiante(txtCorreo.getText(), id);
        if (dupCorreo != null) { Mensajes.error(dupCorreo); return; }
        String dupCodigo = servicio.existeCodigoEstudiante(txtCodigo.getText(), id);
        if (dupCodigo != null) { Mensajes.error(dupCodigo); return; }
        servicio.actualizarEstudiante(id, txtNombre.getText(), txtCorreo.getText(), txtCodigo.getText(), txtPrograma.getText());
        cargarTabla(servicio.listarEstudiantes());
        Mensajes.info("Estudiante actualizado correctamente.");
    }

    private void eliminar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un estudiante en la tabla."); return; }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        servicio.eliminarEstudiante(id);
        limpiar();
        cargarTabla(servicio.listarEstudiantes());
        Mensajes.info("Estudiante eliminado.");
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty() || txtCorreo.getText().trim().isEmpty() ||
            txtCodigo.getText().trim().isEmpty() || txtPrograma.getText().trim().isEmpty()) {
            Mensajes.error("Complete todos los campos del estudiante.");
            return false;
        }
        return true;
    }

    private void cargarSeleccionado() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNombre.setText(String.valueOf(model.getValueAt(row, 1)));
        txtCorreo.setText(String.valueOf(model.getValueAt(row, 2)));
        txtCodigo.setText(String.valueOf(model.getValueAt(row, 3)));
        txtPrograma.setText(String.valueOf(model.getValueAt(row, 4)));
    }

    private void cargarTabla(List<Estudiante> lista) {
        model.setRowCount(0);
        for (Estudiante e : lista) {
            model.addRow(new Object[]{e.getId(), e.getNombre(), e.getCorreo(), e.getCodigoEstudiantil(), e.getPrograma()});
        }
    }

    private void limpiar() {
        txtNombre.setText(""); txtCorreo.setText(""); txtCodigo.setText(""); txtPrograma.setText("");
    }

    private JTextField field(int x, int y, int w) {
        JTextField t = new JTextField();
        t.setBounds(x, y, w, 36);
        t.setFont(UIHelper.FONT_BODY);
        return t;
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 120, 25);
        l.setFont(UIHelper.FONT_BODY);
        p.add(l);
    }
}
