package com.jedanix.vista;

import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class FrmMenuCoordinador extends JFrame {
    public FrmMenuCoordinador() {
        setTitle("JEDANIX - Coordinador");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "COORDINADOR", 1), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JPanel card = UIHelper.whiteCard(20, 30, 1180, 360, "Coordinador - Gestión académica");
        JLabel l1 = new JLabel("Desde este módulo puedes registrar asignaciones, estudiantes, docentes, instituciones y periodos.");
        l1.setBounds(30, 90, 980, 30);
        l1.setFont(UIHelper.FONT_BODY);
        card.add(l1);

        JButton btnAsignaciones = UIHelper.blueButton("Asignaciones", 30, 165, 220, 46);
        btnAsignaciones.addActionListener(e -> new FrmAsignacionPractica().setVisible(true));
        card.add(btnAsignaciones);

        JButton btnEstudiantes = UIHelper.blueButton("Estudiantes", 280, 165, 220, 46);
        btnEstudiantes.addActionListener(e -> new FrmGestionEstudiantes().setVisible(true));
        card.add(btnEstudiantes);

        JButton btnDocentes = UIHelper.blueButton("Docentes", 530, 165, 220, 46);
        btnDocentes.addActionListener(e -> new FrmGestionDocentes().setVisible(true));
        card.add(btnDocentes);

        JButton btnInstituciones = UIHelper.blueButton("Instituciones", 780, 165, 220, 46);
        btnInstituciones.addActionListener(e -> new FrmGestionInstituciones("COORDINADOR").setVisible(true));
        card.add(btnInstituciones);

        JButton btnPeriodos = UIHelper.blueButton("Periodos", 30, 235, 220, 46);
        btnPeriodos.addActionListener(e -> new FrmGestionPeriodos().setVisible(true));
        card.add(btnPeriodos);

        main.add(card);
        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }
}
