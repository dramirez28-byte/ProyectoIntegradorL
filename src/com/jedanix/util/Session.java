package com.jedanix.util;

import com.jedanix.modelo.Usuario;

public class Session {
    private static Usuario currentUser;
    public static Usuario getCurrentUser() { return currentUser; }
    public static void setCurrentUser(Usuario u) { currentUser = u; }
}
