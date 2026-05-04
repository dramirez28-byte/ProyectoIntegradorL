package com.jedanix.vista;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.servicio.ValidacionServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmMenuInstitucion extends JFrame {

    private final AsignacionServicio asignacionServicio = new AsignacionServicio();
    private final ValidacionServicio validacionServicio = new ValidacionServicio();
    private AsignacionPractica seleccionada;

    public FrmMenuInstitucion() {
        setTitle("JEDANIX - Institución receptora");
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

        JPanel titleCard = UIHelper.whiteCard(20, 20, 1180, 95, "Validación institucional");
        main.add(titleCard);

        JPanel tablaCard = UIHelper.whiteCard(20, 135, 1180, 215, "");
        String[] cols = {"Estudiante", "Periodo", "Práctica", "Acción"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        List<AsignacionPractica> lista = asignacionServicio.listarPorInstitucion(1);
        for (AsignacionPractica a : lista) {
            model.addRow(new Object[]{a.getEstudiante().getNombre(), a.getPeriodoAcademico().getNombre(), "EN CURSO", "Validar"});
        }
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 15, 1140, 170);
        tablaCard.add(sp);
        main.add(tablaCard);

        JPanel form = UIHelper.whiteCard(20, 370, 1180, 300, "Formulario de validación");
        addLabel(form, "Asistencia:", 25, 80);
        JComboBox<String> cbAsistencia = new JComboBox<>(new String[]{"Cumple","Parcial","No cumple"});
        cbAsistencia.setBounds(150, 78, 280, 36);
        cbAsistencia.setFont(UIHelper.FONT_BODY);
        form.add(cbAsistencia);

        addLabel(form, "Desempeño:", 470, 80);
        JComboBox<String> cbDes = new JComboBox<>(new String[]{"Apto","En proceso","No apto"});
        cbDes.setBounds(610, 78, 280, 36);
        cbDes.setFont(UIHelper.FONT_BODY);
        form.add(cbDes);

        addLabel(form, "Observaciones:", 25, 130);
        JTextArea txtObs = new JTextArea();
        txtObs.setLineWrap(true);
        txtObs.setWrapStyleWord(true);
        txtObs.setFont(UIHelper.FONT_BODY);
        JScrollPane spto = new JScrollPane(txtObs);
        spto.setBounds(25, 170, 1010, 85);
        form.add(spto);

        JButton guardar = UIHelper.blueButton("Guardar", 1040, 215, 120, 40);
        form.add(guardar);
        main.add(form);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && row < lista.size()) seleccionada = lista.get(row);
        });

        guardar.addActionListener(e -> {
            if (seleccionada == null) {
                Mensajes.error("Seleccione una práctica de la tabla.");
                return;
            }
            String error = validacionServicio.validarRegistro(seleccionada.getId());
            if (error != null) {
                Mensajes.error(error);
                return;
            }
            validacionServicio.guardarValidacion(
                seleccionada.getId(),
                String.valueOf(cbAsistencia.getSelectedItem()),
                String.valueOf(cbDes.getSelectedItem()),
                txtObs.getText()
            );
            Mensajes.info("Validación institucional guardada.");
            txtObs.setText("");
        });

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 160, 26);
        l.setFont(UIHelper.FONT_BODY);
        panel.add(l);
    }
}
