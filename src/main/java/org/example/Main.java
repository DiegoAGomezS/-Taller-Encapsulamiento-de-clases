package org.example;

import org.example.Models.Estudiante;
import org.example.Models.Beca;
import org.example.Models.ResultadosBeca;
import org.example.Service.GestionBecas;

public class Main {
    public static void main(String[] args) {
        GestionBecas gestionBecas = new GestionBecas();

        Estudiante estudiante1 = new Estudiante(1, "Diego Gomez", 95.0, 450.0);
        Beca becaExcelencia = new Beca("Excelencia Academica", 90.0, 50);

        gestionBecas.procesarSolicitud(estudiante1, becaExcelencia);

        gestionBecas.buscarTodos().forEach(resultado -> {
            System.out.println("ID: " + resultado.getIdResultado() +
                    " | Estado: " + resultado.getEstado() +
                    " | Fecha: " + resultado.getFechaDecision());
        });

        Estudiante estudiante2 = new Estudiante(2, "Juan Perez", 82.0, 600.0);

        gestionBecas.procesarSolicitud(estudiante2, becaExcelencia);

        System.out.println("\n--- LISTADO FINAL DE LA BASE DE DATOS ---");
        gestionBecas.buscarTodos().forEach(System.out::println);
    }
}