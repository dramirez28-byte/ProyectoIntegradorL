package com.jedanix.vista;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmCierrePracticas extends JFrame {
    private final AsignacionServicio servicio = new AsignacionServicio();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Estudiante","Horas acumuladas","Horas requeridas","Estado"}, 0);
    private JTable table;

    public FrmCierrePracticas() {
        setTitle("JEDANIX - Cierre de prácticas");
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

        JPanel card = UIHelper.whiteCard(20, 20, 1180, 140, "Cierre de prácticas");
        JLabel d = new JLabel("Solo se pueden finalizar prácticas aprobadas que cumplan con las horas requeridas.");
        d.setBounds(30, 75, 900, 25);
        d.setFont(UIHelper.FONT_BODY);
        card.add(d);
        main.add(card);

        table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 190, 1180, 420);
        main.add(sp);

        JButton btnFinalizar = UIHelper.blueButton("Finalizar práctica seleccionada", 20, 640, 320, 42);
        btnFinalizar.addActionListener(e -> finalizar());
        main.add(btnFinalizar);

        cargarTabla();
        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void cargarTabla() {
        model.setRowCount(0);
        for (AsignacionPractica a : servicio.listarAsignaciones()) {
            model.addRow(new Object[]{a.getId(), a.getEstudiante().getNombre(), a.getHorasAcumuladas(), a.getHorasRequeridas(), a.getEstado()});
        }
    }

    private void finalizar() {
        int row = table.getSelectedRow();
        if (row < 0) { Mensajes.error("Seleccione una práctica en la tabla."); return; }
        int id = Integer.parseInt(String.valueOf(model.getValueAt(row, 0)));
        String error = servicio.finalizarPractica(id);
        if (error != null) {
            Mensajes.error(error);
            return;
        }
        cargarTabla();
        Mensajes.info("Práctica finalizada correctamente.");
    }
}
