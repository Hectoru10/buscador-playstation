# Buscador PlayStation 5 - MercadoLibre

## 📋 Descripción
Proyecto de automatización que busca "playstation 5" en MercadoLibre México, filtra por productos nuevos y ubicación CDMX (No existe una opción de ubicación para filtrar), ordena por menor precio y extrae los primeros 5 productos con su nombre y precio.

## 🛠️ Tecnologías
- Java 11+
- Selenium WebDriver 4.15
- WebDriverManager
- Maven
- JUnit 5

## 📁 Estructura del proyecto

buscador-playstation/
├── src/main/java/com/buscador/
│ ├── ejecutor/Aplicacion.java # Clase principal (punto de entrada)
│ ├── paginas/PaginaMercadoLibre.java # Page Object de MercadoLibre
│ ├── modelos/Producto.java # Modelo de datos
│ └── utilidades/ # Utilidades
│ ├── Capturas.java # Toma capturas de pantalla
│ ├── GeneradorReporte.java # Genera reporte HTML
│ └── PasoEjecutado.java # Registro de cada paso
├── reportes/ # Carpeta generada en ejecución
│ ├── evidencias/ # Capturas de pantalla
│ └── reporte.html # Reporte de ejecución
├── pom.xml
└── README.md


## 🚀 Cómo ejecutar

### Requisitos previos
- Java 11 o superior
- Maven instalado
- Google Chrome instalado

### Ejecución
```bash
mvn clean compile exec:java

Resultados
Consola: Muestra los 5 productos con precios

Reporte HTML: reportes/reporte.html (abrir en navegador)

Evidencias: reportes/evidencias/ (captura por cada paso)

📋 Pasos automatizados
Abrir MercadoLibre

Seleccionar México

Buscar "playstation 5"

Filtrar por condición "Nuevos"

Filtrar por ubicación "CDMX"

Ordenar por menor precio

Extraer nombre y precio de los primeros 5 productos

Generar reporte HTML con evidencias

📝 Notas técnicas
MercadoLibre implementa sistemas anti-bot (CAPTCHA, login obligatorio)

Los filtros avanzados pueden requerir autenticación manual

La lógica de automatización está completamente implementada según el ejercicio