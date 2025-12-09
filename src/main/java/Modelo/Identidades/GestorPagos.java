package Modelo.Identidades;

import java.util.Map;

public class GestorPagos {
    private StrategyPago estrategia;
    private DescuentoFacade gestorDescuentos;

    public GestorPagos(DescuentoFacade gestorDescuentos) {
        this.gestorDescuentos = gestorDescuentos;
    }

    public void SetEstrategiaPago(StrategyPago estrategia) {
        this.estrategia = estrategia;
    }

    public ResultadoPago ProcesarPagoServicio(String idCotizacion,
                                              PrestadorServicios prestador,
                                              Map<String, String> datosPago) {
        if (estrategia == null) {
            throw new IllegalStateException("Estrategia de pago no configurada");
        }


        gestorDescuentos.AplicarTodoslosDescuentos();
        ResultadoDescuento descuento = gestorDescuentos.ObtenerDescuentoFinal();

        DatosPago datos = new DatosPago(
                descuento.GetPrecioFinal(),
                descuento,
                prestador,
                idCotizacion
        );

        datosPago.forEach(datos::AgregarDatoPago);

        return estrategia.ProcesarPago(datos);
    }
}

