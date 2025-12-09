package Modelo.Identidades;

public class Stripe extends TarjetaCredito
{
    public Stripe(String Nombreentidad, String BIN, String Fechaexpiracion, String Nombretitular,
                  String Nombreemisor, String CVV, String Firma, ImpEstadoTarjeta Estado)
    {
        super(Nombreentidad, BIN, Fechaexpiracion, Nombretitular, Nombreemisor, CVV, Firma, Estado);
    }
}
