package com.rpg.modelo;

public class Personaje {
    private int        id;
    private String     nombre;
    private String     clase;
    private int        nivel;
    private double     vida;
    private double     vidaMaxima;
    private int        ataque;
    private int        defensa;
    private Inventario inventario;

    private static final String[] CLASES_VALIDAS =
        {"Guerrero", "Mago", "Arquero"};

    public Personaje(int id, String nombre, String clase,
                     double vidaMax, int ataque, int defensa) {
        this.id         = id;
        this.nombre     = nombre;
        this.nivel      = 1;
        this.vidaMaxima = vidaMax;
        this.vida       = vidaMax;
        this.ataque     = ataque;
        this.defensa    = defensa;
        this.inventario = new Inventario(10);
        setClase(clase);
    }

    public int        getId()         { return id; }
    public String     getNombre()     { return nombre; }
    public String     getClase()      { return clase; }
    public int        getNivel()      { return nivel; }
    public double     getVida()       { return vida; }
    public double     getVidaMaxima() { return vidaMaxima; }
    public int        getAtaque()     { return ataque; }
    public int        getDefensa()    { return defensa; }
    public Inventario getInventario() { return inventario; }

    public void setVida(double v) {
        if      (v < 0)          this.vida = 0;
        else if (v > vidaMaxima) this.vida = vidaMaxima;
        else                     this.vida = v;
    }

    public void setNivel(int n) {
        if      (n < 1)  this.nivel = 1;
        else if (n > 50) this.nivel = 50;
        else             this.nivel = n;
    }

    public void setClase(String c) {
        for (String valida : CLASES_VALIDAS) {
            if (valida.equalsIgnoreCase(c)) {
                this.clase = valida;
                return;
            }
        }
        System.out.println("⚠ Clase inválida: " + c + " → se asigna Guerrero");
        this.clase = "Guerrero";
    }

    public void recibirDano(int dano) {
        int danoReal = Math.max(1, dano - this.defensa);
        setVida(this.vida - danoReal);
        System.out.printf("  💥 %s recibe %d de daño. HP: %.0f/%.0f%n",
            nombre, danoReal, vida, vidaMaxima);
    }

    public void curar(double cantidad) {
        setVida(this.vida + cantidad);
        System.out.printf("  💊 %s curado. HP: %.0f/%.0f%n",
            nombre, vida, vidaMaxima);
    }

    public boolean estaVivo() { return this.vida > 0; }

    public void mostrarEstado() {
        int pct    = (int)((vida / vidaMaxima) * 100);
        int rellen = pct / 10;
        String barra  = "#".repeat(rellen) + ".".repeat(10 - rellen);
        String estado;
        if      (pct <= 0)  estado = "MUERTO";
        else if (pct <= 25) estado = "CRÍTICO";
        else if (pct <= 50) estado = "HERIDO";
        else if (pct <= 75) estado = "ESTABLE";
        else                estado = "SALUDABLE";
        System.out.printf("[%s] %s Nv%d | [%s] %d%% - %s%n",
            clase, nombre, nivel, barra, pct, estado);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s Nv%d | HP:%.0f/%.0f | ATK:%d DEF:%d",
            clase, nombre, nivel, vida, vidaMaxima, ataque, defensa);
    }
}