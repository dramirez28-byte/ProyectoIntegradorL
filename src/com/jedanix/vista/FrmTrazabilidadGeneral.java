package com.jedanix.vista;

import com.jedanix.servicio.ReporteServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmTrazabilidadGeneral extends JFrame {
    private final ReporteServicio servicio = new ReporteServicio();

    public FrmTrazabilidadGeneral() {
        setTitle("JEDANIX - Trazabilidad general");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DIRECTOR", 3), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel card = UIHelper.whiteCard(20, 20, 1180, 670, "Trazabilidad general de prácticas");
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID","Estudiante","Institución","Docente","Periodo","Estado","Act.","Evid.","Seg.","Val."}, 0
        );
        for (String[] r : servicio.trazabilidadGeneral()) model.addRow(r);
        JTable table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 60, 1140, 570);
        card.add(sp);
        main.add(card);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }
}
