package com.buscador.modelos;

public class Producto {
    private final String nombre;
    private final String precio;
    private final int posicion;

    public Producto(String nombre, String precio, int posicion) {
        this.nombre = nombre;
        this.precio = precio;
        this.posicion = posicion;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public String obtenerPrecio() {
        return precio;
    }

    public int obtenerPosicion() {
        return posicion;
    }

    @Override
    public String toString() {
        return posicion + ". " + nombre + " - $" + precio;
    }
}