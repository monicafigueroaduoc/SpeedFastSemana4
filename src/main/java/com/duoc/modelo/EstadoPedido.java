package com.duoc.modelo;

/**
 * <p>
 * Representa los estados posibles de un pedido dentro del sistema SpeedFast.
 * El uso de Enum evita estados anválidos y mejora la mantenibilidad del sistema.
 * </p>
 *
 * @author Monica figueroa
 * Version 1.0
 */
public enum EstadoPedido {
    PENDIENTE,
    EN_REPARTO,
    ENTREGADO,
    CANCELADO

}
