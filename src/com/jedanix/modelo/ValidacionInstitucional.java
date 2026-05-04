package com.jedanix.modelo;

public class ValidacionInstitucional {
    private int id;
    private int asignacionId;
    private String asistencia;
    private String desempeno;
    private String observaciones;

    public ValidacionInstitucional() {}

    public ValidacionInstitucional(int id, int asignacionId, String asistencia, String desempeno, String observaciones) {
        this.id = id;
        this.asignacionId = asignacionId;
        this.asistencia = asistencia;
        this.desempeno = desempeno;
        this.observaciones = observaciones;
    }

    public int getId() { return id; }
    public int getAsignacionId() { return asignacionId; }
    public String getAsistencia() { return asistencia; }
    public String getDesempeno() { return desempeno; }
    public String getObservaciones() { return observaciones; }
}
