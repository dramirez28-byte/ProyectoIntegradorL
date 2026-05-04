package com.jedanix.servicio;

import com.jedanix.modelo.Convenio;
import java.util.ArrayList;
import java.util.List;

public class ConvenioServicio {

    public ConvenioServicio() {
        DataStore.init();
    }

    public List<Convenio> listarConvenios() {
        return DataStore.CONVENIOS;
    }

    public void agregarConvenio(int institucionId, String numero, String fechaInicio, String fechaFin, boolean vigente) {
        DataStore.CONVENIOS.add(new Convenio(DataStore.nextConvenioId(), institucionId, numero, fechaInicio, fechaFin, vigente));
    }

    public void actualizarConvenio(int id, int institucionId, String numero, String fechaInicio, String fechaFin, boolean vigente) {
        for (Convenio c : DataStore.CONVENIOS) {
            if (c.getId() == id) {
                c.setInstitucionId(institucionId);
                c.setNumero(numero);
                c.setFechaInicio(fechaInicio);
                c.setFechaFin(fechaFin);
                c.setVigente(vigente);
                return;
            }
        }
    }

    public void eliminarConvenio(int id) {
        DataStore.CONVENIOS.removeIf(c -> c.getId() == id);
    }

    public boolean tieneConvenioVigente(int institucionId) {
        for (Convenio c : DataStore.CONVENIOS) {
            if (c.getInstitucionId() == institucionId && c.isVigente()) return true;
        }
        return false;
    }

    public List<Convenio> buscarConvenios(String texto) {
        List<Convenio> out = new ArrayList<>();
        String q = texto == null ? "" : texto.toLowerCase();
        for (Convenio c : DataStore.CONVENIOS) {
            if (c.getNumero().toLowerCase().contains(q) || c.getFechaInicio().toLowerCase().contains(q) || c.getFechaFin().toLowerCase().contains(q)) {
                out.add(c);
            }
        }
        return out;
    }
}
