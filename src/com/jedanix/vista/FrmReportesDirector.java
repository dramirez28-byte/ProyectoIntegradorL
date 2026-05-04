package com.jedanix.vista;

import com.jedanix.servicio.ReporteServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmReportesDirector extends JFrame {
    private final ReporteServicio servicio = new ReporteServicio();

    public FrmReportesDirector() {
        setTitle("JEDANIX - Reportes del Director");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DIRECTOR", 4), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        main.add(UIHelper.metricCard("Total asignaciones", servicio.totalAsignaciones(), 20, 25));
        main.add(UIHelper.metricCard("Aprobadas", servicio.totalAprobadas(), 280, 25));
        main.add(UIHelper.metricCard("Pendientes", servicio.totalPendientes(), 540, 25));
        main.add(UIHelper.metricCard("Finalizadas", servicio.totalFinalizadas(), 800, 25));

        JPanel inst = UIHelper.whiteCard(20, 130, 570, 260, "Reporte por institución");
        DefaultTableModel m1 = new DefaultTableModel(new Object[]{"Institución","Total","Aprobadas","Estado"}, 0);
        for (String[] r : servicio.reportePorInstitucion()) m1.addRow(r);
        JTable t1 = new JTable(m1);
        t1.setFont(UIHelper.FONT_BODY);
        t1.setRowHeight(32);
        JScrollPane sp1 = new JScrollPane(t1);
        sp1.setBounds(20, 60, 530, 180);
        inst.add(sp1);
        main.add(inst);

        JPanel per = UIHelper.whiteCard(610, 130, 590, 260, "Reporte por periodo");
        DefaultTableModel m2 = new DefaultTableModel(new Object[]{"Periodo","Total prácticas","Estado"}, 0);
        for (String[] r : servicio.reportePorPeriodo()) m2.addRow(r);
        JTable t2 = new JTable(m2);
        t2.setFont(UIHelper.FONT_BODY);
        t2.setRowHeight(32);
        JScrollPane sp2 = new JScrollPane(t2);
        sp2.setBounds(20, 60, 550, 180);
        per.add(sp2);
        main.add(per);

        JPanel extra = UIHelper.whiteCard(20, 420, 1180, 180, "Resumen adicional");
        JLabel l1 = new JLabel("Actividades registradas: " + servicio.totalActividades());
        l1.setBounds(30, 70, 300, 25); l1.setFont(UIHelper.FONT_BODY); extra.add(l1);
        JLabel l2 = new JLabel("Evidencias cargadas: " + servicio.totalEvidencias());
        l2.setBounds(360, 70, 300, 25); l2.setFont(UIHelper.FONT_BODY); extra.add(l2);
        JLabel l3 = new JLabel("Seguimientos docentes: " + servicio.totalSeguimientos());
        l3.setBounds(690, 70, 300, 25); l3.setFont(UIHelper.FONT_BODY); extra.add(l3);
        JLabel l4 = new JLabel("Validaciones institucionales: " + servicio.totalValidaciones());
        l4.setBounds(30, 110, 340, 25); l4.setFont(UIHelper.FONT_BODY); extra.add(l4);
        main.add(extra);

        JButton trazabilidad = UIHelper.blueButton("Abrir trazabilidad general", 20, 640, 280, 44);
        trazabilidad.addActionListener(e -> new FrmTrazabilidadGeneral().setVisible(true));
        main.add(trazabilidad);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }
}
