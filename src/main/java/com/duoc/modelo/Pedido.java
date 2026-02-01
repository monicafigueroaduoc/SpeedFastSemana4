package com.duoc.modelo;

import com.duoc.interfaces.Cancelable;
import com.duoc.interfaces.Despachable;
import com.duoc.interfaces.Rastreable;

/**
 * <p>
 *     Clase abstracta que representa un pedido dentro de un sistema de entregas.
 *     Contiene atributos y comportamientos comunes a todos los tipos de pedidos.
 * </p>
 *
 * <p>
 *     Implementa el patrón de diseño <b>Template Method</b> a través del método
 *     {@link #procesarPedido()}, donde define el flujo general de procesamiento
 *     de un pedido, mientras se delega los pasos variables a las subclases.
 * </p>
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public abstract class Pedido implements Cancelable, Rastreable, Despachable {


    /** Identificador único del pedido. */
    protected String idPedido;

    /** Dirección de entrega del pedido. */
    protected String direccion;

    /** Distancia estimada en kilómetros hasta destino. */
    protected double distanciaKm;

    /** Nombre del repartidor asignado al pedido. */
    protected String repartidorAsignado;

    /** Estado actual del pedido dentro de su ciclo de vida*/
    protected EstadoPedido estado = EstadoPedido.PENDIENTE;

    /** Prioridad lógica del pedido.*/
    protected PrioridadPedido prioridad;

    /**
     * Constructor del pedido con datos básicos.
     * @param idPedido identificador del pedido.
     * @param direccion dirección de entrega
     * @param distanciaKm distancia estimada en kilometros.
     */
    public Pedido( String idPedido, String direccion, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccion = direccion;
        this.distanciaKm = distanciaKm;
        this.estado = EstadoPedido.PENDIENTE;
    }

    //===================== INTERFACES======================
    /**
     * <p>
     *     Implementación del comportamiento de la interfaz {@link Despachable}.
     *     Indica que el pedido ha salido hacia destino.
     * </p>
     */
    @Override
    public void despachar() {
        this.estado = EstadoPedido.EN_REPARTO;
        System.out.println("[Pedido #" + idPedido + "] Saliendo de bodega hacia destino.");
    }

    /**
     * <p>
     *     Implementación del comportamiento de la interfaz {@link Cancelable}.
     *     Permite al objeto gestionar su propia anulación, cambiando su estado.
     * </p>
     */
    @Override
    public void cancelar() {
        this.estado = EstadoPedido.CANCELADO;
        System.out.println("\n -> El pedido #" + idPedido +
                " ha sido anulado por el cliente.\n");
    }

    /**
     * <p>
     *     Implementación del comportamiento de la interfaz {@link Rastreable}.
     *     Muestra la trazabilidad de estados por los que ha pasado este pedido.
     * </p>
     */
    @Override
    public void verHistorial() {
        System.out.println(" | Estado: [" + estado.name() + "]");
    }

    // ================== TEMPLATE METHOD======================

    /**
     * <p>
     *     Ejecuta el flujo completo de procesamiento de un pedido.
     *     Define el algoritmo base que sigue siempre el mismo orden:
     * </p>
     *
     * <ul>
     *     <li>Mostrar encabezado del pedido.</li>
     *     <li>Validar datos del pedido.</li>
     *     <li>Asignar repartidor.</li>
     *     <li>Calcular tiempo esperado de entrega.</li>
     *     <li>Mostrar resumen final del pedido.</li>
     * </ul>
     *
     * <p>
     *     El método es <b>final</b> para evitar que las subclases alteren el
     *     flujo del algoritmo, manteniendo la consistencia en el procedimiento.
     * </p>
     */
    public final void procesarPedido() {
        synchronized (System.out) {
            mostrarEncabezado();  // Procesar tipo de pedido.
            validarPedido();  // Validacion básica de datos.
            asignarRepartidor(); // Lógica específica de la subclase.
            double tiempo = calcularTiempoEntrega(); // Cálculo polimórfico.
            mostrarResumen(tiempo); // Visualización final.
            this.estado = EstadoPedido.ENTREGADO;
        }
    }

    // PASOS COMUNES

    /**
     * Muestra en consola el encabezado del pedido según tipo.
     */
    protected void mostrarEncabezado() {
        System.out.println("\n[" +
                getClass().getSimpleName() + "]");
    }

    /**
     * Valida los datos básicos del pedido y permite verificar que los atributos
     * obligatorios existan antes de continuar el procesamiento.
     */
    protected void validarPedido() {
        System.out.println("Validando datos del pedido");
    }

    protected void mostrarResumen(double tiempo) {
        System.out.println(
                "\nPedido #" + idPedido +
                        "\nDireccion: " + direccion +
                        "\nDistancia: " + distanciaKm + " Km" +
                        "\nRepartidor Asignado: " + repartidorAsignado +
                        "\nTiempo estimado: " + (int) Math.round(tiempo) + " minutos" +
                        "\nPedido despachado correctamente\n"
        );
    }

    // ===================== PASOS VARIABLES =============================

    /**
     * <p>
     *     Este método es <b>abstract</b> porque cada tipo de pedido requiere una
     *     lógica de asignación diferente, por eso, debe ser <b>sobrescrito</b>
     *     obligatoriamente por las subclases.
     * </p>
     */
    protected abstract void asignarRepartidor();

    /**
     * <p>
     * Este método es <b>abstract</b> porque el cálculo depende del tipo de pedido
     * , por eso, debe ser <b>sobrescrito</b> por las subclases para definir su
     * propia fórmula de cálculo.
     * </p>
     *
     * @return tiempo estimado de entrega en minutos.
     */
    protected abstract double calcularTiempoEntrega();

    // SOBRECARGA

    /**
     * <p>
     * Permite asignar manualmente un repartidor al pedido. Este método puede
     * ser sobrescrito por las subclases para incorporar validaciones o
     * comportamientos específicos según el tipo de pedido.
     * </p>
     *
     * @param nombre nombre del repartidor asignado.
     */
    public void asignarRepartidor(String nombre) {
        this.repartidorAsignado = nombre;
    }

    // ================UTILIDADES / HISTORIAL ===============================

    /**
     * Retorna una representación corta del pedido del historial.
     *
     * @return resumen corto del pedido.
     */
    public String resumenCorto() {
        return getClass().getSimpleName() + " #" + idPedido + " - Repartidor: " +
                repartidorAsignado;
    }

    /**
     * Obtiene el identificador del pedido.
     *
     * @return id del pedido.
     */
    public String getIdPedido() {
        return idPedido;
    }

    /**
     * <p>
     * Obtiene el estado actual del pedido.
     * </p>
     *
     * @return estado del pedido (PENDIENTE, EN_REPARTO, ENTREGADO O CANCELADO)
     */
    public EstadoPedido getEstado() {
        return estado;
    }
}
