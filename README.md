# 🃏 Memory Game — JavaFX

Juego de memoria "Buscar parejas" desarrollado en **Java con JavaFX** como tarea de programación del ciclo formativo **DAWD/DAMD** (curso 23/24).

> Autor: **Manuel Garrido Barragán**

---

## Descripción

Implementación del clásico juego de memoria en el que el jugador debe encontrar todas las parejas de cartas en un tablero 4×4. Las cartas están mezcladas aleatoriamente al comienzo de cada partida y se elige al azar uno de los tres conjuntos de imágenes disponibles.

---

## Características

- Tablero de **4×4** (16 cartas → 8 parejas).
- **3 conjuntos de cartas** seleccionables aleatoriamente: *escudos*, *personas* y *plantas*.
- Las cartas no coincidentes se voltean automáticamente tras **1,5 segundos**.
- **Contador de intentos** y **cronómetro** en tiempo real.
- **Música de fondo** en bucle durante la partida.
- **Efectos de sonido** para pareja encontrada, fallo, victoria y salida.
- Botones para **nueva partida** y **salir** del juego.
- Interfaz definida con **FXML** y estilos personalizados con **CSS**.

---

## Tecnologías

| Tecnología | Versión recomendada |
|---|---|
| Java | 11 o superior |
| JavaFX | 11 o superior |
| NetBeans | Cualquier versión moderna |

---

## Estructura del proyecto

```
src/tarea09/
├── Principal.java          # Punto de entrada, lanza la ventana JavaFX
├── JuegoMemoria.java       # Lógica del juego (tablero, barajado, validación)
├── MemoriaController.java  # Controlador FXML, gestiona UI y eventos
├── memoria.fxml            # Definición de la interfaz gráfica
├── estilos.css             # Hoja de estilos de la interfaz
└── assets/
    ├── cartas/             # Imágenes de las cartas (4 conjuntos)
    ├── interfaz/           # Imágenes de la interfaz (reverso, victoria...)
    └── sonidos/            # Archivos de audio (música y efectos)
```

---

## Cómo ejecutar

### Desde NetBeans
1. Abre el proyecto en **NetBeans**.
2. Asegúrate de tener configurado **JavaFX** en las bibliotecas del proyecto.
3. Ejecuta la clase `Principal`.

### Desde el `.jar` distribuible
```bash
cd dist
ejecutar.bat
```
> El script `ejecutar.bat` incluye las referencias necesarias al módulo JavaFX.

---

## Cómo se juega

1. Al iniciar, el tablero aparece con todas las cartas boca abajo.
2. Haz clic en una carta para voltearla.
3. Haz clic en una segunda carta para intentar encontrar su pareja.
   - ✅ **Coinciden:** las cartas desaparecen del tablero.
   - ❌ **No coinciden:** las cartas se voltean de nuevo tras 1,5 segundos.
4. Repite hasta encontrar las **8 parejas**.
5. Al completar el tablero se muestra el tiempo y los intentos empleados.

---

## Licencia

Proyecto académico — uso educativo.
