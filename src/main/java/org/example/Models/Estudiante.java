package org.example.Models;

public class Estudiante {
    private int idEstudiante;
    private String nombre;
    private double promedioAcumulado;
    private double ingresosMensuales;


    public Estudiante(int id, String nombre, double promedio) {
        this.idEstudiante = id;
        this.nombre = nombre;
        setPromedioAcumulado(promedio);
    }

    public Estudiante(int id, String nombre, double promedio, double ingresos) {
        this(id, nombre, promedio);
        this.ingresosMensuales = ingresos;
    }

    public void setPromedioAcumulado(double promedio) {
        if (promedio < 0 || promedio > 100) {
            throw new IllegalArgumentException("Promedio inválido."); // Evita estados inválidos
        }
        this.promedioAcumulado = promedio;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedioAcumulado() {
        return promedioAcumulado;
    }

    public double getIngresosMensuales() {
        return ingresosMensuales;
    }

    public void setIngresosMensuales(double ingresosMensuales) {
        this.ingresosMensuales = ingresosMensuales;
    }

    public void mostrarDatos() {
        System.out.println("========== PERFIL DEL ESTUDIANTE ==========");
        System.out.println("ID: " + this.idEstudiante);
        System.out.println("Nombre Completo: " + this.nombre);
        System.out.printf("Promedio Acumulado: %.2f%%\n", this.promedioAcumulado);
        String nivelSocioeconomico = (this.ingresosMensuales < 500) ? "Prioritario" : "Regular";
        System.out.println("Nivel Socioeconómico: " + nivelSocioeconomico);
    }
}