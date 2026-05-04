package com.jedanix.main;

import com.jedanix.servicio.DataStore;
import com.jedanix.vista.FrmLogin;

public class Main {
    public static void main(String[] args) {
        DataStore.init();
        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
