
# Tecnomarket (Java / Eclipse / Maven)

**Tecnomarket** es una plataforma e‑Commerce de ejemplo, construida con Programación Orientada a Objetos y Patrones de Diseño en **Java 17**. Incluye flujo de compra con **carrito → pedido → pago**, validación de **inventario**, **excepciones de dominio**, **Observer** para actualizar stock tras el pago, **Factory** para creación de entidades y **Singleton** para configuración. Pruebas con **JUnit 5** y cobertura con **JaCoCo**.

## Tecnologías
- Java 17, Maven
- JUnit 5, JaCoCo
- Editor PlantUML (diagramas) https://editor.plantuml.com/

## Estructura
```
Tecnomarket/
  docs/
    screenshots/           # soportes de los diagramas de ejecucion

  src/
    main/java/com/tecnomarket/...
    test/java/com/tecnomarket/test/... (JUnit)
  pom.xml
  README.md
```

## Cómo ejecutar (Eclipse)
1. **Importar** como *Existing Maven Project*.
2. Ejecutar `com.tecnomarket.app.App`.
3. En la consola: se verán los resultados de los diferentes escenarios ejecutados.

## Pruebas y cobertura
```bash
mvn clean test
# abre target/site/jacoco/index.html
```
Incluye casos de: éxito de checkout, **stock insuficiente**, **pago fallido** y **transición inválida** de estados.


## Capturas sugeridas (añadidas en `docs/screenshots/`)
- `app_run.png`: consola ejecutando escenarios de transacciones.
- `uml_classes.png`, `uml_activity.png`, `uml_sequence.png`.

## Desafíos y soluciones
- **Validación de transiciones de estado**: se modeló una *tabla de transiciones* en `Pedido` y se añadieron pruebas específicas.
- **Sincronización de inventario**: se evitó acoplar el pedido al inventario usando **Observer**; el descuento ocurre solo tras `PAGADO`.
- **Simulación de fallos de pago**: se agregó `PagoTarjetaCredito(boolean forzarFallo)` para testear *paths* de error sin dependencias externas.
- **Montos monetarios**: se utilizó `BigDecimal` para evitar errores de precisión.

## Publicación en GitHub (pasos)
1. Crear un repositorio público en GitHub: `Tecnomarket`.
2. En la computadora:
   ```bash
   git clone <URL_DEL_REPO>
   cd Tecnomarket
   # Copiar dentro todo el contenido de esta carpeta (código, docs, pom.xml)
   git add .
   git commit -m "Proyecto Tecnomarket - versión académica"
   git push origin main
   ```
3. En el README del repo, mantener las capturas dentro de `docs/screenshots/` para una revisión rápida.

## Referencias (APA)
- Fowler, M. (2004). *UML Distilled*. Addison‑Wesley.
- Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). *Design Patterns*. Addison‑Wesley.
- Larman, C. (2004). *Applying UML and Patterns*. Prentice Hall.
- Pressman, R. S. (2010). *Software Engineering: A Practitioner's Approach*. McGraw‑Hill.
- Sommerville, I. (2016). *Software Engineering* (10th ed.). Pearson.
