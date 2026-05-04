package com.jedanix.modelo;

public class Evidencia {
    private int id;
    private int asignacionId;
    private String tipo;
    private String archivo;
    private String observacion;

    public Evidencia() {}

    public Evidencia(int id, int asignacionId, String tipo, String archivo, String observacion) {
        this.id = id;
        this.asignacionId = asignacionId;
        this.tipo = tipo;
        this.archivo = archivo;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public int getAsignacionId() { return asignacionId; }
    public String getTipo() { return tipo; }
    public String getArchivo() { return archivo; }
    public String getObservacion() { return observacion; }
}
