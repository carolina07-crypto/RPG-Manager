package com.rpg.vista;

import com.rpg.modelo.Personaje;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaConsola {
    private Scanner sc = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("\n╔══════════════════════════╗");
        System.out.println("║     ⚔  RPG MANAGER  ⚔    ║");
        System.out.println("╠══════════════════════════╣");
        System.out.println("║ 1. Ver personajes         ║");
        System.out.println("║ 2. Crear personaje        ║");
        System.out.println("║ 3. Simular combate        ║");
        System.out.println("║ 0. Salir                  ║");
        System.out.println("╚══════════════════════════╝");
        System.out.print("  Elige una opción: ");
        return leerEntero();
    }

    public void mostrarPersonajes(ArrayList<Personaje> lista) {
        System.out.println("\n═══ PERSONAJES ═══");
        if (lista.isEmpty()) {
            System.out.println("  (No hay personajes registrados)");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + lista.get(i));
        }
    }

    public Personaje pedirDatosPersonaje() {
        System.out.println("\n── Nuevo Personaje ──");
        System.out.print("  Nombre : "); String nombre = sc.nextLine();
        System.out.print("  Clase (Guerrero/Mago/Arquero): "); String clase = sc.nextLine();
        System.out.print("  Vida máxima: "); double vida = leerDecimal();
        System.out.print("  Ataque     : "); int atk = leerEntero();
        System.out.print("  Defensa    : "); int def = leerEntero();
        return new Personaje(0, nombre, clase, vida, atk, def);
    }

    public void mostrarMensaje(String msg) {
        System.out.println("  → " + msg);
    }

    public int pedirIndice(String prompt, int max) {
        System.out.print("  " + prompt + " (1-" + max + "): ");
        int n = leerEntero();
        return (n >= 1 && n <= max) ? n - 1 : -1;
    }

    public int leerEntero() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    public double leerDecimal() {
        try { return Double.parseDouble(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return 0.0; }
    }
}