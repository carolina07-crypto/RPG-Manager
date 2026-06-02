package com.rpg.rpgmanager;

import com.rpg.controlador.PersonajeController;
import com.rpg.vista.VistaConsola;

public class RPGManagerApp {
    public static void main(String[] args) {
        PersonajeController ctrl  = new PersonajeController();
        VistaConsola        vista = new VistaConsola();
        int opcion;

        do {
            opcion = vista.mostrarMenuPrincipal();
            switch (opcion) {
                case 1 -> ctrl.listarPersonajes();
                case 2 -> ctrl.crearPersonaje();
                case 3 -> ctrl.simularCombate();
                case 0 -> vista.mostrarMensaje("¡Hasta pronto, aventurero!");
                default -> vista.mostrarMensaje("Opción no válida.");
            }
        } while (opcion != 0);
    }
}