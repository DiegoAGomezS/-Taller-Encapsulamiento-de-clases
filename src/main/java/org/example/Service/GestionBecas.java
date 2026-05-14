package org.example.Service;

import org.example.Models.Estudiante;
import org.example.Models.Beca;
import org.example.Models.ResultadosBeca;
import org.example.Database.dataBase;

import java.util.Date;
import java.util.List;

public class GestionBecas implements Repository<ResultadosBeca> {

    private final List<ResultadosBeca> resultados;

    public GestionBecas() {
        this.resultados = dataBase.getInstance().getTable("ResultadosBecas");
    }

    public void procesarSolicitud(Estudiante estudiante, Beca beca) {
        try {
            double promedio = estudiante.getPromedioAcumulado();
            boolean esApto = beca.validarCriterios(promedio);

            String estadoFinal = esApto ? "APROBADA" : "RECHAZADA";
            String obs = esApto ? "Cumple con el promedio minimo requerido." : "No alcanza el promedio minimo.";

            ResultadosBeca nuevoResultado = new ResultadosBeca(
                    resultados.size() + 1,
                    new Date(),
                    estadoFinal,
                    obs
            );

            guardar(nuevoResultado);

            System.out.println("Solicitud procesada correctamente para: " + estudiante.getNombre());
            estudiante.mostrarDatos();

        } catch (Exception e) {
            System.err.println("Error en el procesamiento de la beca: " + e.getMessage());
        }
    }

    @Override
    public void guardar(ResultadosBeca entidad) {
        this.resultados.add(entidad);
    }

    @Override
    public ResultadosBeca buscarPorId(String id) {
        return resultados.stream()
                .filter(res -> String.valueOf(res.getIdResultado()).equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<ResultadosBeca> buscarTodos() {
        return List.copyOf(resultados);
    }
}