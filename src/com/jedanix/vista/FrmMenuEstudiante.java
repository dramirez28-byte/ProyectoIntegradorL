package com.jedanix.vista;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.servicio.ActividadServicio;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmMenuEstudiante extends JFrame {
    private final AsignacionServicio asignacionServicio = new AsignacionServicio();
    private final ActividadServicio actividadServicio = new ActividadServicio();

    public FrmMenuEstudiante() {
        setTitle("JEDANIX - Estudiante");
        setSize(1366, 768);
        setMinimumSize(new Dimension(1200, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "ESTUDIANTE", 2), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        AsignacionPractica a = asignacionServicio.obtenerAsignacionEstudiante(1);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new Dimension(1220, 760));

        JPanel info = UIHelper.whiteCard(20, 20, 1180, 150, "Mi práctica (Estudiante)");
        JLabel l1 = new JLabel("Institución: " + a.getInstitucion().getNombre() + "     Docente asesor: " + a.getDocenteAsesor().getNombre());
        l1.setBounds(25, 55, 750, 28);
        l1.setFont(UIHelper.FONT_BODY);
        info.add(l1);
        JLabel l2 = new JLabel("Estado: " + (a.getEstado().name().equals("APROBADA") ? "EN CURSO" : a.getEstado().name()) + "    Horas requeridas: " + a.getHorasRequeridas());
        l2.setBounds(25, 90, 550, 28);
        l2.setFont(UIHelper.FONT_BODY);
        info.add(l2);
        JLabel l3 = new JLabel("Horas acumuladas: " + a.getHorasAcumuladas());
        l3.setBounds(25, 118, 350, 22);
        l3.setFont(UIHelper.FONT_BODY);
        info.add(l3);
        main.add(info);

        JPanel actividad = UIHelper.whiteCard(20, 190, 610, 370, "Registrar actividad");
        addLabel(actividad, "Fecha:", 30, 70);
        JTextField txtFecha = new JTextField();
        txtFecha.setBounds(160, 68, 380, 34);
        txtFecha.setFont(UIHelper.FONT_BODY);
        actividad.add(txtFecha);

        addLabel(actividad, "Descripción:", 30, 125);
        JTextArea txtDesc = new JTextArea();
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setFont(UIHelper.FONT_BODY);
        JScrollPane spDesc = new JScrollPane(txtDesc);
        spDesc.setBounds(160, 122, 380, 110);
        actividad.add(spDesc);

        addLabel(actividad, "Horas:", 30, 260);
        JTextField txtHoras = new JTextField();
        txtHoras.setBounds(160, 258, 180, 34);
        txtHoras.setFont(UIHelper.FONT_BODY);
        actividad.add(txtHoras);

        JButton guardarAct = UIHelper.blueButton("Guardar", 360, 258, 180, 36);
        actividad.add(guardarAct);
        main.add(actividad);

        JPanel evidencia = UIHelper.whiteCard(655, 190, 545, 370, "Cargar evidencia");
        addLabel(evidencia, "Tipo:", 30, 70);
        JComboBox<String> cbTipo = new JComboBox<>(new String[]{"Informe","Foto","Carta","Otro"});
        cbTipo.setBounds(120, 68, 360, 34);
        cbTipo.setFont(UIHelper.FONT_BODY);
        evidencia.add(cbTipo);

        addLabel(evidencia, "Archivo:", 30, 125);
        JTextField txtArchivo = new JTextField();
        txtArchivo.setBounds(120, 123, 360, 34);
        txtArchivo.setFont(UIHelper.FONT_BODY);
        evidencia.add(txtArchivo);

        JButton seleccionar = new JButton("Seleccionar");
        seleccionar.setBounds(120, 175, 170, 36);
        seleccionar.setFont(UIHelper.FONT_BODY);
        evidencia.add(seleccionar);

        JButton subir = UIHelper.blueButton("Subir", 310, 175, 170, 36);
        evidencia.add(subir);

        addLabel(evidencia, "Observación:", 30, 235);
        JTextArea txtObs = new JTextArea();
        txtObs.setLineWrap(true);
        txtObs.setWrapStyleWord(true);
        txtObs.setFont(UIHelper.FONT_BODY);
        JScrollPane spObs = new JScrollPane(txtObs);
        spObs.setBounds(30, 270, 450, 70);
        evidencia.add(spObs);
        main.add(evidencia);

        DefaultTableModel model = new DefaultTableModel(new Object[]{"Estudiante","Institución","Docente asesor","Periodo"}, 0);
        for (AsignacionPractica x : asignacionServicio.listarAsignaciones()) {
            model.addRow(new Object[]{x.getEstudiante().getNombre(), x.getInstitucion().getNombre(), x.getDocenteAsesor().getNombre(), x.getPeriodoAcademico().getNombre()});
        }
        JTable table = new JTable(model);
        table.setFont(UIHelper.FONT_BODY);
        table.setRowHeight(34);
        JScrollPane spt = new JScrollPane(table);
        spt.setBounds(20, 575, 610, 140);
        main.add(spt);

        JLabel pag = new JLabel("Mostrando registros del estudiante");
        pag.setBounds(940, 720, 260, 20);
        pag.setFont(UIHelper.FONT_SMALL);
        main.add(pag);

        seleccionar.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtArchivo.setText(fc.getSelectedFile().getAbsolutePath());
            }
        });

        guardarAct.addActionListener(e -> {
            try {
                int horas = Integer.parseInt(txtHoras.getText());
                actividadServicio.registrarActividad(a.getId(), txtFecha.getText(), txtDesc.getText(), horas);
                Mensajes.info("Actividad registrada correctamente.");
                txtFecha.setText("");
                txtDesc.setText("");
                txtHoras.setText("");
            } catch (Exception ex) {
                Mensajes.error("Ingrese una cantidad de horas válida.");
            }
        });

        subir.addActionListener(e -> {
            String error = actividadServicio.validarEvidencia(a.getId(), txtArchivo.getText());
            if (error != null) {
                Mensajes.error(error);
                return;
            }
            actividadServicio.registrarEvidencia(a.getId(), (String) cbTipo.getSelectedItem(), txtArchivo.getText(), txtObs.getText());
            Mensajes.info("Evidencia cargada correctamente.");
            txtArchivo.setText("");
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
        l.setBounds(x, y, 120, 25);
        l.setFont(UIHelper.FONT_BODY);
        panel.add(l);
    }
}
