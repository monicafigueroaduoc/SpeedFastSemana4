package com.duoc.modelo;

/**
 * <p>
 * Representa un pedido de tipo comida dentro del sistema de entregas.
 * Este tipo de pedido prioriza condiciones especiales del transporte,
 * como el uso de mochila térmica para mantener la temperatura.
 * </p>
 *
 * <p>
 *     Sobrescribe los métodos abstractos definidos en {@link Pedido}
 *     para proporcionar una lógica específica de asignación de repartidor
 *     y cálculo del tiempo de entrega.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class PedidoComida extends Pedido{

    /**
     * <p>
     *     Constructor de un pedido de comida con sus datos básicos.
     * </p>
     *
     * @param idPedido identificador del pedido.
     * @param direccion dirección de entrega.
     * @param distanciaKm distancia estimada en kilómetros.
     */
    public PedidoComida(String idPedido, String direccion, double distanciaKm) {
        super(idPedido, direccion, distanciaKm);
        this.prioridad = PrioridadPedido.MEDIA;
    }

    /**
     * <p>
     * Asigna automáticamente un repartidor para un pedido de comida.
     * </p>
     *
     * <p>
     *     Este método sobrescribe la definición abstracta de {@link Pedido#asignarRepartidor()},
     *     permitiendo aplicar polimorfismo durante la ejecución del procesamiento del pedido.
     * </p>
     */
    @Override
    protected void asignarRepartidor() {
        // Simula el proceso de asignación automática.
        System.out.println("Asignando repartidor...");

        // Verificación de la condición especial para pedidos de comida.
        System.out.println("Verificando mochila termica...OK");
    }

    /**
     * <p>Sobrescribe la versión sobrecargada de asignación manual de repartidor
     * Se mantiene el comportamiento base delegando en la implementación del padre,
     * permitiendo polimorfismo y futura extensión sin romper el diseño.
     * </p>
     *
     * @param nombre nombre del repartidor asignado manualmente.
     * */
    @Override
    public void asignarRepartidor(String nombre) {

        super.asignarRepartidor(nombre); // Guarda el nombre en el padre.
    }

    /**
     * <p>
     *     Calcula tiempo estimado de entrega para un pedido de comida.
     * </p>
     *
     * <p> El cálculo considera la distancia recorrida, aplicando un factor de
     * tiempo específico para este tipo de pedido.
     * </p>
     *
     * @return tiempo estimado de entrega en minutos.
     */
    @Override
    protected double calcularTiempoEntrega() {
        return (15 + (2 * distanciaKm));
    }
}
