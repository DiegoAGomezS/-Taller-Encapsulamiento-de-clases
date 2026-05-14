package org.example.Models;

import java.util.Date;

public class ResultadosBeca {
    private int idResultado;
    private Date fechaDecision;
    private String estado;
    private String observaciones;

    public ResultadosBeca(int id, Date fecha, String estado, String observaciones) {
        this.idResultado = id;
        this.fechaDecision = fecha;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public int getIdResultado() {
        return idResultado;
    }

    public void setIdResultado(int idResultado) {
        this.idResultado = idResultado;
    }

    public Date getFechaDecision() {
        return fechaDecision;
    }

    public void setFechaDecision(Date fechaDecision) {
        this.fechaDecision = fechaDecision;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Resultado [" +
                "ID=" + idResultado +
                ", Estado='" + estado + '\'' +
                ", Fecha=" + fechaDecision +
                ']';
    }
}