package com.jedanix.vista;

import com.jedanix.modelo.PeriodoAcademico;
import com.jedanix.servicio.GestionAcademicaServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmGestionPeriodos extends JFrame {
    private final GestionAcademicaServicio servicio = new GestionAcademicaServicio();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Periodo","Estado"}, 0);
    private JTable table;
    private JTextField txtNombre, txtBuscar;
    private JCheckBox chkActivo;

    public FrmGestionPeriodos() {
        setTitle("JEDANIX - Gestión de periodos");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "COORDINADOR", 3), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel form = UIHelper.whiteCard(20, 20, 1180, 220, "Gestión de periodos académicos");
        addLabel(form, "Nombre del periodo:", 25, 70);
        txtNombre = field(220, 68, 280); form.add(txtNombre);

        chkActivo = new JCheckBox("Periodo activo");
        chkActivo.setBackground(java.awt.Color.WHITE);
        chkActivo.setBounds(540, 68, 180, 36);
        chkActivo.setFont(UIHelper.FONT_BODY);
        form.add(chkActivo);

        JButton btnGuardar = UIHelper.blueButton("Guardar", 900, 68, 110, 40); form.add(btnGuardar);
        JButton btnActualizar = UIHelper.blueButton("Actualizar", 1015, 68, 110, 40); form.add(btnActualizar);

        addLabel(form, "Buscar:", 25, 140);
        txtBuscar = field(220, 138, 280); form.add(txtBuscar);
        JButton btnBuscar = UIHelper.blueButton("Buscar", 530, 138, 110, 38); form.add(btnBuscar);
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        btnEliminar.setBounds(900, 138, 225, 38);
        btnEliminar.setFont(UIHelper.FONT_BODY);
        form.add(btnEliminar);
        main.add(form);

        table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 270, 1180, 420);
        main.add(sp);

        cargarTabla(servicio.listarPeriodos());
        table.getSelectionModel().addListSelectionListener(e -> cargarSeleccionado());

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> cargarTabla(servicio.buscarPeriodos(txtBuscar.getText())));

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void guardar() {
        if (txtNombre.getText().trim().isEmpty()) {
            Mensajes.error("Ingrese el nombre del periodo.");
            return;
        }
        servicio.agregarPeriodo(txtNombre.getText(), chkActivo.isSelected());
        limpiar();
        cargarTabla(servicio.listarPeriodos());
        Mensajes.info("Periodo registrado correctamente.");
    }

    private void actualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un periodo en la tabla."); return; }
        if (txtNombre.getText().trim().isEmpty()) {
            Mensajes.error("Ingrese el nombre del periodo.");
            return;
        }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        servicio.actualizarPeriodo(id, txtNombre.getText(), chkActivo.isSelected());
        cargarTabla(servicio.listarPeriodos());
        Mensajes.info("Periodo actualizado correctamente.");
    }

    private void eliminar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un periodo en la tabla."); return; }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        servicio.eliminarPeriodo(id);
        limpiar();
        cargarTabla(servicio.listarPeriodos());
        Mensajes.info("Periodo eliminado.");
    }

    private void cargarSeleccionado() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNombre.setText(String.valueOf(model.getValueAt(row, 1)));
        chkActivo.setSelected("Activo".equals(String.valueOf(model.getValueAt(row, 2))));
    }

    private void cargarTabla(List<PeriodoAcademico> lista) {
        model.setRowCount(0);
        for (PeriodoAcademico p : lista) model.addRow(new Object[]{p.getId(), p.getNombre(), p.isActivo() ? "Activo" : "Inactivo"});
    }

    private void limpiar() { txtNombre.setText(""); chkActivo.setSelected(false); }

    private JTextField field(int x, int y, int w) {
        JTextField t = new JTextField();
        t.setBounds(x, y, w, 36);
        t.setFont(UIHelper.FONT_BODY);
        return t;
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 180, 25);
        l.setFont(UIHelper.FONT_BODY);
        p.add(l);
    }
}
