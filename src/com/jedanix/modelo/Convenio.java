package com.jedanix.modelo;

public class Convenio {
    private int id;
    private int institucionId;
    private String numero;
    private String fechaInicio;
    private String fechaFin;
    private boolean vigente;

    public Convenio() {}

    public Convenio(int id, int institucionId, String numero, String fechaInicio, String fechaFin, boolean vigente) {
        this.id = id;
        this.institucionId = institucionId;
        this.numero = numero;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.vigente = vigente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getInstitucionId() { return institucionId; }
    public void setInstitucionId(int institucionId) { this.institucionId = institucionId; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public boolean isVigente() { return vigente; }
    public void setVigente(boolean vigente) { this.vigente = vigente; }
}
