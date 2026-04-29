# AplicacionRuleta

Aplicación desktop desarrollada en Java que simula la operativa de una mesa de ruleta con dos perfiles de usuario:

- `Crupier`: crea, administra y opera una mesa.
- `Jugador`: se une a mesas habilitadas, realiza apuestas y consulta resultados e historial.

La aplicación contempla apertura y cierre de mesas, apuestas por tipo, sorteo, pago, liquidación de rondas y actualización de la interfaz en función del estado de la mesa.

## Tecnologías utilizadas

- `Java 17`
- `Java Swing`
- `Maven`
- `PowerShell` para scripts de ejecución local

## Funcionalidades principales

- Login de crupieres y jugadores
- Apertura y cierre de mesas
- Unión de jugadores a mesas disponibles
- Apuestas de tipo:
  - directa
  - color
  - docena
- Sorteo de ruleta con distintos efectos
- Pago y liquidación de apuestas
- Historial de rondas y estadísticas de juego

## Patrones de diseño aplicados

### MVC

La aplicación está organizada con separación entre modelo, vista y controlador:

- `Modelo`: clases del dominio como `Mesa`, `Ronda`, `Apuesta`, `Jugador`, `Crupier`
- `Vista`: interfaces de vista y ventanas Swing encargadas de la presentación de la información
- `Controlador`: clases responsables de coordinar la interacción entre la vista y el dominio

### Fachada

`Sistema.Fachada` centraliza el acceso a los subsistemas principales de la aplicación y simplifica la comunicación entre capas.

### Observer

`Observable` y `Observador` se utilizan para notificar cambios de estado y mantener sincronizadas las vistas del jugador y del crupier.

### Strategy

Se utiliza para encapsular comportamientos variables del juego:

- Estrategias de agregado de apuestas
- Estrategias para definir el efecto del sorteo

### Factory

Las apuestas se crean mediante fábricas concretas según el tipo seleccionado en la ruleta.

### Service Locator

Se utiliza para resolver qué fábrica y qué estrategia corresponde aplicar según el tipo de apuesta.

## Requisitos

- Java 17 instalado
- Maven (opcional si se utiliza un IDE)

## Cómo ejecutar la aplicación

### Desde un IDE

El proyecto puede abrirse y ejecutarse en:

- `IntelliJ IDEA`
- `Eclipse`
- `NetBeans`
- `VS Code` con soporte para Java

Pasos:

1. Abrir la carpeta raíz del proyecto AplicacionRuleta
2. Seleccionar `JDK 17` como versión de Java del proyecto
3. Ejecutar la clase principal `inicio.Inicio`

### Desde consola

Desde la raíz del repositorio:

```powershell
powershell -ExecutionPolicy Bypass -File .\AplicacionRuleta\run.ps1
```

Ese comando compila el proyecto y abre la aplicación.

### Notas para ejecución en IntelliJ IDEA

Si el IDE no reconoce la clase principal o no aparece la opción de ejecución:

- Verificar que la carpeta `src` esté marcada como "Sources Root"
  (Click derecho sobre `src` → Mark Directory as → Sources Root)

- Si el proyecto no carga correctamente, asegurarse de importar el `pom.xml` como proyecto Maven
  (Click derecho en `pom.xml` → Add as Maven Project)

## Tests

El proyecto incluye pruebas de dominio en la carpeta `test`.

Se pueden ejecutar:

- Desde un IDE, corriendo la clase `TestRunner`
- Desde consola:

```powershell
powershell -ExecutionPolicy Bypass -File .\AplicacionRuleta\test.ps1
```

## Datos de acceso de prueba

Estos usuarios se cargan automáticamente al iniciar la aplicación.

### Crupieres

- `101 / aaa`
- `102 / bbb`
- `103 / ccc`

### Jugadores

- `201 / aaa`
- `202 / bbb`
- `203 / ccc`
- `204 / ddd`
- `205 / eee`
