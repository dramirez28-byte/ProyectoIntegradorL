package com.jedanix.vista;

import com.jedanix.modelo.Convenio;
import com.jedanix.modelo.InstitucionReceptora;
import com.jedanix.servicio.ConvenioServicio;
import com.jedanix.servicio.DataStore;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmGestionConvenios extends JFrame {
    private final ConvenioServicio servicio = new ConvenioServicio();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Institución","Número","Inicio","Fin","Estado"}, 0);
    private JTable table;
    private JComboBox<InstitucionReceptora> cbInstitucion;
    private JTextField txtNumero, txtInicio, txtFin, txtBuscar;
    private JCheckBox chkVigente;

    public FrmGestionConvenios() {
        setTitle("JEDANIX - Gestión de convenios");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DIRECTOR", 6), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel form = UIHelper.whiteCard(20, 20, 1180, 250, "Gestión de convenios");
        addLabel(form, "Institución:", 25, 70);
        cbInstitucion = new JComboBox<>(DataStore.INSTITUCIONES.toArray(new InstitucionReceptora[0]));
        cbInstitucion.setBounds(160, 68, 350, 36);
        cbInstitucion.setFont(UIHelper.FONT_BODY);
        form.add(cbInstitucion);

        addLabel(form, "Número:", 560, 70);
        txtNumero = field(690, 68, 420); form.add(txtNumero);

        addLabel(form, "Fecha inicio:", 25, 130);
        txtInicio = field(160, 128, 220); form.add(txtInicio);

        addLabel(form, "Fecha fin:", 430, 130);
        txtFin = field(560, 128, 220); form.add(txtFin);

        chkVigente = new JCheckBox("Convenio vigente");
        chkVigente.setBackground(java.awt.Color.WHITE);
        chkVigente.setBounds(820, 128, 180, 36);
        chkVigente.setFont(UIHelper.FONT_BODY);
        form.add(chkVigente);

        JButton btnGuardar = UIHelper.blueButton("Guardar", 900, 180, 110, 40); form.add(btnGuardar);
        JButton btnActualizar = UIHelper.blueButton("Actualizar", 1015, 180, 110, 40); form.add(btnActualizar);

        addLabel(form, "Buscar:", 25, 185);
        txtBuscar = field(160, 183, 350); form.add(txtBuscar);
        JButton btnBuscar = UIHelper.blueButton("Buscar", 530, 183, 110, 38); form.add(btnBuscar);
        main.add(form);

        table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 300, 1180, 390);
        main.add(sp);

        JButton btnEliminar = new JButton("Eliminar seleccionado");
        btnEliminar.setBounds(20, 710, 220, 40);
        btnEliminar.setFont(UIHelper.FONT_BODY);
        main.add(btnEliminar);

        cargarTabla(servicio.listarConvenios());
        table.getSelectionModel().addListSelectionListener(e -> cargarSeleccionado());

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> cargarTabla(servicio.buscarConvenios(txtBuscar.getText())));

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void guardar() {
        if (!validar()) return;
        InstitucionReceptora i = (InstitucionReceptora) cbInstitucion.getSelectedItem();
        servicio.agregarConvenio(i.getId(), txtNumero.getText(), txtInicio.getText(), txtFin.getText(), chkVigente.isSelected());
        cargarTabla(servicio.listarConvenios());
        limpiar();
        Mensajes.info("Convenio registrado correctamente.");
    }

    private void actualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un convenio en la tabla."); return; }
        if (!validar()) return;
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        InstitucionReceptora i = (InstitucionReceptora) cbInstitucion.getSelectedItem();
        servicio.actualizarConvenio(id, i.getId(), txtNumero.getText(), txtInicio.getText(), txtFin.getText(), chkVigente.isSelected());
        cargarTabla(servicio.listarConvenios());
        Mensajes.info("Convenio actualizado correctamente.");
    }

    private void eliminar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione un convenio en la tabla."); return; }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        servicio.eliminarConvenio(id);
        cargarTabla(servicio.listarConvenios());
        limpiar();
        Mensajes.info("Convenio eliminado.");
    }

    private boolean validar() {
        if (txtNumero.getText().trim().isEmpty() || txtInicio.getText().trim().isEmpty() || txtFin.getText().trim().isEmpty()) {
            Mensajes.error("Complete número y fechas del convenio.");
            return false;
        }
        return true;
    }

    private void cargarSeleccionado() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNumero.setText(String.valueOf(model.getValueAt(row, 2)));
        txtInicio.setText(String.valueOf(model.getValueAt(row, 3)));
        txtFin.setText(String.valueOf(model.getValueAt(row, 4)));
        chkVigente.setSelected("Vigente".equals(String.valueOf(model.getValueAt(row, 5))));
    }

    private void cargarTabla(List<Convenio> lista) {
        model.setRowCount(0);
        for (Convenio c : lista) {
            String nombreInst = "";
            for (InstitucionReceptora i : DataStore.INSTITUCIONES) {
                if (i.getId() == c.getInstitucionId()) { nombreInst = i.getNombre(); break; }
            }
            model.addRow(new Object[]{c.getId(), nombreInst, c.getNumero(), c.getFechaInicio(), c.getFechaFin(), c.isVigente() ? "Vigente" : "Vencido"});
        }
    }

    private void limpiar() {
        txtNumero.setText(""); txtInicio.setText(""); txtFin.setText(""); chkVigente.setSelected(false);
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
