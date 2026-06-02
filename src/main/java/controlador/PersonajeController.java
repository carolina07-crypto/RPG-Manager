package com.rpg.controlador;

import com.rpg.dao.PersonajeDAO;
import com.rpg.modelo.Personaje;
import com.rpg.vista.VistaConsola;

import java.util.ArrayList;

public class PersonajeController {
    private PersonajeDAO  dao   = new PersonajeDAO();
    private VistaConsola  vista = new VistaConsola();

    public void listarPersonajes() {
        ArrayList<Personaje> lista = dao.listarTodos();
        vista.mostrarPersonajes(lista);
    }

    public void crearPersonaje() {
        Personaje nuevo = vista.pedirDatosPersonaje();
        boolean ok = dao.insertar(nuevo);
        vista.mostrarMensaje(ok ? "¡Personaje creado!" : "Error al crear personaje.");
    }

    public void simularCombate() {
        ArrayList<Personaje> lista = dao.listarTodos();
        if (lista.size() < 2) {
            vista.mostrarMensaje("Necesitas al menos 2 personajes para combatir.");
            return;
        }
        vista.mostrarPersonajes(lista);
        int i1 = vista.pedirIndice("Elige al HÉROE",   lista.size());
        int i2 = vista.pedirIndice("Elige al ENEMIGO", lista.size());

        if (i1 < 0 || i2 < 0 || i1 == i2) {
            vista.mostrarMensaje("Selección inválida.");
            return;
        }

        Personaje heroe   = lista.get(i1);
        Personaje enemigo = lista.get(i2);

        System.out.println("\n⚔  COMBATE: " + heroe.getNombre()
                         + " VS " + enemigo.getNombre());
        System.out.println("─".repeat(40));

        int ronda = 1;
        while (heroe.estaVivo() && enemigo.estaVivo()) {
            System.out.println("\n  Ronda " + ronda + ":");
            heroe.recibirDano(enemigo.getAtaque());
            if (!heroe.estaVivo()) break;
            enemigo.recibirDano(heroe.getAtaque());
            ronda++;
        }

        System.out.println("\n" + "─".repeat(40));
        if (heroe.estaVivo()) {
            System.out.println("🏆 ¡VICTORIA! " + heroe.getNombre() + " gana!");
        } else {
            System.out.println("💀 DERROTA. " + enemigo.getNombre() + " gana.");
        }

        dao.actualizarVida(heroe.getId(),   heroe.getVida());
        dao.actualizarVida(enemigo.getId(), enemigo.getVida());
    }
}