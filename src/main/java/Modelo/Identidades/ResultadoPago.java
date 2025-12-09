package Modelo.Identidades;

public class ResultadoPago
{
    private String idTransaccion;
    private boolean exitoso;
    private String mensaje;
    private float montoFinal;
    private String metodoPago;

    public ResultadoPago(String idTransaccion,boolean exitoso,String mensaje,
                         float montoFinal,String metodoPago)
    {
        this.idTransaccion = idTransaccion;
        this.exitoso = exitoso;
        this.mensaje = mensaje;
        this.montoFinal = montoFinal;
        this.metodoPago = metodoPago;
    }

    public String GetIdTransaccion()
    {
        return idTransaccion;
    }
    public boolean IsExitoso()
    {
        return exitoso;
    }
    public String GetMensaje()
    {
        return mensaje;
    }
    public float GetMontoFinal()
    {
        return montoFinal;
    }
    public String GetMetodoPago()
    {
        return metodoPago;
    }
}
