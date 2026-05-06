package com.buscador.utilidades;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Capturas {

    private final WebDriver navegador;
    private final String directorioCapturas = "reportes/evidencias/";
    private int contadorPaso = 0;

    public Capturas(WebDriver navegador) {
        this.navegador = navegador;
        crearDirectorioSiNoExiste();
    }

    private void crearDirectorioSiNoExiste() {
        File directorio = new File(directorioCapturas);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }

    public String tomarCaptura(String nombrePaso) {
        contadorPaso++;

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        String nombreArchivo = String.format("%03d_%s_%s.png", contadorPaso, nombrePaso.replace(" ", "_"), timestamp);
        String rutaCompleta = directorioCapturas + nombreArchivo;

        try {
            File captura = ((TakesScreenshot) navegador).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(captura, new File(rutaCompleta));
            System.out.println("Captura guardada: " + rutaCompleta);
            return rutaCompleta;
        } catch (IOException error) {
            System.err.println("Error al tomar captura: " + error.getMessage());
            return null;
        }
    }
}