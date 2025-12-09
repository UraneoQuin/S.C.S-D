package Modelo.Identidades;

public class PagoMercadoPago implements StrategyPago {
    private MercadoPago mercadoPago;

    public PagoMercadoPago(MercadoPago mercadoPago) {
        this.mercadoPago = mercadoPago;
    }

    @Override
    public ResultadoPago ProcesarPago(DatosPago datos) {
        if (!ValidarPago(datos)) {
            return new ResultadoPago(
                    null,
                    false,
                    "Cuenta MercadoPago inválida",
                    0,
                    "MercadoPago"
            );
        }

        String idTransaccion = "MP-" + System.currentTimeMillis();

        return new ResultadoPago(
                idTransaccion,
                true,
                "Pago procesado exitosamente via MercadoPago",
                datos.GetMonto(),
                "MercadoPago"
        );
    }

    @Override
    public boolean ValidarPago(DatosPago datos) {
        return mercadoPago != null &&
                mercadoPago.GetEstado().ValidarTarjeta();
    }

    @Override
    public String GetDescripcion() {
        return "Pago con MercadoPago";
    }
}

