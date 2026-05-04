package com.jedanix.vista;

import com.jedanix.modelo.DocenteAsesor;
import com.jedanix.servicio.GestionAcademicaServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmGestionDocentes extends JFrame {
    private final GestionAcademicaServicio servicio = new GestionAcademicaServicio();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre","Correo","Especialidad"}, 0);
    private JTable table;
    private JTextField txtNombre, txtCorreo, txtEsp, txtBuscar;

    public FrmGestionDocentes() {
        setTitle("JEDANIX - Gestión de docentes");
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

        JPanel form = UIHelper.whiteCard(20, 20, 1180, 220, "Gestión de docentes asesores");
        addLabel(form, "Nombre:", 25, 70);
        txtNombre = field(160, 68, 350); form.add(txtNombre);
        addLabel(form, "Correo:", 560, 70);
        txtCorreo = field(690, 68, 420); form.add(txtCorreo);
        addLabel(form, "Especialidad:", 25, 130);
        txtEsp = field(160, 128, 350); form.add(txtEsp);

        JButton btnGuardar = UIHelper.blueButton("Guardar", 900, 126, 110, 40); form.add(btnGuardar);
        JButton btnActualizar = UIHelper.blueButton("Actualizar", 1015, 126, 110, 40); form.add(btnActualizar);

        addLabel(form, "Buscar:", 25, 182);
        txtBuscar = field(160, 180, 350); form.add(txtBuscar);
        JButton btnBuscar = UIHelper.blueButton("Buscar", 530, 180, 110, 38); form.add(btnBuscar);
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        btnEliminar.setBounds(900, 180, 225, 38);
        btnEliminar.setFont(UIHelper.FONT_BODY);
        form.add(btnEliminar);
        main.add(form);

        table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 270, 1180, 420);
        main.add(sp);

        cargarTabla(servicio.listarDocentes());
        table.getSelectionModel().addListSelectionListener(e -> cargarSeleccionado());

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> cargarTabla(servicio.buscarDocentes(txtBuscar.getText())));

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
        String dupCorreo = servicio.existeCorreoDocente(txtCorreo.getText(), null);
        if (dupCorreo != null) { Mensajes.error(dupCorreo); return; }
        servicio.agregarDocente(txtNombre.getText(), txtCorreo.getText(), txtEsp.getText());
        limpiar();
        cargarTabla(servicio.listarDocentes());
        Mensajes.info("Docente registrado correctamente.");
    }

    private void actualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un docente en la tabla."); return; }
        if (!validar()) return;
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        String errCorreo = servicio.validarCorreo(txtCorreo.getText());
        if (errCorreo != null) { Mensajes.error(errCorreo); return; }
        String dupCorreo = servicio.existeCorreoDocente(txtCorreo.getText(), id);
        if (dupCorreo != null) { Mensajes.error(dupCorreo); return; }
        servicio.actualizarDocente(id, txtNombre.getText(), txtCorreo.getText(), txtEsp.getText());
        cargarTabla(servicio.listarDocentes());
        Mensajes.info("Docente actualizado correctamente.");
    }

    private void eliminar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un docente en la tabla."); return; }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        servicio.eliminarDocente(id);
        limpiar();
        cargarTabla(servicio.listarDocentes());
        Mensajes.info("Docente eliminado.");
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty() || txtCorreo.getText().trim().isEmpty() || txtEsp.getText().trim().isEmpty()) {
            Mensajes.error("Complete todos los campos del docente.");
            return false;
        }
        return true;
    }

    private void cargarSeleccionado() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNombre.setText(String.valueOf(model.getValueAt(row, 1)));
        txtCorreo.setText(String.valueOf(model.getValueAt(row, 2)));
        txtEsp.setText(String.valueOf(model.getValueAt(row, 3)));
    }

    private void cargarTabla(List<DocenteAsesor> lista) {
        model.setRowCount(0);
        for (DocenteAsesor d : lista) model.addRow(new Object[]{d.getId(), d.getNombre(), d.getCorreo(), d.getEspecialidad()});
    }

    private void limpiar() { txtNombre.setText(""); txtCorreo.setText(""); txtEsp.setText(""); }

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
