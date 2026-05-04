package com.jedanix.vista;

import com.jedanix.modelo.*;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.servicio.DataStore;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmAsignacionPractica extends JFrame {
    private JComboBox<Estudiante> cmbEstudiante;
    private JComboBox<DocenteAsesor> cmbDocente;
    private JComboBox<InstitucionReceptora> cmbInstitucion;
    private JComboBox<PeriodoAcademico> cmbPeriodo;
    private DefaultTableModel model;
    private final AsignacionServicio servicio = new AsignacionServicio();

    public FrmAsignacionPractica() {
        setTitle("JEDANIX - Gestión de asignación de práctica");
        setSize(1200, 720);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(AppColors.BG);

        JPanel form = new JPanel(new GridLayout(5, 2, 12, 12));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        cmbEstudiante = new JComboBox<>(DataStore.ESTUDIANTES.toArray(new Estudiante[0]));
        cmbDocente = new JComboBox<>(DataStore.DOCENTES.toArray(new DocenteAsesor[0]));
        cmbInstitucion = new JComboBox<>(DataStore.INSTITUCIONES.toArray(new InstitucionReceptora[0]));
        cmbPeriodo = new JComboBox<>(DataStore.PERIODOS.toArray(new PeriodoAcademico[0]));

        styleCombo(cmbEstudiante);
        styleCombo(cmbDocente);
        styleCombo(cmbInstitucion);
        styleCombo(cmbPeriodo);

        form.add(label("Estudiante:")); form.add(cmbEstudiante);
        form.add(label("Docente asesor:")); form.add(cmbDocente);
        form.add(label("Institución receptora:")); form.add(cmbInstitucion);
        form.add(label("Periodo académico:")); form.add(cmbPeriodo);

        JButton guardar = new JButton("Guardar asignación");
        guardar.setFont(UIHelper.FONT_BODY);
        form.add(new JLabel("")); form.add(guardar);
        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{"ID","Estudiante","Institución","Docente","Periodo","Estado"}, 0);
        JTable table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        add(new JScrollPane(table), BorderLayout.CENTER);

        cargarTabla();

        guardar.addActionListener(e -> {
            try {
                AsignacionPractica a = servicio.registrarAsignacion(
                    (Estudiante) cmbEstudiante.getSelectedItem(),
                    (DocenteAsesor) cmbDocente.getSelectedItem(),
                    (InstitucionReceptora) cmbInstitucion.getSelectedItem(),
                    (PeriodoAcademico) cmbPeriodo.getSelectedItem()
                );
                model.addRow(new Object[]{a.getId(), a.getEstudiante().getNombre(), a.getInstitucion().getNombre(), a.getDocenteAsesor().getNombre(), a.getPeriodoAcademico().getNombre(), a.getEstado()});
                Mensajes.info("Asignación registrada.");
            } catch (IllegalArgumentException ex) {
                Mensajes.error(ex.getMessage());
            }
        });
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIHelper.FONT_BODY);
        return l;
    }

    private void styleCombo(JComboBox<?> cb) {
        cb.setFont(UIHelper.FONT_BODY);
    }

    private void cargarTabla() {
        model.setRowCount(0);
        for (AsignacionPractica a : servicio.listarAsignaciones()) {
            model.addRow(new Object[]{a.getId(), a.getEstudiante().getNombre(), a.getInstitucion().getNombre(), a.getDocenteAsesor().getNombre(), a.getPeriodoAcademico().getNombre(), a.getEstado()});
        }
    }
}
