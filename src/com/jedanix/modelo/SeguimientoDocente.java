package com.jedanix.modelo;

public class SeguimientoDocente {
    private int id;
    private int asignacionId;
    private String fechaVisita;
    private String observaciones;
    private String fechaEvaluacion;
    private String calificacion;
    private String retroalimentacion;

    public SeguimientoDocente() {}

    public SeguimientoDocente(int id, int asignacionId, String fechaVisita, String observaciones,
            String fechaEvaluacion, String calificacion, String retroalimentacion) {
        this.id = id;
        this.asignacionId = asignacionId;
        this.fechaVisita = fechaVisita;
        this.observaciones = observaciones;
        this.fechaEvaluacion = fechaEvaluacion;
        this.calificacion = calificacion;
        this.retroalimentacion = retroalimentacion;
    }

    public int getId() { return id; }
    public int getAsignacionId() { return asignacionId; }
    public String getFechaVisita() { return fechaVisita; }
    public String getObservaciones() { return observaciones; }
    public String getFechaEvaluacion() { return fechaEvaluacion; }
    public String getCalificacion() { return calificacion; }
    public String getRetroalimentacion() { return retroalimentacion; }
}
