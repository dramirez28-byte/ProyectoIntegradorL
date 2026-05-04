package com.jedanix.vista;

import com.jedanix.servicio.DataStore;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmHistorialInstitucion extends JFrame {
    public FrmHistorialInstitucion() {
        setTitle("JEDANIX - Historial institucional");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "INSTITUCION", 3), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel card = UIHelper.whiteCard(20, 20, 1180, 620, "Historial de validaciones institucionales");
        DefaultTableModel model = new DefaultTableModel(new Object[]{"Asignación","Asistencia","Desempeño","Observaciones"}, 0);
        for (com.jedanix.modelo.ValidacionInstitucional v : DataStore.VALIDACIONES) {
            model.addRow(new Object[]{v.getAsignacionId(), v.getAsistencia(), v.getDesempeno(), v.getObservaciones()});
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
