package com.jedanix.vista;

import com.jedanix.servicio.AsignacionServicio;
import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class FrmMenuDirector extends JFrame {

    private final AsignacionServicio asignacionServicio = new AsignacionServicio();

    public FrmMenuDirector() {
        setTitle("JEDANIX - Director");
        setSize(1366, 768);
        setMinimumSize(new java.awt.Dimension(1180, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, "DIRECTOR", 1), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);
        main.setPreferredSize(new java.awt.Dimension(1220, 780));

        JLabel title = new JLabel("JEDANIX – Panel de Control");
        title.setFont(new Font("SansSerif", Font.PLAIN, 28));
        title.setBounds(30, 25, 500, 35);
        main.add(title);

        JLabel user = new JLabel("Usuario: Director del Programa");
        user.setFont(new Font("SansSerif", Font.BOLD, 22));
        user.setBounds(30, 78, 420, 30);
        main.add(user);

        main.add(UIHelper.metricCard("Prácticas registradas", asignacionServicio.contarTotal(), 25, 135));
        main.add(UIHelper.metricCard("Prácticas en curso", asignacionServicio.contarEnCurso(), 285, 135));
        main.add(UIHelper.metricCard("Prácticas finalizadas", asignacionServicio.contarFinalizadas(), 545, 135));
        main.add(UIHelper.metricCard("Pendientes de aprobación", asignacionServicio.contarPendientes(), 805, 135));

        main.add(chartCard("Prácticas por institución", 25, 240));
        main.add(chartCard("Prácticas por periodo académico", 555, 240));

        JButton aprobar = UIHelper.blueButton("Aprobar asignaciones", 25, 525, 300, 45);
        aprobar.addActionListener(e -> new FrmAprobacionAsignaciones().setVisible(true));
        main.add(aprobar);

        JButton instituciones = UIHelper.blueButton("Gestionar instituciones", 350, 525, 300, 45);
        instituciones.addActionListener(e -> new FrmModuloPlaceholder("Instituciones", "Gestión de instituciones y convenios", "DIRECTOR", 6).setVisible(true));
        main.add(instituciones);

        JButton reportes = UIHelper.blueButton("Generar reportes", 675, 525, 300, 45);
        reportes.addActionListener(e -> new FrmModuloPlaceholder("Reportes", "Generación de reportes e indicadores", "DIRECTOR", 4).setVisible(true));
        main.add(reportes);

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel chartCard(String title, int x, int y) {
        JPanel p = UIHelper.whiteCard(x, y, 500, 240, title);
        int[] bars = {28,55,43,80,63,58,40,38,36,42,40,30};
        int sx = 35;
        for (int i = 0; i < bars.length; i++) {
            JPanel bar = new JPanel();
            bar.setBackground(new java.awt.Color(80 + (i % 3) * 20, 110, 220));
            bar.setBounds(sx + i * 35, 175 - bars[i], 24, bars[i]);
            p.add(bar);
            JLabel lbl = new JLabel(String.valueOf(i + 1), JLabel.CENTER);
            lbl.setBounds(sx + i * 35 - 2, 185, 28, 20);
            p.add(lbl);
        }
        return p;
    }
}
