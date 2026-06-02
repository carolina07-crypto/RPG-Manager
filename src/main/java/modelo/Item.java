package com.rpg.modelo;

public class Item {
    private int    id;
    private String nombre;
    private String tipo;
    private int    valor;

    public Item(int id, String nombre, String tipo, int valor) {
        this.id     = id;
        this.nombre = nombre;
        this.tipo   = tipo;
        this.valor  = valor;
    }

    public int    getId()     { return id; }
    public String getNombre() { return nombre; }
    public String getTipo()   { return tipo; }
    public int    getValor()  { return valor; }

    @Override
    public String toString() {
        return String.format("%s [%s] +%d", nombre, tipo, valor);
    }
}
