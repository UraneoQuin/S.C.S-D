package Modelo.Identidades;

public class PagoTarjetaCredito implements StrategyPago {
    private TarjetaCredito tarjeta;
    private ImpEstadoTarjeta estadoTarjeta;

    public PagoTarjetaCredito(TarjetaCredito tarjeta) {
        this.tarjeta = tarjeta;
        this.estadoTarjeta = new ImpEstadoTarjeta();
    }

    @Override
    public ResultadoPago ProcesarPago(DatosPago datos) {
        if (!ValidarPago(datos)) {
            return new ResultadoPago(
                    null,
                    false,
                    "Tarjeta inválida o sin fondos",
                    0,
                    "Tarjeta de Crédito"
            );
        }

        String idTransaccion = "TC-" + System.currentTimeMillis();

        return new ResultadoPago(
                idTransaccion,
                true,
                "Pago procesado exitosamente con " + tarjeta.GetNombreEmisor(),
                datos.GetMonto(),
                "Tarjeta de Crédito"
        );
    }

    @Override
    public boolean ValidarPago(DatosPago datos) {
        return tarjeta != null &&
                estadoTarjeta.ValidarTarjeta() &&
                estadoTarjeta.ValidarFondos();
    }

    @Override
    public String GetDescripcion() {
        return "Pago con " + tarjeta.GetNombreEmisor();
    }
}
