package com.buscador.utilidades;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GeneradorReporte {

    public static void generar(List<PasoEjecutado> pasos, List<String> productosEncontrados) {
        String contenidoHtml = construirHtml(pasos, productosEncontrados);

        try {
            Files.write(Paths.get("reportes/reporte.html"), contenidoHtml.getBytes());
            System.out.println("Reporte generado: reportes/reporte.html");
        } catch (IOException error) {
            System.err.println("Error al generar reporte: " + error.getMessage());
        }
    }

    private static String construirHtml(List<PasoEjecutado> pasos, List<String> productosEncontrados) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='es'>\n");
        html.append("<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <title>Reporte - Buscador PlayStation 5</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial, sans-serif; margin: 20px; background: #f0f0f0; }\n");
        html.append("        .contenedor { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; }\n");
        html.append("        h1 { color: #1a1a1a; border-bottom: 3px solid #ffe600; padding-bottom: 10px; }\n");
        html.append("        .paso { margin: 20px 0; border: 1px solid #ddd; border-radius: 8px; overflow: hidden; }\n");
        html.append("        .paso-titulo { background: #f9f9f9; padding: 10px 15px; font-weight: bold; border-bottom: 1px solid #ddd; }\n");
        html.append("        .paso-contenido { padding: 15px; display: flex; gap: 20px; flex-wrap: wrap; }\n");
        html.append("        .paso-imagen { flex: 1; min-width: 300px; }\n");
        html.append("        .paso-imagen img { max-width: 100%; border-radius: 5px; border: 1px solid #ccc; }\n");
        html.append("        .paso-estado { display: inline-block; padding: 5px 10px; border-radius: 4px; }\n");
        html.append("        .exitoso { background: #d4edda; color: #155724; }\n");
        html.append("        .fallido { background: #f8d7da; color: #721c24; }\n");
        html.append("        .productos { background: #e8f4f8; padding: 15px; border-radius: 8px; margin-top: 20px; }\n");
        html.append("        .productos h2 { color: #0066b3; }\n");
        html.append("        .producto-item { padding: 8px; border-bottom: 1px solid #ddd; font-family: monospace; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");

        html.append("<div class='contenedor'>\n");
        html.append("    <h1>📊 Reporte de Automatización - MercadoLibre</h1>\n");
        html.append("    <p><strong>Fecha ejecución:</strong> ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))).append("</p>\n");
        html.append("    <p><strong>Producto buscado:</strong> PlayStation 5</p>\n");

        for (PasoEjecutado paso : pasos) {
            html.append("<div class='paso'>\n");
            html.append("    <div class='paso-titulo'>📌 Paso ").append(paso.obtenerNumero()).append(": ").append(paso.obtenerNombre()).append("</div>\n");
            html.append("    <div class='paso-contenido'>\n");

            String rutaImagen = paso.obtenerRutaImagen();
            if (rutaImagen != null && new java.io.File(rutaImagen).exists()) {
                String rutaRelativa = rutaImagen.replace("reportes/", "");
                html.append("        <div class='paso-imagen'><img src='").append(rutaRelativa).append("' alt='").append(paso.obtenerNombre()).append("'></div>\n");
            }

            html.append("        <div>\n");
            String claseEstado = paso.estadoExitoso() ? "exitoso" : "fallido";
            String textoEstado = paso.estadoExitoso() ? "✅ EXITOSO" : "❌ FALLIDO";
            html.append("            <div class='paso-estado ").append(claseEstado).append("'>").append(textoEstado).append("</div>\n");

            if (paso.obtenerDetalle() != null) {
                html.append("            <p><strong>Detalle:</strong> ").append(paso.obtenerDetalle()).append("</p>\n");
            }

            html.append("        </div>\n");
            html.append("    </div>\n");
            html.append("</div>\n");
        }

        html.append("<div class='productos'>\n");
        html.append("    <h2>🎮 Top 5 Productos - PlayStation 5</h2>\n");
        for (String producto : productosEncontrados) {
            html.append("    <div class='producto-item'>").append(producto).append("</div>\n");
        }
        html.append("</div>\n");

        html.append("</div>\n");
        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }
}