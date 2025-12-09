package Modelo.Identidades;

import java.util.Map;

public class DatosPago
{
    private float monto;
    private ResultadoDescuento descuento;
    private PrestadorServicios prestador;
    private String idCotizacion;
    private Map<String, String> datosPago;

    public DatosPago(float monto, ResultadoDescuento descuento,
                     PrestadorServicios prestador,String idCotizacion)
    {
        this.monto = monto;
        this.descuento = descuento;
        this.prestador = prestador;
        this.idCotizacion = idCotizacion;
    }


    public float GetMonto()
    {
        return monto;
    }

    public void AgregarDatoPago(String s, String s1)
    {
        datosPago.put(s, s1);
    }
}
