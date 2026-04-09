package com.auditoria2.modelo;

public class Estudiante {

    private int id;
    private String nombre;
    private String documento;
    private boolean asistencia;

    public Estudiante() {}

    public Estudiante(String nombre, String documento, boolean asistencia) {
        this.nombre = nombre;
        this.documento = documento;
        this.asistencia = asistencia;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public boolean isAsistencia() { return asistencia; }
    public void setAsistencia(boolean asistencia) { this.asistencia = asistencia; }
}