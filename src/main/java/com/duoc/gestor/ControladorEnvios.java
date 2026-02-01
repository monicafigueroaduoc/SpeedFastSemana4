package com.duoc.gestor;

import com.duoc.interfaces.*;
import com.duoc.modelo.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *     Controlador principal del sistema de envíos "SpeedFast.
 *
 * <p>
 *    Administra la colección de pedidos disponibles, permite registrar
 *    las entregas realizadas y mostrar el historial por consola. y
 *    {@link Rastreable}, centralizando las acciones operativas del sistema.
 * </p>
 *
 * <p>
 *     Funcionalidades principales:
 *     <ul>
 *         <li>Registrar pedidos entregados en el historial.</li>
 *         <li>Despachar pedidos.</li>
 *         <li>Cancelar pedidos.</li>
 *         <li>Mostrar el historial de entregas.</li>
 *     </ul>
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class ControladorEnvios implements Despachable, Cancelable, Rastreable {

    /** Lista que almacena los pedidos ya entregados. */
    private List<Pedido> historial = new ArrayList<>();

    /**
     * <p>
     *     Constructor del controlador inicializando la lista de historial.
     *  <p/>
     *
     * @param gestor instancia de {@link GestorColaPedidos} aque podría ser utilizada
     * para acceder a la cola de pedidos.
     */
    public ControladorEnvios(GestorColaPedidos gestor) {
        this.historial = new ArrayList<>();
    }

    /**
     * <p>
     *     Muestra por consola un resumen del historial de entregas.
     * </p>
     *
     * <p>
     *     Cada pedido registrado en el historial se imprime con un resumen corto y
     *     luego se delega a {@link Pedido#verHistorial()} para más detalles.
     * </p>
     */
    @Override
    public void verHistorial() {
        System.out.println("\n=== REPORTE DE ENTREGAS SPEEDFAST ===");

        // Recorre todos los pedidos almacenados en el historial.
        for (Pedido pedido : historial) {
            System.out.println("- " + pedido.resumenCorto());

            // Llama al historial interno del pedido
            pedido.verHistorial();
        }
        System.out.println("==========================================");
    }


    /**
     * <p>
     *     Inicia el proceso de despacho de los pedidos.
     * </p>
     *
     * <p>
     *     Este método simula la acción con un mensaje por consola. En una
     *     implementación futura podría conctarse con la lógica del reparto.
     * </p>
     */
    @Override
    public void despachar() {

        System.out.println("\n[Controlador] Proceso de despacho iniciado.");
    }

    /** Cancela un pedido.*/
    @Override
    public void cancelar() {

        // Simulación de cancelación de pedido.
        System.out.println("\n[Controlador] Solicitud de cancelacion recibida.");
    }

    /**
     * <p>
     *     Registra un pedido como entregado agregándolo al historial.
     * </p>
     *
     * @param pedido pedido que ha sido engtregado y se agregará al
     * historial.
     */
    public void registrarEntrega(Pedido pedido) {
        historial.add(pedido);
    }
}

