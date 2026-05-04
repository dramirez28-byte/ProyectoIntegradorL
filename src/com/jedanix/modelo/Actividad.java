package com.jedanix.modelo;

public class Actividad {
    private int id;
    private int asignacionId;
    private String fecha;
    private String descripcion;
    private int horas;

    public Actividad() {}

    public Actividad(int id, int asignacionId, String fecha, String descripcion, int horas) {
        this.id = id;
        this.asignacionId = asignacionId;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.horas = horas;
    }

    public int getId() { return id; }
    public int getAsignacionId() { return asignacionId; }
    public String getFecha() { return fecha; }
    public String getDescripcion() { return descripcion; }
    public int getHoras() { return horas; }
}
