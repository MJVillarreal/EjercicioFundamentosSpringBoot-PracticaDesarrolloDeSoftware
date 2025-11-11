package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String nombreAplicacion;
    @Value("${app.max-tareas}")
    private int maxTareas;
    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;


    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public void imprimirConfiguracion() {
        System.out.println("--- Configuración de la Aplicación ---");
        System.out.println("Nombre: " + nombreAplicacion);
        System.out.println("Límite Máximo de Tareas: " + maxTareas);
        System.out.println("Mostrar Estadísticas: " + (mostrarEstadisticas ? "SI" : "NO"));
        System.out.println("-------------------------------------");
    }

    public Tarea agregarNuevaTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.obtenerTodas().size() >= maxTareas) {
            System.err.println("ERROR: Se ha superado el límite máximo de " + maxTareas + " tareas permitidas.");
            return null;
        }

        Tarea nuevaTarea = new Tarea(null, descripcion, false, prioridad);
        System.out.println("Tarea agregada: " + descripcion);
        return tareaRepository.guardar(nuevaTarea);
    }

    public List<Tarea> listarTodasLasTareas() {
        return tareaRepository.obtenerTodas();
    }

    public List<Tarea> listarPendientes() {
        return tareaRepository.obtenerTodas().stream()
                .filter(t -> !t.isCompletada())
                .collect(Collectors.toList());
    }

    public List<Tarea> listarCompletadas() {
        return tareaRepository.obtenerTodas().stream()
                .filter(Tarea::isCompletada)
                .collect(Collectors.toList());
    }

    public boolean marcarComoCompletada(Long id) {
        return tareaRepository.buscarPorId(id).map(tarea -> {
            tarea.setCompletada(true);
            tareaRepository.guardar(tarea);
            System.out.println("Tarea ID " + id + " marcada como completada.");
            return true;
        }).orElseGet(() -> {
            System.err.println("Error: Tarea ID " + id + " no encontrada para marcar como completada.");
            return false;
        });
    }

    public String obtenerEstadisticas() {
        if (!mostrarEstadisticas) {
            return "Estadísticas: La visualización está deshabilitada en la configuración actual.";
        }

        long total = tareaRepository.obtenerTodas().size();
        long completadas = listarCompletadas().size();
        long pendientes = listarPendientes().size();

        return String.format(
                "Estadísticas de Tareas:\n - Total: %d\n - Completadas: %d\n - Pendientes: %d",
                total, completadas, pendientes
        );
    }
}