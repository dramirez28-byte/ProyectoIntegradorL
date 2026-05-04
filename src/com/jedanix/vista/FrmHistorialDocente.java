package com.jedanix.vista;

import com.jedanix.servicio.DataStore;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmHistorialDocente extends JFrame {
    public FrmHistorialDocente() {
        setTitle("JEDANIX - Historial del docente");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DOCENTE", 3), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel card = UIHelper.whiteCard(20, 20, 1180, 620, "Historial de seguimientos y evaluaciones");
        DefaultTableModel model = new DefaultTableModel(new Object[]{"Asignación","Fecha visita","Observaciones","Fecha eval.","Calificación","Retroalimentación"}, 0);
        for (com.jedanix.modelo.SeguimientoDocente s : DataStore.SEGUIMIENTOS) {
            model.addRow(new Object[]{s.getAsignacionId(), s.getFechaVisita(), s.getObservaciones(), s.getFechaEvaluacion(), s.getCalificacion(), s.getRetroalimentacion()});
        }
        JTable table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(32);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 60, 1140, 530);
        card.add(sp);
        main.add(card);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }
}
