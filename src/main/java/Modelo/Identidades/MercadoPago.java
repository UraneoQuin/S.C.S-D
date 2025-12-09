package Modelo.Identidades;

public class MercadoPago extends TarjetaCredito {

    private ImpEstadoTarjeta Estado;

    public MercadoPago(String Nombreentidad, String BIN, String Fechaexpiracion, String Nombretitular,
                       String Nombreemisor, String CVV, String Firma, ImpEstadoTarjeta Estado) {
        super(Nombreentidad, BIN, Fechaexpiracion, Nombretitular, Nombreemisor, CVV, Firma, Estado);
    }

    public ImpEstadoTarjeta GetEstado()
    {
        return Estado;
    }
}
