package com.jedanix.util;

import com.jedanix.vista.FrmAprobacionAsignaciones;
import com.jedanix.vista.FrmAsignacionPractica;
import com.jedanix.vista.FrmCierrePracticas;
import com.jedanix.vista.FrmGestionDocentes;
import com.jedanix.vista.FrmGestionEstudiantes;
import com.jedanix.vista.FrmGestionInstituciones;
import com.jedanix.vista.FrmGestionPeriodos;
import com.jedanix.vista.FrmHistorialDocente;
import com.jedanix.vista.FrmHistorialEstudiante;
import com.jedanix.vista.FrmHistorialInstitucion;
import com.jedanix.vista.FrmLogin;
import com.jedanix.vista.FrmMenuCoordinador;
import com.jedanix.vista.FrmMenuDirector;
import com.jedanix.vista.FrmMenuDocente;
import com.jedanix.vista.FrmMenuEstudiante;
import com.jedanix.vista.FrmMenuInstitucion;
import com.jedanix.vista.FrmModuloPlaceholder;
import com.jedanix.vista.FrmReportesDirector;
import com.jedanix.vista.FrmGestionConvenios;import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class UIHelper {

    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 26);
    public static final Font FONT_SUBTITLE = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 17);
    public static final Font FONT_SMALL = new Font("SansSerif", Font.PLAIN, 14);

    public static JButton navButton(String text, int x, int y, boolean active) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 220, 44);
        btn.setFocusPainted(false);
        btn.setBackground(active ? AppColors.BLUE_LIGHT : AppColors.BLUE);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_BODY);
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    public static JPanel metricCard(String text, int number, int x, int y) {
        JPanel card = new JPanel(null);
        card.setBounds(x, y, 235, 78);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(210,215,230)));

        JPanel left = new JPanel(null);
        left.setBounds(0, 0, 85, 78);
        left.setBackground(AppColors.BLUE_LIGHT);

        JLabel n = new JLabel(String.valueOf(number), JLabel.CENTER);
        n.setForeground(Color.WHITE);
        n.setFont(new Font("SansSerif", Font.BOLD, 24));
        n.setBounds(0, 18, 85, 35);
        left.add(n);

        JLabel t = new JLabel("<html><div style='padding-left:10px;'>" + text + "</div></html>");
        t.setFont(FONT_SMALL);
        t.setBounds(95, 12, 130, 52);

        card.add(left);
        card.add(t);
        return card;
    }

    public static JButton blueButton(String text, int x, int y, int w, int h) {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, h);
        b.setBackground(AppColors.BLUE_LIGHT);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_BODY);
        b.setFocusPainted(false);
        return b;
    }

    public static JPanel whiteCard(int x, int y, int w, int h, String title) {
        JPanel p = new JPanel(null);
        p.setBounds(x, y, w, h);
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createLineBorder(new Color(210,215,230)));
        if (title != null && !title.isEmpty()) {
            JLabel t = new JLabel(title);
            t.setFont(FONT_TITLE);
            t.setBounds(20, 15, w - 40, 30);
            p.add(t);
        }
        return p;
    }

    public static JPanel createSidebar(JFrame owner, String role, int activeIndex) {
        String[] items = {"Inicio", "Dashboard", "Asignaciones", "Prácticas", "Reportes", "Usuarios", "Instituciones"};
        JPanel side = new JPanel(null);
        side.setPreferredSize(new Dimension(260, 0));
        side.setBackground(AppColors.BLUE);

        JLabel brand = new JLabel("JEDANIX");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 28));
        brand.setBounds(28, 25, 200, 40);
        side.add(brand);

        int y = 120;
        for (int i = 0; i < items.length; i++) {
            String item = items[i];
            JButton b = navButton(item, 20, y, i == activeIndex);
            final String target = item;
            b.addActionListener(e -> openModule(owner, role, target));
            side.add(b);
            y += 56;
        }

        JLabel footer = new JLabel("<html><div style='color:white;'>JEDANIX © 2024<br>versión 1.0</div></html>");
        footer.setBounds(36, 620, 150, 40);
        footer.setFont(FONT_SMALL);
        side.add(footer);

        return side;
    }

    public static JPanel createTopBar(JFrame owner, String usuarioTexto) {
        JPanel top = new JPanel(null);
        top.setBackground(AppColors.BLUE);
        top.setPreferredSize(new Dimension(0, 92));

        JLabel sub = new JLabel("SOFTWARE DE GESTIÓN DE PRÁCTICAS ACADÉMICAS", JLabel.CENTER);
        sub.setForeground(Color.WHITE);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 18));
        sub.setBounds(80, 28, 700, 28);
        top.add(sub);

        JLabel user = new JLabel("Usuario: " + usuarioTexto);
        user.setForeground(Color.WHITE);
        user.setFont(FONT_BODY);
        user.setBounds(820, 20, 260, 28);
        top.add(user);

        JButton salir = new JButton("Salir");
        salir.setBounds(1075, 18, 110, 36);
        salir.setFont(FONT_BODY);
        salir.addActionListener(e -> {
            owner.dispose();
            new FrmLogin().setVisible(true);
        });
        top.add(salir);

        return top;
    }

    public static void openModule(JFrame owner, String role, String item) {
        owner.dispose();

        switch (role) {
            case "DIRECTOR" -> {
                switch (item) {
                    case "Inicio", "Dashboard" -> new FrmMenuDirector().setVisible(true);
                    case "Asignaciones" -> new FrmAprobacionAsignaciones().setVisible(true);
                    case "Prácticas" -> new FrmCierrePracticas().setVisible(true);
                    case "Reportes" -> new FrmReportesDirector().setVisible(true);
                    case "Usuarios" -> new FrmGestionEstudiantes().setVisible(true);
                    case "Instituciones" -> new FrmGestionConvenios().setVisible(true);
                }
            }
            case "COORDINADOR" -> {
                switch (item) {
                    case "Inicio", "Dashboard" -> new FrmMenuCoordinador().setVisible(true);
                    case "Asignaciones" -> new FrmAsignacionPractica().setVisible(true);
                    case "Prácticas" -> new FrmGestionPeriodos().setVisible(true);
                    case "Reportes" -> new FrmModuloPlaceholder("Reportes", "Consulta básica de reportes", "COORDINADOR", 4).setVisible(true);
                    case "Usuarios" -> new FrmGestionDocentes().setVisible(true);
                    case "Instituciones" -> new FrmGestionInstituciones("COORDINADOR").setVisible(true);
                }
            }
            case "DOCENTE" -> {
                switch (item) {
                    case "Inicio", "Dashboard", "Asignaciones", "Prácticas" -> new FrmMenuDocente().setVisible(true);
                    case "Reportes" -> new FrmHistorialDocente().setVisible(true);
                    case "Usuarios" -> new FrmModuloPlaceholder("Usuarios", "Consulta de usuarios asignados", "DOCENTE", 5).setVisible(true);
                    case "Instituciones" -> new FrmModuloPlaceholder("Instituciones", "Consulta de instituciones receptoras", "DOCENTE", 6).setVisible(true);
                }
            }
            case "ESTUDIANTE" -> {
                switch (item) {
                    case "Inicio", "Dashboard", "Asignaciones", "Prácticas" -> new FrmMenuEstudiante().setVisible(true);
                    case "Reportes" -> new FrmHistorialEstudiante().setVisible(true);
                    case "Usuarios" -> new FrmModuloPlaceholder("Usuarios", "Directorio institucional", "ESTUDIANTE", 5).setVisible(true);
                    case "Instituciones" -> new FrmModuloPlaceholder("Instituciones", "Consulta de instituciones", "ESTUDIANTE", 6).setVisible(true);
                }
            }
            case "INSTITUCION" -> {
                switch (item) {
                    case "Inicio", "Dashboard", "Asignaciones", "Prácticas" -> new FrmMenuInstitucion().setVisible(true);
                    case "Reportes" -> new FrmHistorialInstitucion().setVisible(true);
                    case "Usuarios" -> new FrmModuloPlaceholder("Usuarios", "Consulta de usuarios institucionales", "INSTITUCION", 5).setVisible(true);
                    case "Instituciones" -> new FrmModuloPlaceholder("Instituciones", "Información de la institución", "INSTITUCION", 6).setVisible(true);
                }
            }
            default -> new FrmLogin().setVisible(true);
        }
    }
}
