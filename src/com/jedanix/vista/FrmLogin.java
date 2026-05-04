package com.jedanix.vista;

import com.jedanix.controlador.LoginControlador;
import com.jedanix.util.AppColors;
import com.jedanix.util.UIHelper;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class FrmLogin extends JFrame {
    public FrmLogin() {
        setTitle("JEDANIX - Inicio de sesión");
        setSize(980, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        JPanel content = new JPanel(null);
        content.setBackground(AppColors.BG);
        content.setPreferredSize(new Dimension(1000, 760));

        JLabel banner = new JLabel("JEDANIX", SwingConstants.CENTER);
        banner.setOpaque(true);
        banner.setBackground(AppColors.BLUE_LIGHT);
        banner.setForeground(java.awt.Color.WHITE);
        banner.setFont(new Font("SansSerif", Font.BOLD, 40));
        banner.setBounds(90, 55, 820, 86);
        content.add(banner);

        JLabel subtitle = new JLabel("SOFTWARE DE GESTIÓN DE PRÁCTICAS ACADÉMICAS", SwingConstants.CENTER);
        subtitle.setForeground(java.awt.Color.WHITE);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        subtitle.setBounds(90, 98, 820, 28);
        content.add(subtitle);

        JPanel card = new JPanel(null);
        card.setBackground(java.awt.Color.WHITE);
        card.setBounds(145, 165, 720, 470);
        card.setBorder(new LineBorder(new java.awt.Color(210,215,230), 1, true));
        content.add(card);

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 34));
        title.setBounds(0, 35, 720, 40);
        card.add(title);

        JLabel lblCorreo = new JLabel("Correo institucional");
        lblCorreo.setFont(UIHelper.FONT_BODY);
        lblCorreo.setBounds(100, 110, 280, 28);
        card.add(lblCorreo);

        JTextField txtCorreo = new JTextField();
        txtCorreo.setBounds(100, 150, 520, 42);
        txtCorreo.setFont(UIHelper.FONT_BODY);
        card.add(txtCorreo);

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(UIHelper.FONT_BODY);
        lblClave.setBounds(100, 215, 200, 28);
        card.add(lblClave);

        JPasswordField txtClave = new JPasswordField();
        txtClave.setBounds(100, 255, 520, 42);
        txtClave.setFont(UIHelper.FONT_BODY);
        card.add(txtClave);

        JCheckBox recordar = new JCheckBox("Recordar sesión");
        recordar.setBackground(java.awt.Color.WHITE);
        recordar.setBounds(100, 315, 200, 28);
        recordar.setFont(UIHelper.FONT_BODY);
        card.add(recordar);

        JButton btnIngresar = new JButton("Iniciar sesión");
        btnIngresar.setBounds(100, 355, 205, 42);
        btnIngresar.setBackground(AppColors.BLUE_LIGHT);
        btnIngresar.setForeground(java.awt.Color.WHITE);
        btnIngresar.setFont(UIHelper.FONT_BODY);
        card.add(btnIngresar);

        JButton btnOlvido = new JButton("¿Olvidó su contraseña?");
        btnOlvido.setBounds(325, 355, 225, 42);
        btnOlvido.setFont(UIHelper.FONT_BODY);
        card.add(btnOlvido);

        JLabel info = new JLabel("<html>• director@jedanix.com / 1234<br>• coord@jedanix.com / 1234<br>• docente@jedanix.com / 1234<br>• estudiante@jedanix.com / 1234<br>• empresa@jedanix.com / 1234</html>");
        info.setBounds(100, 410, 350, 90);
        info.setFont(UIHelper.FONT_SMALL);
        card.add(info);

        JLabel footer = new JLabel("JEDANIX © 2024 versión 1.0", SwingConstants.CENTER);
        footer.setOpaque(true);
        footer.setBackground(AppColors.BLUE_LIGHT);
        footer.setForeground(java.awt.Color.WHITE);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 18));
        footer.setBounds(90, 655, 820, 48);
        content.add(footer);

        btnIngresar.addActionListener(e -> new LoginControlador().iniciarSesion(
            txtCorreo.getText(), new String(txtClave.getPassword()), this
        ));

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        setContentPane(scroll);
    }
}
