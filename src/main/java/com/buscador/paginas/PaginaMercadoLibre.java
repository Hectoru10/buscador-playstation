package com.buscador.paginas;

import com.buscador.modelos.Producto;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PaginaMercadoLibre {

    private final WebDriver navegador;
    private final WebDriverWait espera;

    private final By cajaBusqueda = By.cssSelector("input.nav-search-input");
    private final By botonBuscar = By.cssSelector("button.nav-search-btn");

    private final By filtroNuevos = By.xpath("//a[@title='Nuevo' and contains(@href, '/nuevo/')]");
    private final By filtroCdmx = By.xpath("//a[contains(@href, 'state:DF') or contains(text(), 'Distrito Federal')]");
    private final By ordenarMenorPrecio = By.xpath("//span[contains(text(),'Menor precio')]//ancestor::li");

    private final By tarjetasProducto = By.cssSelector("ol.ui-search-layout__item");
    private final By tituloProducto = By.cssSelector("a.poly-component__title");
    private final By precioProducto = By.cssSelector(".andes-money-amount__fraction");

    public PaginaMercadoLibre(WebDriver navegador) {
        this.navegador = navegador;
        this.espera = new WebDriverWait(navegador, Duration.ofSeconds(20));
    }

    public void abrir() {
        navegador.get("https://www.mercadolibre.com/");
        pausa(2000);
    }

    public void seleccionarMexico() {
        try {
            List<WebElement> opcionesMexico = navegador.findElements(By.xpath(
                    "//a[contains(@href, 'mercadolibre.com.mx')] | " +
                            "//button[contains(text(),'MX')]"
            ));

            if (!opcionesMexico.isEmpty()) {
                opcionesMexico.get(0).click();
                pausa(2000);
                System.out.println("✅ País cambiado a México");
            }
        } catch (Exception error) {
            System.out.println("ℹ️ Ya estamos en México");
        }
    }

    public void buscar(String termino) {
        try {
            Thread.sleep(3000);

            WebElement buscador = espera.until(ExpectedConditions.presenceOfElementLocated(cajaBusqueda));
            buscador.clear();
            buscador.sendKeys(termino);

            WebElement boton = navegador.findElement(botonBuscar);
            ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", boton);

            Thread.sleep(3000);
            System.out.println("✅ Búsqueda realizada: " + termino);
        } catch (Exception error) {
            System.err.println("❌ Error en búsqueda: " + error.getMessage());
        }
    }

    public void filtrarPorNuevos() {
        try {
            Thread.sleep(3000);

            List<WebElement> filtrosNuevo = navegador.findElements(filtroNuevos);

            if (!filtrosNuevo.isEmpty()) {
                ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", filtrosNuevo.get(0));
                Thread.sleep(3000);
                System.out.println("✅ Filtro 'Nuevos' aplicado");
            } else {
                System.err.println("⚠️ No se encontró el filtro 'Nuevo'");
            }
        } catch (Exception error) {
            System.err.println("⚠️ Error al filtrar por Nuevos: " + error.getMessage());
        }
    }

    public void filtrarPorCdmx() {
        try {
            Thread.sleep(2000);

            List<WebElement> filtrosCdmx = navegador.findElements(filtroCdmx);

            if (!filtrosCdmx.isEmpty()) {
                ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", filtrosCdmx.get(0));
                Thread.sleep(3000);
                System.out.println("✅ Filtro 'CDMX' aplicado");
            } else {
                System.err.println("⚠️ No se encontró el filtro CDMX");
            }
        } catch (Exception error) {
            System.err.println("⚠️ Error al filtrar por CDMX: " + error.getMessage());
        }
    }

    public void ordenarPorMenorPrecio() {
        try {
            Thread.sleep(2000);

            // Buscar botón de ordenar
            List<WebElement> botonOrdenar = navegador.findElements(By.cssSelector(".andes-dropdown__trigger"));
            if (!botonOrdenar.isEmpty()) {
                ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", botonOrdenar.get(0));
                Thread.sleep(1500);

                // Seleccionar "Menor precio"
                List<WebElement> menorPrecio = navegador.findElements(ordenarMenorPrecio);
                if (!menorPrecio.isEmpty()) {
                    ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", menorPrecio.get(0));
                    Thread.sleep(3000);
                    System.out.println("✅ Ordenado por menor precio");
                }
            }
        } catch (Exception error) {
            System.err.println("⚠️ Error al ordenar: " + error.getMessage());
        }
    }

    public void esperarCaptchaManual() {
        String urlActual = navegador.getCurrentUrl();

        if (urlActual.contains("captcha")) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("⚠️  CAPTCHA DETECTADO - RESUÉLVELO MANUALMENTE");
            System.out.println("⚠️  Tienes 60 segundos para hacer clic en 'No soy un robot'");
            System.out.println("=".repeat(60) + "\n");

            for (int i = 60; i > 0; i--) {
                System.out.print("\rEsperando " + i + " segundos...");
                pausa(1000);

                urlActual = navegador.getCurrentUrl();
                if (!urlActual.contains("captcha")) {
                    System.out.println("\n✅ CAPTCHA resuelto! Continuando...\n");
                    pausa(2000);
                    return;
                }
            }
            System.out.println("\n⏰ Tiempo agotado, continuando...\n");
        }
    }

    public List<Producto> obtenerPrimeros(int cantidad) {
        List<Producto> productos = new ArrayList<>();

        try {
            System.out.println("\n🔍 Buscando productos...");
            Thread.sleep(5000);

            // LISTA DE POSIBLES SELECTORES PARA PROBAR
            String[][] posiblesSelectores = {
                    // Productos individuales
                    {"ol.ui-search-layout__item", "Lista de items"},
                    {"li.ui-search-layout__item", "Item individual"},
                    {"div.ui-search-result__content", "Contenedor resultado"},
                    {"div.ui-search-card__content", "Tarjeta de producto"},
                    {"div.andes-card", "Tarjeta andes"},

                    // Otros patrones comunes
                    {"[data-testid='search-result']", "Data testid"},
                    {".poly-card", "Poly card"},
                    {"div.ui-search-layout__item", "Div item"}
            };

            List<WebElement> tarjetas = new ArrayList<>();
            String selectorUsado = "";

            // Probar cada selector hasta encontrar uno que funcione
            for (String[] selector : posiblesSelectores) {
                try {
                    List<WebElement> encontrados = navegador.findElements(By.cssSelector(selector[0]));
                    if (!encontrados.isEmpty()) {
                        tarjetas = encontrados;
                        selectorUsado = selector[0] + " (" + selector[1] + ")";
                        System.out.println("✅ Selector encontrado: " + selectorUsado);
                        System.out.println("   Elementos: " + tarjetas.size());
                        break;
                    }
                } catch (Exception e) {
                    // Continuar con siguiente selector
                }
            }

            // Si no encontramos con CSS, buscar por XPath genérico
            if (tarjetas.isEmpty()) {
                System.out.println("🔍 Buscando con XPath genérico...");
                List<WebElement> xPathElements = navegador.findElements(By.xpath(
                        "//div[contains(@class,'item') or contains(@class,'product') or contains(@class,'result')]"
                ));

                for (WebElement elem : xPathElements) {
                    // Verificar si tiene título y precio
                    if (!elem.findElements(By.cssSelector("h2, h3, .title")).isEmpty() &&
                            !elem.findElements(By.cssSelector("[class*='price']")).isEmpty()) {
                        tarjetas.add(elem);
                    }
                }
                if (!tarjetas.isEmpty()) {
                    selectorUsado = "XPath genérico con título+precio";
                    System.out.println("✅ Encontrados " + tarjetas.size() + " productos por XPath");
                }
            }

            if (tarjetas.isEmpty()) {
                System.out.println("❌ No se encontraron productos. Mostrando estructura de la página:");

                // Mostrar algunos elementos para debug
                List<WebElement> listaItems = navegador.findElements(By.cssSelector("[class*='item']"));
                System.out.println("Elementos con 'item' en clase: " + listaItems.size());
                if (listaItems.size() > 0) {
                    System.out.println("Primer elemento: " + listaItems.get(0).getTagName() +
                            " class='" + listaItems.get(0).getAttribute("class") + "'");
                }

                List<WebElement> resultados = navegador.findElements(By.cssSelector("[class*='result']"));
                System.out.println("Elementos con 'result' en clase: " + resultados.size());

                return productos;
            }

            int limite = Math.min(cantidad, tarjetas.size());
            System.out.println("Procesando " + limite + " productos...");

            for (int posicion = 0; posicion < limite; posicion++) {
                try {
                    WebElement tarjeta = tarjetas.get(posicion);

                    // Buscar título - múltiples opciones
                    String titulo = "";
                    String[] selectoresTitulo = {
                            "h2", "h3", ".poly-component__title", ".ui-search-item__title",
                            "[class*='title']", "a[class*='title']"
                    };

                    for (String sel : selectoresTitulo) {
                        try {
                            WebElement elem = tarjeta.findElement(By.cssSelector(sel));
                            String texto = elem.getText();
                            if (!texto.isEmpty()) {
                                titulo = texto;
                                break;
                            }
                        } catch (Exception e) {}
                    }

                    // Si no hay título, buscar cualquier enlace grande
                    if (titulo.isEmpty()) {
                        List<WebElement> enlaces = tarjeta.findElements(By.cssSelector("a"));
                        for (WebElement enlace : enlaces) {
                            String texto = enlace.getText();
                            if (texto.length() > 20 && texto.contains("PlayStation") || texto.contains("PS5")) {
                                titulo = texto;
                                break;
                            }
                        }
                    }

                    // Buscar precio
                    String precio = "";
                    String[] selectoresPrecio = {
                            ".andes-money-amount__fraction", ".poly-price__current",
                            "[class*='price']", ".ui-search-price__second-line .andes-money-amount__fraction"
                    };

                    for (String sel : selectoresPrecio) {
                        try {
                            WebElement elem = tarjeta.findElement(By.cssSelector(sel));
                            String texto = elem.getText();
                            if (!texto.isEmpty()) {
                                precio = texto;
                                break;
                            }
                        } catch (Exception e) {}
                    }

                    if (!titulo.isEmpty() && !precio.isEmpty()) {
                        productos.add(new Producto(titulo, precio, posicion + 1));
                        System.out.println("✅ Producto " + (posicion + 1) + ": " +
                                titulo.substring(0, Math.min(50, titulo.length())) + " - $" + precio);
                    } else if (!titulo.isEmpty()) {
                        System.out.println("⚠️ Producto " + (posicion + 1) + ": " + titulo + " - sin precio");
                    }

                } catch (Exception error) {
                    System.err.println("⚠️ Error extrayendo producto " + (posicion + 1));
                }
            }

            System.out.println("📊 Total productos extraídos: " + productos.size());

        } catch (Exception error) {
            System.err.println("❌ Error general: " + error.getMessage());
        }

        return productos;
    }

    public void esperarLoginManual() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🔐 MERCADOLIBRE SOLICITA INICIAR SESIÓN");
        System.out.println("Para filtrar por 'Nuevos' necesitas una cuenta.");
        System.out.println("Por favor, inicia sesión MANUALMENTE en el navegador.");
        System.out.println("El programa esperará 60 segundos.");
        System.out.println("=".repeat(60) + "\n");

        for (int i = 60; i > 0; i--) {
            System.out.print("\rEsperando " + i + " segundos para que inicies sesión...");
            pausa(1000);

            // Verificar si ya inició sesión (la URL cambió)
            String url = navegador.getCurrentUrl();
            if (!url.contains("/login") && !url.contains("/auth") && !url.contains("cuenta") && url.contains("mercadolibre")) {
                System.out.println("\n✅ Sesión iniciada! Continuando...\n");
                pausa(2000);
                return;
            }

            // También verificar si ya no está en la página de login
            String titulo = navegador.getTitle();
            if (titulo != null && !titulo.contains("Ingresa") && !titulo.contains("Login")) {
                System.out.println("\n✅ Página de login superada! Continuando...\n");
                pausa(2000);
                return;
            }
        }
        System.out.println("\n⏰ Tiempo agotado, continuando sin login...\n");
    }



    private void pausa(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
        }
    }
}