package com.hasthdiary.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidad de dominio Tarea alineada con la tabla tarea de hasth_diary_db.
 */
public class Tarea {

    private int idTarea;
    private int idUsuario;
    private int idCalendario;
    private Integer idCategoria;
    private int idPrioridad;
    private int idEstado;
    private String titulo;
    private String descripcion;
    private LocalDate fechaProgramada;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public Tarea() {}

    public Tarea(int idUsuario, int idCalendario, Integer idCategoria, int idPrioridad,
                 int idEstado, String titulo, String descripcion,
                 LocalDate fechaProgramada, LocalTime horaInicio, LocalTime horaFin) {
        this.idUsuario = idUsuario;
        this.idCalendario = idCalendario;
        this.idCategoria = idCategoria;
        this.idPrioridad = idPrioridad;
        this.idEstado = idEstado;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaProgramada = fechaProgramada;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public int getIdTarea() { return idTarea; }
    public void setIdTarea(int idTarea) { this.idTarea = idTarea; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public int getIdCalendario() { return idCalendario; }
    public void setIdCalendario(int idCalendario) { this.idCalendario = idCalendario; }
    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }
    public int getIdPrioridad() { return idPrioridad; }
    public void setIdPrioridad(int idPrioridad) { this.idPrioridad = idPrioridad; }
    public int getIdEstado() { return idEstado; }
    public void setIdEstado(int idEstado) { this.idEstado = idEstado; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public void setFechaProgramada(LocalDate fechaProgramada) { this.fechaProgramada = fechaProgramada; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    @Override
    public String toString() {
        return String.format("Tarea[id=%d, titulo='%s', fecha=%s, prioridad=%d, estado=%d]",
                idTarea, titulo, fechaProgramada, idPrioridad, idEstado);
    }
}
