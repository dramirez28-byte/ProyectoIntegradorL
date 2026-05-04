package com.jedanix.servicio;

import com.jedanix.modelo.DocenteAsesor;
import com.jedanix.modelo.Estudiante;
import com.jedanix.modelo.InstitucionReceptora;
import com.jedanix.modelo.PeriodoAcademico;
import java.util.ArrayList;
import java.util.List;

public class GestionAcademicaServicio {

    public GestionAcademicaServicio() {
        DataStore.init();
    }

    public List<Estudiante> listarEstudiantes() { return DataStore.ESTUDIANTES; }
    public List<DocenteAsesor> listarDocentes() { return DataStore.DOCENTES; }
    public List<InstitucionReceptora> listarInstituciones() { return DataStore.INSTITUCIONES; }
    public List<PeriodoAcademico> listarPeriodos() { return DataStore.PERIODOS; }

    public String validarCorreo(String correo) {
        return correo != null && correo.contains("@") && correo.contains(".") ? null : "Ingrese un correo válido.";
    }

    public String existeCorreoEstudiante(String correo, Integer exceptId) {
        for (Estudiante e : DataStore.ESTUDIANTES) {
            if (e.getCorreo().equalsIgnoreCase(correo) && (exceptId == null || e.getId() != exceptId)) return "Ya existe un estudiante con ese correo.";
        }
        return null;
    }

    public String existeCodigoEstudiante(String codigo, Integer exceptId) {
        for (Estudiante e : DataStore.ESTUDIANTES) {
            if (e.getCodigoEstudiantil().equalsIgnoreCase(codigo) && (exceptId == null || e.getId() != exceptId)) return "Ya existe un estudiante con ese código.";
        }
        return null;
    }

    public void agregarEstudiante(String nombre, String correo, String codigo, String programa) {
        int id = DataStore.ESTUDIANTES.size() + 1;
        DataStore.ESTUDIANTES.add(new Estudiante(id, nombre, correo, codigo, programa));
    }

    public void actualizarEstudiante(int id, String nombre, String correo, String codigo, String programa) {
        for (Estudiante e : DataStore.ESTUDIANTES) {
            if (e.getId() == id) {
                e.setNombre(nombre); e.setCorreo(correo); e.setCodigoEstudiantil(codigo); e.setPrograma(programa); return;
            }
        }
    }

    public void eliminarEstudiante(int id) { DataStore.ESTUDIANTES.removeIf(e -> e.getId() == id); }

    public List<Estudiante> buscarEstudiantes(String texto) {
        List<Estudiante> out = new ArrayList<>();
        String q = texto == null ? "" : texto.toLowerCase();
        for (Estudiante e : DataStore.ESTUDIANTES) {
            if (e.getNombre().toLowerCase().contains(q) || e.getCodigoEstudiantil().toLowerCase().contains(q) || e.getPrograma().toLowerCase().contains(q)) out.add(e);
        }
        return out;
    }

    public String existeCorreoDocente(String correo, Integer exceptId) {
        for (DocenteAsesor d : DataStore.DOCENTES) {
            if (d.getCorreo().equalsIgnoreCase(correo) && (exceptId == null || d.getId() != exceptId)) return "Ya existe un docente con ese correo.";
        }
        return null;
    }

    public void agregarDocente(String nombre, String correo, String especialidad) {
        int id = DataStore.DOCENTES.size() + 1;
        DataStore.DOCENTES.add(new DocenteAsesor(id, nombre, correo, especialidad));
    }

    public void actualizarDocente(int id, String nombre, String correo, String especialidad) {
        for (DocenteAsesor d : DataStore.DOCENTES) {
            if (d.getId() == id) {
                d.setNombre(nombre); d.setCorreo(correo); d.setEspecialidad(especialidad); return;
            }
        }
    }

    public void eliminarDocente(int id) { DataStore.DOCENTES.removeIf(d -> d.getId() == id); }

    public List<DocenteAsesor> buscarDocentes(String texto) {
        List<DocenteAsesor> out = new ArrayList<>();
        String q = texto == null ? "" : texto.toLowerCase();
        for (DocenteAsesor d : DataStore.DOCENTES) {
            if (d.getNombre().toLowerCase().contains(q) || d.getEspecialidad().toLowerCase().contains(q)) out.add(d);
        }
        return out;
    }

    public String existeCorreoInstitucion(String correo, Integer exceptId) {
        for (InstitucionReceptora i : DataStore.INSTITUCIONES) {
            if (i.getCorreo().equalsIgnoreCase(correo) && (exceptId == null || i.getId() != exceptId)) return "Ya existe una institución con ese correo.";
        }
        return null;
    }

    public void agregarInstitucion(String nombre, String correo, boolean habilitada) {
        int id = DataStore.INSTITUCIONES.size() + 1;
        DataStore.INSTITUCIONES.add(new InstitucionReceptora(id, nombre, correo, habilitada));
    }

    public void actualizarInstitucion(int id, String nombre, String correo, boolean habilitada) {
        for (InstitucionReceptora i : DataStore.INSTITUCIONES) {
            if (i.getId() == id) {
                i.setNombre(nombre); i.setCorreo(correo); i.setHabilitada(habilitada); return;
            }
        }
    }

    public void eliminarInstitucion(int id) { DataStore.INSTITUCIONES.removeIf(i -> i.getId() == id); }

    public List<InstitucionReceptora> buscarInstituciones(String texto) {
        List<InstitucionReceptora> out = new ArrayList<>();
        String q = texto == null ? "" : texto.toLowerCase();
        for (InstitucionReceptora i : DataStore.INSTITUCIONES) {
            if (i.getNombre().toLowerCase().contains(q) || i.getCorreo().toLowerCase().contains(q)) out.add(i);
        }
        return out;
    }

    public void agregarPeriodo(String nombre, boolean activo) {
        int id = DataStore.PERIODOS.size() + 1;
        DataStore.PERIODOS.add(new PeriodoAcademico(id, nombre, activo));
    }

    public void actualizarPeriodo(int id, String nombre, boolean activo) {
        for (PeriodoAcademico p : DataStore.PERIODOS) {
            if (p.getId() == id) {
                p.setNombre(nombre); p.setActivo(activo); return;
            }
        }
    }

    public void eliminarPeriodo(int id) { DataStore.PERIODOS.removeIf(p -> p.getId() == id); }

    public List<PeriodoAcademico> buscarPeriodos(String texto) {
        List<PeriodoAcademico> out = new ArrayList<>();
        String q = texto == null ? "" : texto.toLowerCase();
        for (PeriodoAcademico p : DataStore.PERIODOS) {
            if (p.getNombre().toLowerCase().contains(q)) out.add(p);
        }
        return out;
    }
}
