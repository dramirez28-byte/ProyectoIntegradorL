package com.jedanix.vista;

import com.jedanix.modelo.AsignacionPractica;
import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.servicio.SeguimientoServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Mensajes;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;

public class FrmMenuDocente extends JFrame {

    private final AsignacionServicio asignacionServicio = new AsignacionServicio();
    private final SeguimientoServicio seguimientoServicio = new SeguimientoServicio();
    private AsignacionPractica seleccionada;

    public FrmMenuDocente() {
        setTitle("JEDANIX - Docente");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DOCENTE", 2), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel titleCard = UIHelper.whiteCard(20, 20, 1180, 90, "Registro de visita y evaluación (Docente)");
        main.add(titleCard);

        JPanel left = UIHelper.whiteCard(20, 130, 420, 520, "Mis estudiantes");
        List<AsignacionPractica> estudiantes = asignacionServicio.listarPorDocente(1);
        int y = 70;
        for (AsignacionPractica a : estudiantes) {
            JLabel label = new JLabel(a.getEstudiante().getNombre());
            label.setBounds(20, y, 220, 30);
            label.setFont(UIHelper.FONT_BODY);
            left.add(label);

            JButton abrir = UIHelper.blueButton("Abrir", 270, y - 3, 110, 34);
            abrir.addActionListener(e -> {
                seleccionada = a;
                Mensajes.info("Estudiante seleccionado: " + a.getEstudiante().getNombre());
            });
            left.add(abrir);
            y += 70;
        }
        main.add(left);

        JPanel form = UIHelper.whiteCard(460, 130, 740, 520, "Formulario");
        addLabel(form, "Registrar visita: Fecha", 25, 70);
        JTextField txtFechaVisita = new JTextField();
        txtFechaVisita.setBounds(250, 68, 420, 36);
        txtFechaVisita.setFont(UIHelper.FONT_BODY);
        form.add(txtFechaVisita);

        addLabel(form, "Observaciones:", 25, 120);
        JTextArea txtObs = new JTextArea();
        txtObs.setLineWrap(true);
        txtObs.setWrapStyleWord(true);
        txtObs.setFont(UIHelper.FONT_BODY);
        JScrollPane spObs = new JScrollPane(txtObs);
        spObs.setBounds(25, 160, 645, 100);
        form.add(spObs);

        addLabel(form, "Registrar evaluación: Fecha", 25, 285);
        JTextField txtFechaEval = new JTextField();
        txtFechaEval.setBounds(280, 283, 180, 36);
        txtFechaEval.setFont(UIHelper.FONT_BODY);
        form.add(txtFechaEval);

        addLabel(form, "Calificación:", 25, 340);
        JTextField txtCal = new JTextField();
        txtCal.setBounds(170, 338, 150, 36);
        txtCal.setFont(UIHelper.FONT_BODY);
        form.add(txtCal);

        addLabel(form, "Retroalimentación:", 25, 395);
        JTextArea txtRetro = new JTextArea();
        txtRetro.setLineWrap(true);
        txtRetro.setWrapStyleWord(true);
        txtRetro.setFont(UIHelper.FONT_BODY);
        JScrollPane spRetro = new JScrollPane(txtRetro);
        spRetro.setBounds(25, 430, 480, 60);
        form.add(spRetro);

        JButton guardar = UIHelper.blueButton("Guardar", 520, 448, 150, 40);
        form.add(guardar);
        main.add(form);

        guardar.addActionListener(e -> {
            if (seleccionada == null) {
                Mensajes.error("Seleccione un estudiante con el botón Abrir.");
                return;
            }
            String error = seguimientoServicio.validarSeguimiento(seleccionada.getId());
            if (error != null) {
                Mensajes.error(error);
                return;
            }
            seguimientoServicio.guardarSeguimiento(
                seleccionada.getId(),
                txtFechaVisita.getText(),
                txtObs.getText(),
                txtFechaEval.getText(),
                txtCal.getText(),
                txtRetro.getText()
            );
            Mensajes.info("Visita y evaluación registradas.");
            txtFechaVisita.setText("");
            txtObs.setText("");
            txtFechaEval.setText("");
            txtCal.setText("");
            txtRetro.setText("");
        });

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 250, 26);
        l.setFont(UIHelper.FONT_BODY);
        panel.add(l);
    }
}
