package com.jedanix.vista;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.modelo.enums.EstadoAsignacion;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;

public class FrmAprobacionAsignaciones extends JFrame {

    private final AsignacionServicio servicio = new AsignacionServicio();
    private Modelo modelo;
    private JTable table;

    public FrmAprobacionAsignaciones() {
        setTitle("JEDANIX - Aprobación de asignaciones");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DIRECTOR", 2), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser() != null ? Session.getCurrentUser().getNombre() : "Director"), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JLabel title = new JLabel("Aprobación de asignaciones");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setBounds(30, 25, 420, 30);
        main.add(title);

        JPanel filtros = UIHelper.whiteCard(20, 85, 1180, 80, "");
        JLabel lf = new JLabel("Filtros:");
        lf.setFont(new Font("SansSerif", Font.BOLD, 18));
        lf.setBounds(25, 22, 90, 30);
        filtros.add(lf);

        JComboBox<String> cbPeriodo = new JComboBox<>(new String[]{"Todos","2026-1","2026-2"});
        cbPeriodo.setBounds(120, 18, 180, 38);
        cbPeriodo.setFont(UIHelper.FONT_BODY);
        filtros.add(cbPeriodo);

        JComboBox<String> cbInstitucion = new JComboBox<>(new String[]{"Todas","I.E. Central","I.E. San Martín","SoftTech S.A.S"});
        cbInstitucion.setBounds(315, 18, 220, 38);
        cbInstitucion.setFont(UIHelper.FONT_BODY);
        filtros.add(cbInstitucion);

        JComboBox<String> cbEstado = new JComboBox<>(new String[]{"Todos","PENDIENTE","APROBADA","RECHAZADA"});
        cbEstado.setBounds(550, 18, 180, 38);
        cbEstado.setFont(UIHelper.FONT_BODY);
        filtros.add(cbEstado);

        JButton buscar = UIHelper.blueButton("Buscar", 900, 18, 160, 38);
        filtros.add(buscar);
        main.add(filtros);

        modelo = new Modelo(servicio);
        table = new JTable(modelo);
        table.setRowHeight(46);
        table.setFont(UIHelper.FONT_BODY);
        table.getColumnModel().getColumn(4).setCellRenderer(new EstadoRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(new BotonRenderer("Ver", new Color(245,245,250), Color.BLACK));
        table.getColumnModel().getColumn(6).setCellRenderer(new BotonRenderer("Aprobar", new Color(52,91,213), Color.WHITE));
        table.getColumnModel().getColumn(7).setCellRenderer(new BotonRenderer("Rechazar", new Color(231,89,108), Color.WHITE));
        table.getColumnModel().getColumn(5).setCellEditor(new ActionEditor(table, modelo, "VER"));
        table.getColumnModel().getColumn(6).setCellEditor(new ActionEditor(table, modelo, "APROBAR"));
        table.getColumnModel().getColumn(7).setCellEditor(new ActionEditor(table, modelo, "RECHAZAR"));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 205, 1180, 430);
        main.add(sp);

        JLabel footer = new JLabel("Mostrando registros del módulo de asignaciones");
        footer.setBounds(40, 655, 400, 25);
        footer.setFont(UIHelper.FONT_SMALL);
        main.add(footer);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        buscar.addActionListener(e -> modelo.aplicarFiltro(
            (String) cbPeriodo.getSelectedItem(),
            (String) cbInstitucion.getSelectedItem(),
            (String) cbEstado.getSelectedItem()
        ));
    }

    static class EstadoRenderer extends JLabel implements javax.swing.table.TableCellRenderer {
        public EstadoRenderer() { setOpaque(true); setHorizontalAlignment(JLabel.CENTER); }
        @Override
        public java.awt.Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
            String estado = String.valueOf(value);
            setText(estado);
            if ("PENDIENTE".equals(estado)) setBackground(new Color(244,224,189));
            else if ("APROBADA".equals(estado)) setBackground(new Color(196,232,202));
            else setBackground(new Color(245,194,194));
            return this;
        }
    }

    static class BotonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public BotonRenderer(String text, Color bg, Color fg) {
            setText(text);
            setBackground(bg);
            setForeground(fg);
            setFont(UIHelper.FONT_SMALL);
        }
        @Override
        public java.awt.Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    static class ActionEditor extends AbstractCellEditor implements javax.swing.table.TableCellEditor {
        private final JButton button = new JButton();
        private final JTable table;
        private final Modelo model;
        private final String action;

        public ActionEditor(JTable table, Modelo model, String action) {
            this.table = table;
            this.model = model;
            this.action = action;
            button.addActionListener(e -> run());
        }

        private void run() {
            int row = table.getSelectedRow();
            if (row < 0) return;
            AsignacionPractica a = model.getAt(row);
            if ("VER".equals(action)) {
                JOptionPane.showMessageDialog(table,
                    "Estudiante: " + a.getEstudiante().getNombre() +
                    "\nInstitución: " + a.getInstitucion().getNombre() +
                    "\nDocente asesor: " + a.getDocenteAsesor().getNombre() +
                    "\nPeriodo: " + a.getPeriodoAcademico().getNombre() +
                    "\nEstado: " + a.getEstado(),
                    "Detalle", JOptionPane.INFORMATION_MESSAGE);
            } else if ("APROBAR".equals(action)) {
                model.aprobar(a.getId());
                Mensajes.info("Asignación aprobada.");
            } else {
                model.rechazar(a.getId());
                Mensajes.info("Asignación rechazada.");
            }
            fireEditingStopped();
        }

        @Override public Object getCellEditorValue() { return action; }
        @Override public java.awt.Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            button.setText("VER".equals(action) ? "Ver" : "APROBAR".equals(action) ? "Aprobar" : "Rechazar");
            button.setFont(UIHelper.FONT_SMALL);
            return button;
        }
    }

    static class Modelo extends AbstractTableModel {
        private final String[] cols = {"Estudiante","Institución","Docente asesor","Periodo","Estado","Ver","Aprobar","Rechazar"};
        private java.util.List<AsignacionPractica> data;
        private final AsignacionServicio servicio;

        public Modelo(AsignacionServicio servicio) {
            this.servicio = servicio;
            this.data = new java.util.ArrayList<>(servicio.listarAsignaciones());
        }

        public void aplicarFiltro(String periodo, String institucion, String estado) {
            java.util.List<AsignacionPractica> out = new java.util.ArrayList<>();
            for (AsignacionPractica a : servicio.listarAsignaciones()) {
                boolean ok = "Todos".equals(periodo) || a.getPeriodoAcademico().getNombre().equals(periodo);
                ok &= "Todas".equals(institucion) || a.getInstitucion().getNombre().equals(institucion);
                ok &= "Todos".equals(estado) || a.getEstado().name().equals(estado);
                if (ok) out.add(a);
            }
            data = out;
            fireTableDataChanged();
        }

        public AsignacionPractica getAt(int row) { return data.get(row); }
        public void aprobar(int id) { servicio.aprobarAsignacion(id); fireTableDataChanged(); }
        public void rechazar(int id) { servicio.rechazarAsignacion(id); fireTableDataChanged(); }

        @Override public int getRowCount() { return data.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int c) { return cols[c]; }
        @Override public Object getValueAt(int r, int c) {
            AsignacionPractica a = data.get(r);
            return switch (c) {
                case 0 -> a.getEstudiante().getNombre();
                case 1 -> a.getInstitucion().getNombre();
                case 2 -> a.getDocenteAsesor().getNombre();
                case 3 -> a.getPeriodoAcademico().getNombre();
                case 4 -> a.getEstado().name();
                case 5 -> "Ver";
                case 6 -> "Aprobar";
                case 7 -> "Rechazar";
                default -> "";
            };
        }
        @Override public boolean isCellEditable(int r, int c) {
            if (c == 5) return true;
            return c > 5 && data.get(r).getEstado() == EstadoAsignacion.PENDIENTE;
        }
    }
}
