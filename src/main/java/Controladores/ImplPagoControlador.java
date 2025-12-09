package Controladores;

import Modelo.Identidades.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Implementación del controlador de pagos.
 */
public class ImplPagoControlador implements PagoControlador {

    private Map<String, Factura> facturas;
    private Map<String, String> estadosPagos;

    /**
     * Constructor que inicializa las estructuras de datos.
     */
    public ImplPagoControlador() {
        facturas = new HashMap<String, Factura>();
        estadosPagos = new HashMap<>();
    }

    @Override
    public boolean pagoRealizado(TarjetaCredito tarjeta) {
        if (tarjeta == null || !validarTarjeta(tarjeta)) {
            return false;
        }

        // Registrar el pago como realizado
        estadosPagos.put(tarjeta.getNumero(), "REALIZADO");
        liberarFondosReservados(tarjeta);
        registrarTransaccion(tarjeta, "PAGO_REALIZADO");
        return true;
    }

    @Override
    public boolean pagoFallido(TarjetaCredito tarjeta) {
        if (tarjeta == null) {
            return false;
        }

        // Registrar el pago como fallido
        estadosPagos.put(tarjeta.getNumero(), "FALLIDO");
        cancelarRetencion(tarjeta);
        registrarTransaccion(tarjeta, "PAGO_FALLIDO");
        return true;
    }

    @Override
    public void pagoCancelado(TarjetaCredito tarjeta) {
        if (tarjeta == null) {
            return;
        }

        // Registrar el pago como cancelado
        estadosPagos.put(tarjeta.getNumero(), "CANCELADO");
        cancelarRetencion(tarjeta);
        registrarTransaccion(tarjeta, "PAGO_CANCELADO");
    }

    @Override
    public void pagoEnCurso(TarjetaCredito tarjeta) {
        if (tarjeta == null) {
            return;
        }

        // Registrar el pago como en curso
        estadosPagos.put(tarjeta.getNumero(), "EN_CURSO");
        registrarTransaccion(tarjeta, "PAGO_EN_CURSO");
    }

    @Override
    public void retenerCredito(TarjetaCredito tarjeta) {
        if (tarjeta == null || !validarTarjeta(tarjeta)) {
            return;
        }

        // Lógica para retener fondos en la tarjeta
        // En un sistema real, esto se conectaría con un servicio de pagos
        float montoRetencion = calcularMontoRetencion(tarjeta);
        tarjeta.setFondosRetenidos(montoRetencion);
        registrarTransaccion(tarjeta, "RETENCION_FONDOS");
    }

    @Override
    public void cancelarRetencion(TarjetaCredito tarjeta) {
        if (tarjeta == null) {
            return;
        }

        // Lógica para liberar fondos retenidos
        tarjeta.setFondosRetenidos(0);
        registrarTransaccion(tarjeta, "CANCELACION_RETENCION");
    }

    @Override
    public Factura generarFactura(Factura factura) {
        if (factura == null) {
            return null;
        }

        // Generar ID único para la factura si no tiene uno
        if (factura.getId() == null || factura.getId().isEmpty()) {
            factura.setId(UUID.randomUUID().toString());
        }

        // Establecer fecha de emisión si no tiene una
        if (null == factura.getFechaEmision()) {
            factura.setFechaEmision(new Date());
        }

        // Calcular impuestos y total si no están establecidos
        if (factura.getTotal() <= 0) {
            calcularTotalFactura(factura);
        }

        // Almacenar la factura
        guardarFactura(factura);

        return factura;
    }

    @Override
    public void guardarFactura(Factura factura) {
        if (factura == null || factura.getId() == null) {
            return;
        }

        // Almacenar la factura en el mapa usando su ID
        facturas.put(factura.getId(), factura);
    }

    @Override
    public void eliminarFactura(Factura factura) {
        if (factura == null || factura.getId() == null) {
            return;
        }

        // Eliminar la factura del mapa
        facturas.remove(factura.getId());
    }

    @Override
    public Factura verFactura(Factura factura) {
        if (factura == null || factura.getId() == null) {
            return null;
        }

        // Obtener la factura del mapa usando su ID
        return facturas.get(factura.getId());
    }

    @Override
    public List<Factura> verFacturas() {
        // Devolver todas las facturas como una lista
        return new ArrayList<>(facturas.values());
    }

    /**
     * Valida si una tarjeta de crédito es válida para procesar pagos.
     * 
     * @param tarjeta Tarjeta a validar
     * @return true si la tarjeta es válida, false en caso contrario
     */
    private boolean validarTarjeta(TarjetaCredito tarjeta) {
        // Verificar que la tarjeta tenga datos válidos
        if (tarjeta.getNumero() == null || tarjeta.getNumero().isEmpty()) {
            return false;
        }

        if (tarjeta.getFechaExpiracion() == null) {
            return false;
        }

        // Verificar que la tarjeta no esté expirada
        Date fechaActual = new Date();
        if (fechaActual.after(tarjeta.getFechaExpiracion())) {
            return false;
        }

        // Verificar que la tarjeta tenga fondos suficientes
        if (tarjeta.getLimiteCredito() >= tarjeta.getFondosRetenidos()) {
            return true;
        }
        return false;

    }

    /**
     * Calcula el monto a retener en una tarjeta.
     * 
     * @param tarjeta Tarjeta a retener
     * @return Monto a retener
     */
    private float calcularMontoRetencion(TarjetaCredito tarjeta) {
        // Lógica para calcular el monto a retener
        // Esto dependería de la operación específica que se está realizando
        // Por ahora retornamos un valor fijo como ejemplo
        return 1000.0f;
    }

    /**
     * Libera los fondos reservados en una tarjeta.
     * 
     * @param tarjeta Tarjeta a liberar
     */
    private void liberarFondosReservados(TarjetaCredito tarjeta) {
        // Liberar los fondos reservados después de un pago exitoso
        tarjeta.setFondosRetenidos(0);
    }

    /**
     * Registra una transacción en el historial.
     * 
     * @param tarjeta Tarjeta asociada a la transacción
     * @param tipoTransaccion Tipo de transacción realizada
     */
    private void registrarTransaccion(TarjetaCredito tarjeta, String tipoTransaccion) {
        // Aquí se registraría la transacción en un log o base de datos
        // Por ahora solo simulamos la operación
        System.out.println("Transacción registrada: " + tipoTransaccion + 
                           " - Tarjeta: " + tarjeta.getNumero() + 
                           " - Fecha: " + new Date());
    }

    /**
     * Calcula el total de una factura incluyendo impuestos y descuentos.
     * 
     * @param factura Factura a calcular
     */
    private void calcularTotalFactura(Factura factura) {
        // Calcular subtotal
        float subtotal = calcularSubtotal(factura);

        // Calcular impuestos (ejemplo: 19% IVA)
        float impuestos = subtotal * 0.19f;

        // Calcular descuentos (si aplican)
        float descuentos = calcularDescuentos(factura);

        // Calcular total
        float total = subtotal + impuestos - descuentos;

        // Actualizar la factura
        factura.setSubtotal(subtotal);
        factura.setImpuestos(impuestos);
        factura.setDescuentos(descuentos);
        factura.setTotal(total);
    }

    /**
     * Calcula el subtotal de una factura basado en sus items.
     * 
     * @param factura Factura a calcular
     * @return Subtotal calculado
     */
    private float calcularSubtotal(Factura factura) {
        // En un sistema real, esto sumaría los precios de todos los items
        // Por ahora retornamos un valor fijo como ejemplo
        return 500.0f;
    }

    /**
     * Calcula los descuentos aplicables a una factura.
     * 
     * @param factura Factura a calcular
     * @return Descuentos calculados
     */
    private float calcularDescuentos(Factura factura) {
        // En un sistema real, esto aplicaría reglas de descuento
        // Por ahora retornamos un valor fijo como ejemplo
        return 50.0f;
    }

}
