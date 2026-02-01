# Sistema de Gestión de Pedidos SpeedFast

Proyecto desarrollado en Java que simula un sistema de gestión de pedidos para una empresa de despacho.
Esta versión evoluciona el sistema previo integrando **Programación multihilo (concurrencia)**, el patrón `Productor-Consumidor`y sincronización de recursos compartidos.
La aplicación demuestra cómo gestionar múltiples repartidores procesando pedidos simultáneamente desde una cola compartida, manteniendo la integridad de los datos y el orden en la salida por consola.
---

## Descripción del proyecto

El sistema SpeedFast ahora opera en un entorno multihilo:
- Productores: Un generador de pedidos que alimenta una cola compartida.
- Consumidores: Múltiples hilos de repartidores que toman pedidos de la cola, los procesan y los entregan.
- Gestión de pedidos: Se mantiene la especialización para Comida, Encomienda y Express, aplicando validaciones específicas.

A través de una arquitectura robusta, el sistema utiliza un **ExecutorService** para administrar el ciclo de vida de los hilos y garantiza que el historial de entregas sea consistente mediante colecciones sincronizadas.

---

## Objetivos del proyecto

- **Implementar Concurrencia**: Uso de `Thread`, `Runnable`, y `ExecutorService`para la ejecución paralela.
- **Patrón Productor-Consumidor**: Gestión de una cola de pedidos para desacoplar la generación de la entrega.
- **Sincronización**: Aplicar bloques `Synchronized`y colecciones `thread-safe`para evitar condiciones de carrera.
- **Patrón Template Method**: Estandarizar el flujo de procesamiento de pedidos en un entorno concurrente.
- **Documentación**: Mantener el estándar profesional con Javadoc detallado.

---

### Conceptos aplicados
- Multihilos.
- Sincronización de hilos (Thread-Safety).
- Pool de hilos (Executor Service).
- Patrón Productor-consumidor.
- Patrón Template Method.
- Interfaces y clases abstractas.
- Colecciones sincronizadas.

---

## Justificación técnica del diseño

### 1. Eficiencia y paralelismo

- `Contribución:` El paso de una ejecución secuancial a una concurrente permite que múltiples pedidos se procesen al mismo tiempo.
- `Impacto:`Se reduce drásticamente el tiempo de inactividad del sistema, simulando un entorno logístico real donde varios operadores trabajan en paralelo.
### 2. Sincronización y robustez
- `Contribución:` Se implementó **Collections.synchronizedList** y bloques `synchronized`en métodos críticos (como el de impresión).
- `Impacto`: SE evita el caos en la consola (mensajes mezclados) y se previenen errores de memoria al acceder al historial desde múltiples hilos simultáneamente.
### 3. Gestión de recursos
- `Contribución:` Uso de **ExecutorService** con un pool de hilos fijos.
- `Impacto:` El sistema es más estable al no crear hilos ilimitados, permitiendo un cierre ordenado de la aplicación mediante `shutdown()` y `awaitTermination()`.


## Estructura del proyecto
```SpeedFastSemana4
├ .idea/
├ .mvn/
├ docs/
├ src/
|  └ main/
|     ├ java/
|     |  └ com.duoc/
|     |     ├ app/
|     |     |  └ Main.java
|     |     ├ concurrencia/
|     |     |  ├ GeneradorPedidos.java
|     |     |  └ Repartidor.java
|     |     ├ gestor/
|     |     |  ├ ControladorEnvios.java
|     |     |  └ GestorColaPedidos.java
|     |     ├ interfaces/
|     |     |  ├ Cancelable.java
|     |     |  ├ Despachable.java
|     |     |  └ Rastreable.java
|     |     ├ modelo/
|     |     |  ├  EstadoPedido.java
|     |     |  ├  Pedido.java
|     |     |  ├ PedidoComida.java
|     |     |  ├ PedidoEncomienda.java
|     |     |  ├ PedidoExpress.java
|     |     |  └ PrioridadPedido.java
├ test/
├ target/
├ .gitignore
├ pom.xml
└ README.md
```

## Instrucciones para clonar y ejecutar el proyecto
1. Clonar el repositorio desde GitHub.
```bash
Git clone [https://github.com/monicafigueroaduoc/SpeedFastSemana4.git]
```
2. Abre el proyecto en IntelliJ IDEA.
3. Ejecutar la clase com.duoc.app.Main
4. La aplicación se ejecutará por consola, mostrando:
- La carga de dos pedidos manuales por repartidor.
- El flujo concurrente de pedidos generados aleatoriamente.
- El cierre ordenado del sistema tras la simulación.
- El **Reporte final consolidado con todos los pedidos en estado **[ENTREGADO]**.

## Autor del proyecto
_**Nombre completo:** Mónica Figueroa
_**Sección:** 2
_**Analista Programador Computacional**

