# Reto Técnico - Serenity BDD + Screenplay (Java 17)

## Cómo ejecutar
1. Requisitos: Java 17 y Gradle 7.5+ instalados.
2. Ejecuta:
   ```bash
   gradle clean test
   ```
3. Reporte:
   - Abre `target/site/serenity/index.html`.

## Notas sobre los escenarios
- Los escenarios 1 y 2 seleccionan fechas en el calendario dentro del iframe.
- El escenario 3: la demo de JQuery UI **permite** tipear manualmente en el campo.
  Para alinear con el objetivo del reto, validamos que el valor final **no quede** con texto manual
  y que al seleccionar desde el calendario el campo adopta un valor con formato `MM/dd/yyyy`.
