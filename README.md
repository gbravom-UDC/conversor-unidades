# conversor-unidades

Aplicación de consola (CLI) en Java para realizar conversiones entre unidades de medida, desarrollada con Git y GitHub como parte de la Actividad Práctica Colaborativa (Ejercicio 2: Conversor de Unidades) de la asignatura Introducción a la Ingeniería de Software, Universidad de Cartagena.

## Integrantes

- **gbravom-UDC** (Denilson Bravo Mejía): desarrollo completo de forma individual. Los compañeros invitados no aceptaron la invitación y no participaron en la implementación ni en las revisiones.

## Roles

- **Integrador y desarrollador único:** creación y configuración del repositorio público en GitHub, organización del código en `main`, creación de ramas `feature/*`, apertura y fusión de Pull Requests hacia `main`, redacción de documentación y preparación de evidencias.

## Funcionalidades

| # | Conversión | Método | Rama |
|---|------------|--------|------|
| 1 | Kilómetros a millas | `convertirKilometrosAMillas` | `feature/km-a-millas` |
| 2 | Celsius a Fahrenheit | `convertirCelsiusAFahrenheit` | `feature/celsius-a-fahrenheit` |
| 3 | Kilogramos a libras | `convertirKilogramosALibras` | `feature/kg-a-libras` |
| 4 | Centímetros a pulgadas | `convertirCentimetrosAPulgadas` | `feature/cm-pulgadas` |

## Estructura del proyecto

- `Main.java`: inicia la aplicación.
- `ConversorUnidades.java`: contiene la lógica de las conversiones.
- `ConversorUnidadesCli.java`: menú principal, captura de datos, validación básica y visualización de resultados.

## Instrucciones de ejecución

Requisito: tener instalado JDK 17 o superior.

1. Clona el repositorio (o descarga los archivos de la rama `main`):

```
git clone https://github.com/gbravom-UDC/conversor-unidades.git
cd conversor-unidades
```

2. Compila los archivos fuente:

```
javac -d out $(find src -name "*.java")
```

En Windows (PowerShell):

```
javac -d out (Get-ChildItem -Path src -Filter *.java -Recurse).FullName
```

3. Ejecuta la aplicación:

```
java -cp out Main
```

4. Usa el menú:

```
=== Conversor de Unidades ===

1. Kilómetros a millas
2. Celsius a Fahrenheit
3. Kilogramos a libras
4. Centímetros a pulgadas
5. Salir

Seleccione una opción:
```

Ejemplos de resultado esperado:

- 10 kilómetros equivalen a 6.21 millas
- 25 grados Celsius equivalen a 77 grados Fahrenheit
- 80 kilogramos equivalen a 176.37 libras
- 100 centímetros equivalen a 39.37 pulgadas

## Evidencias del flujo colaborativo

Todo el flujo se realizó desde la interfaz web de GitHub.

- **Repositorio público:** https://github.com/gbravom-UDC/conversor-unidades
- **Colaboradores:** se enviaron 3 invitaciones, que quedaron pendientes ("Pending Invite"); 0 colaboradores confirmados.
- **Ramas de funcionalidad:** `feature/km-a-millas`, `feature/celsius-a-fahrenheit`, `feature/kg-a-libras` y `feature/cm-pulgadas`.
- **Pull Requests fusionados en `main`:**
  - #1 `feature/km-a-millas` → `main` (módulo 1)
  - #2 `feature/celsius-a-fahrenheit` → `main` (módulo 2)
  - #3 `feature/kg-a-libras` → `main` (módulo 3)
  - #4 `feature/cm-pulgadas` → `main` (módulo 4)
- **Protección de `main`:** ruleset "Proteger main" configurado. Al no haber revisores disponibles, el PR #1 apareció con la revisión requerida pendiente.
- **Historial:** puede consultarse en la pestaña Commits de la rama `main`.
- **Demostración:** la ejecución del programa se entrega por separado en video.
