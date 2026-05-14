package org.example.Models;

public class Beca {
    private String tipoBeca;
    private double promedioMin;
    private int porcentajeApoyo;


    public Beca(String tipoBeca, double promedioMin, int porcentajeApoyo) {
        this.tipoBeca = tipoBeca;
        this.promedioMin = promedioMin;
        this.porcentajeApoyo = porcentajeApoyo;
    }


    public boolean validarCriterios(double promedioEstudiante) {
        return promedioEstudiante >= promedioMin;
    }

    public String getTipoBeca() {
        return tipoBeca;
    }

    public void setTipoBeca(String tipoBeca) {
        this.tipoBeca = tipoBeca;
    }

    public double getPromedioMin() {
        return promedioMin;
    }

    public void setPromedioMin(double promedioMin) {
        this.promedioMin = promedioMin;
    }

    public int getPorcentajeApoyo() {
        return porcentajeApoyo;
    }

    public void setPorcentajeApoyo(int porcentajeApoyo) {
        this.porcentajeApoyo = porcentajeApoyo;
    }
}