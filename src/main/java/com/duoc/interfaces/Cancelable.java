package com.duoc.interfaces;

/**
 * <p>
 *     Define el comportamiento de cancelación de pedidos dentro del sistema.
 * </p>
 *
 * <p> Permite anular un pedido identificado por su código o identificador.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public interface Cancelable {
    /**
     * <p>
     * Cancela un pedido a partir de su identificador.
     * </p>
     */
    void cancelar();
}
