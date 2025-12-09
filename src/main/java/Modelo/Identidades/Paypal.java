package Modelo.Identidades;

public class Paypal extends TarjetaCredito
{
    public Paypal(String NombreEntidad, String BIN, String FechaExpiracion, String Nombretitular,
                  String NombreEmisor, String CVV, String Firma, ImpEstadoTarjeta Estado)
    {
        super(NombreEntidad, BIN, FechaExpiracion, Nombretitular, NombreEmisor, CVV, Firma, Estado);
    }
}
