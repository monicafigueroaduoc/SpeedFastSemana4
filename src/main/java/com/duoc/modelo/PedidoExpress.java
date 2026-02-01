package com.duoc.modelo;

/**
 * <p>
 *     Representa un pedido de tipo express dentro del sistema de entregas.
 *     Este tipo de pedido prioriza el tiempo de entrega.
 * </p>
 *
 * <p>
 *     Sobrescribe los métodos definidos en {@link Pedido} para adaptar el comportamiento
 *     específico de este tipo de pedido.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class PedidoExpress extends Pedido {

    /**
     * <p>
     *     Constructor de un pedido de tipo express con sus datos básicos.
     * </p>
     *
     * @param idPedido identificador del pedido.
     * @param direccion direccion de la entrega.
     * @param distanciaKm distancia estimada en kilómetros.
     */
    public PedidoExpress(String idPedido, String direccion, double distanciaKm) {
        super(idPedido, direccion, distanciaKm);
        this.prioridad = PrioridadPedido.ALTA;
    }

    /**
     * <p>
     *     Realiza la asignación automática de un repartidor para un pedido express.
     * </p>
     *
     * <p>
     *     Este método sobrescribe la declaración del método {@link Pedido#asignarRepartidor()},
     *     permitiendo aplicar polimorfismo.
     * </p>
     */
    @Override
    protected void asignarRepartidor() {

        // Simulación del proceso de asignación automática para entrega urgente.
        System.out.println("Asignando repartidor...");
        System.out.println("-> Repartidor mas cercano con disponibilidad inmediata encontrado");
    }

    /**
     * <p>
     *     Sobrescribe la versión sobrecargada de asignación manual de repartidor.
     *     Se delega al comportamiento común del padre, manteniendo el polimorfismo
     *     y permitiendo futuras extensiones sin modificar la clase base.
     * </p>
     */
    @Override
    public void asignarRepartidor(String nombre) {

        super.asignarRepartidor(nombre); // Guarda el nombre en el padre.
    }

    /**
     * <p>
     *     Calcula el tiempo estimado de entrega para un pedido express.
     * </p>
     *
     * <p>
     *     El método sobrescribe la declaración del método {@link Pedido#calcularTiempoEntrega()},
     *     permitiendo aplicar polimorfismo durante la ejecución del procesamiento del pedido.
     * </p>
     *
     * @return tiempo estimado de entrega.
     */
    @Override
    protected double calcularTiempoEntrega() {

        // Tiempo base fijo más recargo adicional si la distancia supera los 5 kilómetros.
        return (10 + (distanciaKm > 5.0 ? 5 : 0));
    }
}

