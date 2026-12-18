# CarFactory-Fide

## Descripción del proyecto

CarFactory-Fide es un videojuego desarrollado en Java que simula la administración y operación de una fábrica de vehículos. El jugador debe gestionar materiales, seleccionar pedidos, organizar líneas de producción y administrar sus recursos económicos para cumplir las metas establecidas en tres fábricas.

El juego presenta una dificultad progresiva y permite al jugador competir por ascensos dentro de una estructura jerárquica empresarial hasta alcanzar el puesto de Gerente General.

## Objetivo general

Desarrollar una aplicación de escritorio en Java que permita simular el funcionamiento de una fábrica de vehículos mediante la administración de recursos, producción de automóviles, cumplimiento de pedidos y gestión económica, aplicando estructuras de datos implementadas manualmente.

## Características principales

- Tres fábricas con diferentes metas económicas.
- Generación de pedidos de vehículos.
- Administración de materiales y recursos.
- Tres líneas de producción simultáneas.
- Cintas transportadoras con capacidades diferentes según la fábrica.
- Gestión de materiales desechados y cálculo de pérdidas económicas.
- Registro de ganancias por vehículos fabricados.
- Sistema de ascensos mediante un árbol jerárquico.
- Interfaz gráfica para interactuar con el juego.

## Metas económicas

| Fábrica | Meta económica |
|---|---:|
| Fábrica 1 | $90,000 |
| Fábrica 2 | $125,000 |
| Fábrica 3 | $275,000 |

## Vehículos disponibles

- Sedán de lujo.
- Pickup de alta gama.
- Maquinaria pesada.
- Superdeportivo.

## Estructuras de datos implementadas

El proyecto utiliza estructuras de datos desarrolladas manualmente:

- **Lista enlazada:** administra colecciones de elementos.
- **Cola:** controla los materiales de las cintas transportadoras.
- **Pila:** administra los materiales desechados.
- **Árbol binario:** representa el sistema jerárquico de ascensos.
- **Nodos:** permiten enlazar y organizar los elementos de las estructuras.

## Tecnologías utilizadas

- Java.
- Java Swing.
- Apache NetBeans.
- Git y GitHub.

## Organización del proyecto

El código fuente está organizado en los siguientes paquetes:

- **Estructuras:** contiene las implementaciones de las estructuras de datos.
- **Modelo:** contiene las clases que representan los elementos del juego.
- **Logica:** administra las reglas, procesos y funcionamiento del juego.
- **Vista:** contiene las ventanas y elementos de la interfaz gráfica.
- **Pruebas:** contiene clases destinadas a realizar pruebas.

## Ejecución del proyecto

1. Descargar o clonar el repositorio.
2. Abrir el proyecto en Apache NetBeans.
3. Configurar un JDK compatible con el proyecto.
4. Ejecutar la clase principal `main.java`.


