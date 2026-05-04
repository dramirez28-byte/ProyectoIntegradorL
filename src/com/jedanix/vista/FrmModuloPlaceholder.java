package com.jedanix.vista;

import com.jedanix.util.AppColors;
import com.jedanix.util.Session;
import com.jedanix.util.UIHelper;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class FrmModuloPlaceholder extends JFrame {

    public FrmModuloPlaceholder(String titulo, String descripcion, String role, int activeIndex) {
        setTitle("JEDANIX - " + titulo);
        setSize(1530, 860);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(UIHelper.createSidebar(this, role, activeIndex), BorderLayout.WEST);
        add(UIHelper.createTopBar(this, Session.getCurrentUser().getNombre()), BorderLayout.NORTH);

        JPanel main = new JPanel(null);
        main.setBackground(AppColors.BG);

        JPanel card = UIHelper.whiteCard(20, 30, 1180, 280, titulo);
        JLabel d1 = new JLabel(descripcion);
        d1.setFont(new Font("SansSerif", Font.PLAIN, 22));
        d1.setBounds(30, 90, 900, 30);
        card.add(d1);

        JLabel d2 = new JLabel("Este módulo quedó conectado y navegable para que ningún botón quede sin función.");
        d2.setFont(UIHelper.FONT_BODY);
        d2.setBounds(30, 140, 900, 25);
        card.add(d2);

        JLabel d3 = new JLabel("El siguiente paso ideal es conectarlo a base de datos y completar su lógica CRUD.");
        d3.setFont(UIHelper.FONT_BODY);
        d3.setBounds(30, 180, 900, 25);
        card.add(d3);

        main.add(card);
        add(main, BorderLayout.CENTER);
    }
}
