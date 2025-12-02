package com.christian.sistemagestionestudiantesoap.services;


import com.christian.sistemagestionestudiantesoap.modelos.Estudiantes;
import com.christian.sistemagestionestudiantesoap.modelos.Notas;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@WebService(endpointInterface = "com.christian.sistemagestionestudiantesoap.services.EstudianteService")
public class EstudianteServiceImplement implements EstudianteService {

    private static final List<Estudiantes> estudiantes = new ArrayList<>();
    private static final List<Notas> notasList = new ArrayList<>();
    private static final AtomicLong idGenerado = new AtomicLong(1);

    @WebMethod
    @Override
    public List<Estudiantes> listar() {
        return estudiantes;
    }

    @WebMethod
    @Override
    public Estudiantes estudiante(Estudiantes estudiante) {
        estudiante.setIdEstudiante(idGenerado.getAndIncrement());
        EstudianteServiceImplement.estudiantes.add(estudiante);
        return estudiante;
    }

    @WebMethod
    @Override
    public Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen) {

        Estudiantes estudiante = EstudianteServiceImplement.estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);

        if (estudiante == null) {
            return null;
        }

        double promedio = (n1 * 0.22) + (n2 * 0.22) + (n3 * 0.22) + (examen * 0.34);
        String estado;

        if (promedio >= 7.0) {
            estado = "APROBADO";
        } else if (promedio > 3.6 && promedio < 7.0) {
            estado = "SUPLETORIO";
        } else {
            estado = "REPROBADO";
        }

        Notas notas = new Notas();
        notas.setIdEstudinate(idEstudiante);
        notas.setNota1(n1);
        notas.setNota2(n2);
        notas.setNota3(n3);
        notas.setExamen(examen);
        notas.setPromedio(promedio);
        notas.setEstado(estado);

        notasList.removeIf(n -> n.getIdEstudinate().equals(idEstudiante));

        notasList.add(notas);
        return notas;
    }

    @WebMethod
    @Override
    public Estudiantes buscarPorId(Long id) {
        return estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(id))
                .findFirst()
                .orElse(null);
    }

    @WebMethod
    @Override
    public Notas obtenerNotas(Long idEstudiante) {
        return notasList.stream()
                .filter(n -> n.getIdEstudinate().equals(idEstudiante))
                .findFirst()
                .orElse(null);
    }
}
//aa