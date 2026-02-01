package com.duoc.modelo;

/**
 * <p>
 *     Representa un pedido de encomienda dentro del sistema de entregas. Este
 *     tipo de pedido incorpora el atributo adicional {@code pesoKg}, el cual
 *     influye directamente en el tiempo estimado de entrega.
 * </p>
 *
 * <p>
 *     Sobrescribe los métodos definidos en {@link Pedido} para adaptar el
 *     comportamiento específico de este tipo de pedido.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class PedidoEncomienda extends Pedido {

    /** Peso de la encomienda expresado en kilogramos. */
    private double pesoKg;

    /**
     * <p>
     *     Constructor de un pedido de encomienda con sus datos básicos y peso asociado.
     * </p>
     *
     * @param idPedido identificador de pedido.
     * @param direccion dirección de entrega.
     * @param distanciaKm distancia estimada en kilometros.
     * @param pesoKg peso de la encomienda en kilogramos.
     */
    public PedidoEncomienda(String idPedido, String direccion,
                            double distanciaKm, double pesoKg) {
        super(idPedido, direccion, distanciaKm);
        this.pesoKg = pesoKg;
        this.prioridad = PrioridadPedido.BAJA;
    }

    /**
     * <p>
     * Realiza la asignación automática de un repartidor para un pedido de encomienda.
     * </p>
     *
     * <p>
     *     Este método sobrescribe la declaración del método {@link Pedido#asignarRepartidor()},
     *     permitiendo aplicar polimorfismo durante la ejecución del procesamiento del pedido.
     * </p>
     */
    @Override
    protected void asignarRepartidor() {
        // Simulación del proceso de asignación automática.
        System.out.println("Asignando repartidor...");
        System.out.println("Validando peso y embalaje...OK");

    }

    /**
     * <p>
     *     Sobrescribe la versión sobrecargada de asignación manual de repartidor.
     *     Se delega al comportamiento común del padre, manteniendo polimorfismo y
     *     permitiendo futuras extensiones sin modificar la clase base.
     * </p>
     * @param nombre nombre del repartidor asignado manualmente.
     */
    @Override
    public void asignarRepartidor(String nombre) {

        super.asignarRepartidor(nombre); // Guarda el nombre en el padre.
    }

    /**
     * <p>
     *     Calcula el tiempo estimado de entrega considerando la distancia recorrida y el peso
     *     de la encomienda.
     * </p>
     *
     * @return tiempo estimado de entrega en minutos.
     */
    @Override
    protected double calcularTiempoEntrega() {

        // Cálcuo del tiempo considerando distancia y peso.
        return (20 + (1.5 * distanciaKm + (0.5 * pesoKg)));
    }
}
