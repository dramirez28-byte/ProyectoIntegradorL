package com.jedanix.vista;

import com.jedanix.modelo.Actividad;
import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.servicio.ActividadServicio;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.servicio.DataStore;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmHistorialEstudiante extends JFrame {
    public FrmHistorialEstudiante() {
        setTitle("JEDANIX - Historial del estudiante");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "ESTUDIANTE", 3), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        AsignacionPractica asignacion = new AsignacionServicio().obtenerAsignacionEstudiante(1);
        ActividadServicio servicio = new ActividadServicio();

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel card1 = UIHelper.whiteCard(20, 20, 570, 300, "Historial de actividades");
        DefaultTableModel m1 = new DefaultTableModel(new Object[]{"Fecha","Descripción","Horas"}, 0);
        for (Actividad a : servicio.listarPorAsignacion(asignacion.getId())) m1.addRow(new Object[]{a.getFecha(), a.getDescripcion(), a.getHoras()});
        JTable t1 = new JTable(m1); t1.setFont(UIHelper.FONT_BODY); t1.setRowHeight(32);
        JScrollPane sp1 = new JScrollPane(t1); sp1.setBounds(20, 60, 530, 210); card1.add(sp1);
        main.add(card1);

        JPanel card2 = UIHelper.whiteCard(610, 20, 590, 300, "Historial de evidencias");
        DefaultTableModel m2 = new DefaultTableModel(new Object[]{"Tipo","Archivo","Observación"}, 0);
        for (com.jedanix.modelo.Evidencia e : DataStore.EVIDENCIAS) {
            if (e.getAsignacionId() == asignacion.getId()) m2.addRow(new Object[]{e.getTipo(), e.getArchivo(), e.getObservacion()});
        }
        JTable t2 = new JTable(m2); t2.setFont(UIHelper.FONT_BODY); t2.setRowHeight(32);
        JScrollPane sp2 = new JScrollPane(t2); sp2.setBounds(20, 60, 550, 210); card2.add(sp2);
        main.add(card2);

        JPanel card3 = UIHelper.whiteCard(20, 350, 1180, 180, "Retroalimentación recibida");
        DefaultTableModel m3 = new DefaultTableModel(new Object[]{"Fecha evaluación","Calificación","Retroalimentación"}, 0);
        for (com.jedanix.modelo.SeguimientoDocente s : DataStore.SEGUIMIENTOS) {
            if (s.getAsignacionId() == asignacion.getId()) m3.addRow(new Object[]{s.getFechaEvaluacion(), s.getCalificacion(), s.getRetroalimentacion()});
        }
        JTable t3 = new JTable(m3); t3.setFont(UIHelper.FONT_BODY); t3.setRowHeight(32);
        JScrollPane sp3 = new JScrollPane(t3); sp3.setBounds(20, 60, 1140, 95); card3.add(sp3);
        main.add(card3);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }
}
