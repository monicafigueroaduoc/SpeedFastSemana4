package com.duoc.gestor;

import com.duoc.modelo.Pedido;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * <p>
 *     Gestor de cola compartida que implementa el patrón <b>Productor - Consumidor</b>
 *     dentro del sistema SpeedFast.
 * </p>
 *
 * <p>
 *      La implementación se basa en {@link BlockingQueue} para coordinar de forma segura
 *      el acceso concurrente entre:
 *  </p>
 *
 *  <ul>
 *      <li>Productores: {@code GeneradorPedidos}</li>
 *      <i>Consumidores: {@code Repartidores}</i>
 *  </ul>
 *
 *  <p>
 *      El uso de {@link BlockingQueue} permite:
 *  </p>
 *  <ul>
 *      <li>Bloquear automáticamente al productor si la cola está llena</li>
 *      <li>Bloquear automáticamente al consumidor si la cola está vacía</li>
 *      <li>Evitar el uso explícito de {@code synchronized}</li>
 *      <li>Garantizar seguridad de hilos (thread-safe)</li>
 *  </ul>
 *
 *  <p>
 *      Esta clase no procesa pedidos, sólo gestiona su encolamiento y retiro,
 *      respetando el principio de responsabilidad única.
 *  </p>
 *
 * @author Monica Figueroa
 * version 1.0
 */

public class GestorColaPedidos {

    /**
     * <p>
     *     Cola bloqueante y segura para hilos que almacena los pedidos pendientes
     * de entrega.
     * </p>
     *
     * <p>
     *     Se utiliza {@link java.util.concurrent.ArrayBlockingQueue} por ser una
     *     implementación eficiente, acotada y adecuada para simulaciones controladas
     *     de concurrencia.
     * </p>
     */
    private final BlockingQueue<Pedido> colaPedidos;

    /**
     * <p>
     *     Constructor del gestor de cola de pedidos.
     * </p>
     *
     * <p>
     * Inicializa la cola compartida con una capacidad máxima definida, permitiendo
     * simular escenarios reales donde la capacidad del sistema es limitada..
     * </p>
     *
     * @param capacidad número máximo de pedidos que puede contener la cola.
     */
    public GestorColaPedidos(int capacidad) {
       this.colaPedidos = new ArrayBlockingQueue<>(capacidad);
    }

    /**
     * <p>
     * Agrega un pedido a la cola compartida (Productor).
     * </p>
     *
     * <p>
     *     Este método representa el rol de <b>Productor</b> dentro del patrón
     *     Productor - Consumidor. Si la cola ha alcanzado su capacidad máxima
     *     el hilo productor quedará bloqueado hasta que exista espacio disponible.
     * </p>
     *
     * @param pedido pedido que será agregado a la cola.
     */
    public void agregarPedido(Pedido pedido) {
        try {
            // Inserción bloqueante del pedido en la cola.
            colaPedidos.put(pedido);

            System.out.println("[Cola] Pedido #" + pedido.getIdPedido() + " agregado a la cola");

        } catch (InterruptedException e) {
            System.out.println("[Cola] Hilo productor interrumpido al agregar pedido");
        Thread.currentThread().interrupt();
        }
    }

    /**
     * <p>
     *     Obtiene y remueve un pedido de la cola (Consumidor).
 *     </p>
     *
 *     <p>
     *     Este método representa el rol de <b> Consumidor</b>. Si la cola se encuentra
     *     vacía el hilo quedará bloqueado hasta que un pedido sea agregado por un
     *     productor.
     * </p>
     *
     * @return pedido obtenido desde la cola.
     * @throws InterruptedException si el hilo es interrumpido durante la espera.
     */
    public Pedido tomarPedido() throws InterruptedException {
        try {
            return colaPedidos.take();
        } catch (InterruptedException e) {
            System.out.println("[cola] Hilo consumidor interrumpido al esperar pedido");
            throw e; // Se propaga para que Repartidor termine correctamente.
        }
    }

}
