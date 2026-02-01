package com.duoc.interfaces;

/**
 * <p>
 *     Define el comportamiento de despacho dentro del sitema de envíos.
 * </p>
 *
 * <p>
 *     Las clases que implementan esta interfaz deben proporcionar una
 *     implementación que permita iniciar o ejecutar el proceso de despacho.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public interface Despachable {
    /**
     * <p>
     *     Inicia el proceso de despacho de pedidos.
     * </p>
     */
    void despachar();
}
