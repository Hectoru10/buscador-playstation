package com.buscador.ejecutor;

import com.buscador.modelos.Producto;
import com.buscador.paginas.PaginaMercadoLibre;
import com.buscador.utilidades.Capturas;
import com.buscador.utilidades.GeneradorReporte;
import com.buscador.utilidades.PasoEjecutado;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.util.ArrayList;
import java.util.List;

public class Aplicacion {

    private WebDriver navegador;
    private Capturas capturas;
    private List<PasoEjecutado> pasosEjecutados;
    private List<String> productosEncontrados;

    public static void main(String[] args) {
        Aplicacion aplicacion = new Aplicacion();
        aplicacion.ejecutar();
    }

    public void ejecutar() {
        inicializar();

        try {
            PaginaMercadoLibre mercadoLibre = new PaginaMercadoLibre(navegador);

            ejecutarPaso("Abrir sitio web", () -> {
                mercadoLibre.abrir();
            });

            ejecutarPaso("Seleccionar México", () -> {
                mercadoLibre.seleccionarMexico();
            });

            ejecutarPaso("Buscar 'playstation 5'", () -> {
                mercadoLibre.buscar("playstation 5");
            });

            ejecutarPaso("Esperar inicio de sesión manual", () -> {
                mercadoLibre.esperarLoginManual();
            });

            ejecutarPaso("Filtrar por condición 'Nuevo'", () -> {
                mercadoLibre.filtrarPorNuevos();
            });

            ejecutarPaso("Iniciar sesión manualmente", () -> {
                mercadoLibre.esperarLoginManual();
            });

            ejecutarPaso("Resolver CAPTCHA manualmente", () -> {
                mercadoLibre.esperarCaptchaManual();
            });

            ejecutarPaso("Filtrar por ubicación 'CDMX'", () -> {
                mercadoLibre.filtrarPorCdmx();
            });

            ejecutarPaso("Ordenar por menor precio", () -> {
                mercadoLibre.ordenarPorMenorPrecio();
            });

            ejecutarPaso("Obtener nombre y precio de los primeros 5 productos", () -> {
                List<Producto> productos = mercadoLibre.obtenerPrimeros(5);
                productosEncontrados = new ArrayList<>();

                System.out.println("\n" + "=".repeat(60));
                System.out.println("🎮 RESULTADOS - TOP 5 PLAYSTATION 5 🎮");
                System.out.println("=".repeat(60));

                for (Producto producto : productos) {
                    String linea = producto.toString();
                    System.out.println(linea);
                    productosEncontrados.add(linea);
                }

                System.out.println("=".repeat(60) + "\n");
            });

            // Generar reporte final
            GeneradorReporte.generar(pasosEjecutados, productosEncontrados);

        } catch (Exception error) {
            System.err.println("Error durante la ejecución: " + error.getMessage());
            error.printStackTrace();

            // Agregar paso de error al reporte
            PasoEjecutado pasoError = new PasoEjecutado(pasosEjecutados.size() + 1, "ERROR GENERAL");
            pasoError.marcarComoFallido(error.getMessage(), null);
            pasosEjecutados.add(pasoError);

            GeneradorReporte.generar(pasosEjecutados, productosEncontrados);

        } finally {
            cerrarNavegador();
        }
    }

    private void inicializar() {
        System.out.println("Iniciando automatización de MercadoLibre...");

        // Configurar y abrir el navegador
        WebDriverManager.chromedriver().setup();


        ChromeOptions opciones = new ChromeOptions();
        opciones.addArguments("--start-maximized");
        opciones.addArguments("--disable-notifications");

        navegador = new ChromeDriver(opciones);
        capturas = new Capturas(navegador);
        pasosEjecutados = new ArrayList<>();
        productosEncontrados = new ArrayList<>();
    }

    private void ejecutarPaso(String nombrePaso, Runnable accion) {
        PasoEjecutado paso = new PasoEjecutado(pasosEjecutados.size() + 1, nombrePaso);

        try {
            System.out.println("📌 Ejecutando: " + nombrePaso);
            accion.run();

            // Esperar 1 segundo después del paso para estabilidad
            Thread.sleep(1000);

            String rutaCaptura = capturas.tomarCaptura(nombrePaso);
            paso.marcarComoExitoso(rutaCaptura);

            System.out.println("✅ " + nombrePaso + " - COMPLETADO");

        } catch (Exception error) {
            String rutaCaptura = capturas.tomarCaptura("ERROR_" + nombrePaso);
            paso.marcarComoFallido(error.getMessage(), rutaCaptura);
            System.err.println("❌ Error en " + nombrePaso + ": " + error.getMessage());
            // No lanzar excepción, continuar con el siguiente paso
            System.err.println("⚠️ Continuando con el siguiente paso...");
        } finally {
            pasosEjecutados.add(paso);
        }
    }

    private void cerrarNavegador() {
        if (navegador != null) {
            try {
                navegador.manage().deleteAllCookies();
                navegador.quit();
                System.out.println("🔒 Navegador cerrado");
            } catch (Exception ignora) {
                // La advertencia es normal al cerrar
            }
        }
    }
}