package com.duoc.interfaces;

/**
 * <p>
 * Define el comportamiento de visualización de historial dentro del sistema.
 * </p>
 *
 * <p>
 *     Permite desacoplar la forma en que se muestra el historial de pedidos,
 *     facilitando futuras extensiones del sistema.
 * </p>
 */
public interface Rastreable {

    /** Muestra o visualiza el historial de pedidos. */
    void verHistorial();
}

