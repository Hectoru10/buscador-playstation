package com.buscador.utilidades;

public class PasoEjecutado {

    private final int numero;
    private final String nombre;
    private boolean exitoso;
    private String detalle;
    private String rutaImagen;

    public PasoEjecutado(int numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
        this.exitoso = false;
        this.detalle = "";
        this.rutaImagen = null;
    }

    public void marcarComoExitoso(String rutaImagen) {
        this.exitoso = true;
        this.detalle = "Paso completado correctamente";
        this.rutaImagen = rutaImagen;
    }

    public void marcarComoFallido(String detalleError, String rutaImagen) {
        this.exitoso = false;
        this.detalle = detalleError;
        this.rutaImagen = rutaImagen;
    }

    public int obtenerNumero() {
        return numero;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public boolean estadoExitoso() {
        return exitoso;
    }

    public String obtenerDetalle() {
        return detalle;
    }

    public String obtenerRutaImagen() {
        return rutaImagen;
    }
}