package com.duoc.modelo;

/**
 * <p>
 *     Enum que representa la prioridad lógica de un pedido dentro del
 *     sistema SpeedFast.
 * </p>
 *
 * <p>
 *     La prioridad se define a nivel de dominio y no en la estructura de datos,
 *     permitiendo mantener la cola FIFO y reflejar la urgencia del pedido en su
 *     procesamiento.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public enum PrioridadPedido {
    ALTA,
    MEDIA,
    BAJA
}
