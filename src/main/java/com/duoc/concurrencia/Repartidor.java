package com.duoc.concurrencia;

import com.duoc.gestor.ControladorEnvios;
import com.duoc.gestor.GestorColaPedidos;
import com.duoc.modelo.Pedido;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <p>
 *     Representa un repartidor dentro del sistema SpeedFast.
 * </p>
 *
 * <p>
 *     La clase {@code Repartidor} actúa como <b>Consumidor</b> dentro del patrón
 *     Productor - Consumidor, obteniendo pedidos desde una cola compartida
 *     ({@link GestorColaPedidos}) y gestionando su entrega de forma secuencial.
 * </p>
 *
 * <p>
 *     Cada repartidor posee una lista propia de pedidos asignados, la cual puede
 *     ser inicializada desde la clase {@code Main} según las instrucciones de la actividad,
 *     y posteriormente ampliada con pedidos consumidos desde la cola.
 * </p>
 *
 * <p>
 *     La entrega de pedidos se simula mediante pausas aleatorias utilizando
 *     {@link Thread#sleep(long)}, permitiendo observar el comportamiento concurrente
 *     del sistema.
 * </p>
 *
 * @author Monica Figueroa
 * @Version 1.0
 */
public class Repartidor implements Runnable {

    /**
     * Nombre identificador del repartidor.
     */
    private String nombre;

    /**
     * <p>
     * Lista de pedidos asignados al repartidor.
     * </p>
     *
     * <p>
     * Esta lista representa los pedidos que el repartidor debe entregar de manera
     * secuencial. Puede contener pedidos asignados inicialmente y pedidos obtenidos
     * dinámicamente desde la cola compartida.
     * </p>
     */
    private List<Pedido> pedidosAsignados;

    /**
     * <p>
     * Gestor de la cola compartida que permite obtener pedidos pendientes.
     * </p>
     *
     * <p>
     * Este objeto implementa el buffer del patrón Productor - Consumidor.
     * </p>
     */
    private GestorColaPedidos gestor;

    private ControladorEnvios controlador;

    /**
     * Generador de valores aleatorios utilizado para simular el tiempo de entrega.
     */
    private Random random = new Random();

    /**
     *
     * <p>
     * Constructor del repartidor.
     * </p>
     *
     * <p>
     * Inicializa el repartidor con un nombre, una lista de pedidos asignados y
     * una referencia al gestor de la cola compartida.
     * </p>
     *
     * @param nombre nombre del repartidor.
     * @param gestor gestor de la cola compartida del sistema.
     */
    public Repartidor(String nombre, GestorColaPedidos gestor,
                      ControladorEnvios controlador) {
        this.nombre = nombre;
        this.gestor = gestor;
        this.controlador = controlador;
        this.pedidosAsignados = new ArrayList<>();
    }

    public void recibirPedidoManual(Pedido pedido) {
        pedido.asignarRepartidor(this.nombre);
        this.pedidosAsignados.add(pedido);
    }

    /**
     * <p>
     * Método principal de ejecución del hilo repartidor.
     * </p>
     *
     * <p>
     * El repartidor inicia su turno entregando los pedidos previamente asignados y,
     * posteriormente, continúa consumiendo pedidos desde la cola compartida mientras
     * el hilo no sea interrumpido.
     * </p>
     *
     * <p>
     * Este comportamiento permite integrar pedidos asignados manualmente con el patrón
     * Productor - Consumidor.
     * </p>
     */
    @Override
    public void run() {
        System.out.println("[Repartidor " + nombre + "] Inicia su turno");

        try {
            // 1. Primero entrega los pedidos que le fueron asignados manualmente.
            if (!pedidosAsignados.isEmpty()) {
                System.out.println("[Repartidor " + nombre + "] Procesando carga inicial...");
                entregarPedidos();
            }
            // 2. Luego entra al bucle de consumo de la cola compartida.
            while (!Thread.currentThread().isInterrupted()) {

                // 3. Consumo de un nuevo pedido desde la cola compartida.
                Pedido pedido = gestor.tomarPedido();

                // Si el hilo es interrumpido mientras espera, finaliza su ejecución.
                if (pedido != null) {
                    pedido.asignarRepartidor(nombre);
                    pedidosAsignados.add(pedido);
                    entregarPedidos();
                }

            }
        } catch (InterruptedException e) {
            // Restablece el estado de interrupción del hilo.
            Thread.currentThread().interrupt();
        } finally {

            System.out.println("[Repartidor " + nombre + "] Finaliza su turno");
        }
    }

    /**
     * <p>
     * Ejecuta la entrega secuencial de los pedidos asignados al repartidor.
     * </p>
     *
     * <p>
     * Cada pedido se procesa utilizando el patrón Template Method definido
     * en la clase {@link Pedido}, garantizando un flujo de procesamiento
     * uniforme.
     * </p>
     *
     * <p>
     * El tiempo de entrega se simula mediante una pausa aleatoria para representar
     * el traslado físico del repartidor.
     * </p>
     *
     * @throws InterruptedException si el hilo es interrumpido durante la simulación.
     *
     */
    private void entregarPedidos() throws InterruptedException {

        // Copia defensiva para evitar problemas al modificar la lista original.
        List<Pedido> copiaPedidos = new ArrayList<>(pedidosAsignados);
        for (Pedido pedido : copiaPedidos) {

            System.out.println("[Repartidor " + nombre + "] Iniciando entrega: "
                    + pedido.getIdPedido());

            // Procesa el pedido aplicando el Template Method.
            pedido.procesarPedido();

            // Simulación del tiempo de entrega.
            Thread.sleep(random.nextInt(3000) + 2000);

            controlador.registrarEntrega(pedido);

            System.out.println("[Repartidor " + nombre + "] Pedido #"
                    + pedido.getIdPedido() + " finalizado");
        }

        // Limpia la lista una vez entregados todos los pedidos.
        pedidosAsignados.clear();
    }
}

