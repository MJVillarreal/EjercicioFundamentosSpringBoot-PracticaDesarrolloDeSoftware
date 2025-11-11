package com.utn.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Override
    public void mostrarBienvenida() {
        System.out.println("\nBienvenido al Sistema de Tareas de Desarrollo");
        System.out.println("Perfil activo: DEV - Máx. tareas: 10. Listos para debuggear (DEBUG level log).");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("Saliendo del entorno de desarrollo.");
    }
}