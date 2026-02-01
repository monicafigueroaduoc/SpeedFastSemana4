package com.duoc.concurrencia;

import com.duoc.gestor.GestorColaPedidos;
import com.duoc.modelo.*;


import java.util.Random;

/**
 * <p>
 *     Hilo productor encargado de generar pedidos y agregarlos a la cola compartida
 *     del sistema SpeedFast.
 * </p>
 *
 * <p>
 *     Implementa el rol de <b>Productor</b> dentro del patrón <b>Productor - Consumidor.</b>,
 *     siendo responsable únicamente de crear pedidos y encolarlos para su posterior
 *     procesamiento.
 * </p>
 *
 * <p>
 *     No procesa ni entrega pedidos, esta responsabilidad corresponde exclusivamente a los
 *     consumidores ({@code Repartidor})
 * </p>
 *
 * @author Monica Figueroa
 * @Version 1.0
 */
public class GeneradorPedidos implements Runnable {

    /** Gestor de la cola compartida donde se encolan los pedidos generados.*/
    private GestorColaPedidos gestor;

    /**
     * <p>
     *     Constructor del generador de pedidos.
     * </p>
     *
     * @param gestor gestor de la cola compartida del sistema.
     */
    public GeneradorPedidos(GestorColaPedidos gestor) {

        this.gestor = gestor;
    }

    /**
     * <p>
     *     Genera pedidos simulados y los agrega a la cola compartida, respetando
     *     el patrón Productor-Consumidor.
     * </p>
     *
     * <p>
     *     Cada pedido es creado utilizando las subclases concretas de {@code Pedido},
     *     permitiendo que el flujo definido por el patrón Template Method se ejecute
     *     posteriormente en los consumidores.
     * </p>
     */
    @Override
    public void run() {

        System.out.println("[Generador] Iniciando generación de pedidos...");

        // Generación de pedidos simulados.
        gestor.agregarPedido(new PedidoComida("101",
                "Av. Las Rosas 1470", 5));
        gestor.agregarPedido(new PedidoEncomienda("102",
                "Los Carrera 1890", 10, 5));
        gestor.agregarPedido(new PedidoExpress("103",
                "Av. Manuel Rodriguez 780", 7));

        System.out.println("[Generador] Todos los pedidos fueron enviados a la cola");
    }
}
