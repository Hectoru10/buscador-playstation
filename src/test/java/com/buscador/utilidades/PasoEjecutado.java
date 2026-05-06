package com.buscador.utilidades;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasoEjecutadoTest {

    @Test
    void testCrearPaso() {
        PasoEjecutado paso = new PasoEjecutado(1, "Abrir sitio web");

        assertEquals(1, paso.obtenerNumero());
        assertEquals("Abrir sitio web", paso.obtenerNombre());
        assertFalse(paso.estadoExitoso());
        assertNull(paso.obtenerRutaImagen());
    }

    @Test
    void testMarcarComoExitoso() {
        PasoEjecutado paso = new PasoEjecutado(1, "Buscar producto");
        paso.marcarComoExitoso("reportes/evidencias/001_captura.png");

        assertTrue(paso.estadoExitoso());
        assertEquals("Paso completado correctamente", paso.obtenerDetalle());
        assertEquals("reportes/evidencias/001_captura.png", paso.obtenerRutaImagen());
    }

    @Test
    void testMarcarComoFallido() {
        PasoEjecutado paso = new PasoEjecutado(2, "Filtrar por nuevos");
        paso.marcarComoFallido("Elemento no encontrado", "reportes/evidencias/error.png");

        assertFalse(paso.estadoExitoso());
        assertEquals("Elemento no encontrado", paso.obtenerDetalle());
        assertEquals("reportes/evidencias/error.png", paso.obtenerRutaImagen());
    }

    @Test
    void testPasosDiferentes() {
        PasoEjecutado paso1 = new PasoEjecutado(1, "Paso 1");
        PasoEjecutado paso2 = new PasoEjecutado(2, "Paso 2");

        paso1.marcarComoExitoso("captura1.png");
        paso2.marcarComoFallido("Error", "captura2.png");

        assertTrue(paso1.estadoExitoso());
        assertFalse(paso2.estadoExitoso());
        assertNotEquals(paso1.obtenerDetalle(), paso2.obtenerDetalle());
    }
}