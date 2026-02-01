package com.duoc.app;

import com.duoc.gestor.ControladorEnvios;
import com.duoc.gestor.GestorColaPedidos;
import com.duoc.concurrencia.GeneradorPedidos;
import com.duoc.concurrencia.Repartidor;
import com.duoc.modelo.PedidoComida;
import com.duoc.modelo.PedidoEncomienda;
import com.duoc.modelo.PedidoExpress;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 *     Clase principal del sistema SpeedFast.
 * </p>
 *
 * <p>
 *     Esta clase es responsable de:
 * </p>
 * <ul>
 *     <li><b>Productor - Consumidor</b>: Implementado mediante
 *     {@link GeneradorPedidos} y {@link Repartidor} utilizando
 *     una cola bloqueante compartida.</li>
 *     <li><b>Template Method:</b> Procesamiento uniforme de pedidos.</li>
 *     <li><b>Gestión de hilos:</b> Uso de un pool de hilos fijo para optimizar
 *     el uso de recursos del sistema</li>
 * </ul>
 *
 * @author Monica Figueroa
 * @Version1.0
 */
public class Main {

    /**
     * <p>
     * Punto de entrada de la aplicación.
     * </p>
     *
     * <p> El flujo de ejecución sigue estos pasos:
     * 1. Inicialización de componentes compartidos.
     * 2. Configuración de repartidores con carga manual inicial.
     * 3. Inicio del procesamiento concurrente.
     * 4. Cierre controlado de recursos y generación de reportes.</p>
     *
     * @param args argumentos de la línea de comando (no utilizados)
     */
    public static void main(String[] args) {

        // ==============================
        // 1. Cola compartida del sistema
        // ==============================
        GestorColaPedidos gestor = new GestorColaPedidos(10);

        // ==============================
        // 2. Controlador de envíos
        // ==============================
        ControladorEnvios controlador = new ControladorEnvios(gestor);

        // ===============================
        // 3. Pool de hilos
        //================================
        ExecutorService  executor = Executors.newFixedThreadPool(4);


        // ===============================
        // 4. Repartidores
        // ===============================
        Repartidor r1 = new Repartidor("Rogelio Hernandez", gestor, controlador);
        Repartidor r2 = new Repartidor("Cecilia Matamala", gestor, controlador);
        Repartidor r3 = new Repartidor("Rafael Bravo", gestor, controlador);

        // ===============================
        // 5. Carga manual inicial
        // ===============================
        r1.recibirPedidoManual(new PedidoComida("M01",
                "Av. Las Rosa 1470", 2));
        r1.recibirPedidoManual(new PedidoExpress("M02",
                "Av. Manuel Rodriguez 780", 5));

        r2.recibirPedidoManual(new PedidoComida("M03",
                "Los Carrera 1890", 4));
        r2.recibirPedidoManual(new PedidoEncomienda("M04",
                "Av Paicavi 1250", 6, 3));

        r3.recibirPedidoManual(new PedidoExpress("M05",
                "Av Ohiggins 940", 3));
        r3.recibirPedidoManual(new PedidoComida("M06",
                "San Martin 520", 1));

        // ===================================
        // 6. Ejecutar consumidores
        // ===================================
        executor.execute(r1);
        executor.execute(r2);
        executor.execute(r3);

        // ====================================
        // 7. Ejecutar productor
        // ====================================
        executor.execute(new GeneradorPedidos(gestor));

        // ======================================
        // 8. Tiempo de simulación
        // ======================================
        try {
            Thread.sleep(10000); // Simulación activa por 10 segundos.
        } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        }

        // =======================================
        // 9. Cierre ordenado del sistema
        // =======================================
        executor.shutdown();

        try {
            executor.awaitTermination(2, TimeUnit.SECONDS);

        } catch (InterruptedException e) {
            executor.shutdownNow();
           Thread.currentThread().interrupt();
        }

        // =========================================
        // 10. Reporte final
        // =========================================
        controlador.verHistorial();

        System.out.println("[Main] Sistema SpeedFast finalizado");
    }
}

