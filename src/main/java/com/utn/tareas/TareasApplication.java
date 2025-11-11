package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;

    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("\n=============================================");
        System.out.println("             INICIANDO PRUEBAS              ");
        System.out.println("=============================================");

        mensajeService.mostrarBienvenida();

        tareaService.imprimirConfiguracion();

        System.out.println("\n--- 3. TAREAS INICIALES ---");
        tareaService.listarTodasLasTareas().forEach(System.out::println);

        System.out.println("\n--- 4. AGREGANDO NUEVA TAREA ---");
        tareaService.agregarNuevaTarea("Revisar Profiles", Prioridad.ALTA);

        System.out.println("--- PRUEBA DE LÍMITE (Solo visible en DEV) ---");
        for (int i = 0; i < 7; i++) {
            tareaService.agregarNuevaTarea("Tarea " + i, Prioridad.BAJA);
        }
        tareaService.agregarNuevaTarea("Esta debe fallar en DEV", Prioridad.ALTA);

        System.out.println("\n--- 5. TAREAS PENDIENTES ---");
        tareaService.listarPendientes().forEach(System.out::println);

        System.out.println("\n--- 6. MARCAR TAREA ID 3 COMO COMPLETADA ---");
        tareaService.marcarComoCompletada(3L);

        System.out.println("\n--- 7. ESTADÍSTICAS ---");
        System.out.println(tareaService.obtenerEstadisticas());

        System.out.println("\n--- 8. TAREAS COMPLETADAS ---");
        tareaService.listarCompletadas().forEach(System.out::println);

        System.out.println("\n=============================================");
        mensajeService.mostrarDespedida();
        System.out.println("=============================================");
    }
}