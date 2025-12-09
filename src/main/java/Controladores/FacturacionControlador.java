package Controladores;

import Modelo.Identidades.Cotizacion;
import Modelo.Identidades.Factura;

import java.util.List;


import Modelo.Identidades.Cotizacion;
import Modelo.Identidades.Factura;

import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de facturación.
 */
public interface FacturacionControlador {
    /**
     * Genera una factura a partir de una cotización.
     *
     * @param cotizacion Cotización a facturar
     * @return Factura generada
     */
    Factura generarFactura(Cotizacion cotizacion);

    /**
     * Aplica descuentos a una factura existente.
     *
     * @param idFactura ID de la factura a la que aplicar descuentos
     */
    void aplicarDescuentos(int idFactura);

    /**
     * Obtiene el historial de facturas.
     *
     * @return Lista de facturas
     */
    List<Factura> obtenerHistorialFacturas();

    /**
     * Anula una factura existente.
     *
     * @param idFactura ID de la factura a anular
     */
    void anularFactura(int idFactura);
}