package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public TareaRepository() {
        tareas.add(new Tarea(nextId.getAndIncrement(), "Configurar Spring Initializr", true, Prioridad.ALTA));
        tareas.add(new Tarea(nextId.getAndIncrement(), "Implementar TareaRepository", false, Prioridad.ALTA));
        tareas.add(new Tarea(nextId.getAndIncrement(), "Leer documentación de Spring Boot", false, Prioridad.BAJA));
        tareas.add(new Tarea(nextId.getAndIncrement(), "Crear TareaService", false, Prioridad.MEDIA));
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(nextId.getAndIncrement());
            tareas.add(tarea);
        } else {
            buscarPorId(tarea.getId()).ifPresent(t -> {
                tareas.remove(t);
                tareas.add(tarea);
            });
        }
        return tarea;
    }

    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public void eliminarPorId(Long id) {
        tareas.removeIf(t -> t.getId().equals(id));
    }
}