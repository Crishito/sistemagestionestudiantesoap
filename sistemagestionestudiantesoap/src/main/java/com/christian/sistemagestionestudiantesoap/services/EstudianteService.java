package com.christian.sistemagestionestudiantesoap.services;



import com.christian.sistemagestionestudiantesoap.modelos.Estudiantes;
import com.christian.sistemagestionestudiantesoap.modelos.Notas;
import jakarta.jws.WebService;
import java.util.List;

@WebService
public interface EstudianteService {
    List<Estudiantes> listar();

    Estudiantes estudiante(Estudiantes estudiantes);

    Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen);

    Estudiantes buscarPorId(Long id);

    Notas obtenerNotas(Long idEstudiante);
}