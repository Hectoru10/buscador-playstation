package com.buscador.modelos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void testCrearProducto() {
        Producto producto = new Producto("PlayStation 5", "14999", 1);

        assertEquals("PlayStation 5", producto.obtenerNombre());
        assertEquals("14999", producto.obtenerPrecio());
        assertEquals(1, producto.obtenerPosicion());
    }

    @Test
    void testToString() {
        Producto producto = new Producto("PlayStation 5", "14999", 1);

        String esperado = "1. PlayStation 5 - $14999";
        assertEquals(esperado, producto.toString());
    }

    @Test
    void testProductoConDiferentesPosiciones() {
        Producto producto1 = new Producto("Producto A", "100", 1);
        Producto producto2 = new Producto("Producto B", "200", 2);

        assertEquals(1, producto1.obtenerPosicion());
        assertEquals(2, producto2.obtenerPosicion());
        assertNotEquals(producto1.toString(), producto2.toString());
    }
}