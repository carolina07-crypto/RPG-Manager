package com.rpg.modelo;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Item> items;
    private int             capacidadMax;

    public Inventario(int capacidad) {
        this.items        = new ArrayList<>();
        this.capacidadMax = capacidad;
    }

    public boolean agregar(Item item) {
        if (items.size() >= capacidadMax) {
            System.out.println("⚠ Inventario lleno!");
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean quitar(String nombre) {
        for (Item i : items) {
            if (i.getNombre().equalsIgnoreCase(nombre)) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public Item buscar(String nombre) {
        for (Item i : items) {
            if (i.getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return null;
    }

    public void listar() {
        if (items.isEmpty()) {
            System.out.println("  (inventario vacío)");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + items.get(i));
        }
    }

    public int getCantidad() { return items.size(); }
}