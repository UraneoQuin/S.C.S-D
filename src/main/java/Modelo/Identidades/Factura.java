package Modelo.Identidades;

import java.util.Date;
import java.util.Map;

public class Factura
{
    public String IDfactura;
    public String Fecha;
    public int Total;
    public String IDcliente;
    public String IDprestador;
    public String NombreIdentidad;
    private Date FechaEmision;


    public Factura(String IDfactura, String Fecha, int Total, String IDcliente, String IDprestador,
                   String NombreIdentidad,Date FechaEmision)
    {
        this.IDfactura = IDfactura;
        this.Fecha = Fecha;
        this.Total = Total;
        this.IDcliente = IDcliente;
        this.IDprestador = IDprestador;
        this.NombreIdentidad = NombreIdentidad;
        this.FechaEmision = FechaEmision;
    }
    public Factura(){};


    public void setId(String string) {
    }

    public String getId()
    {
        return IDfactura;
    }

    public Date getFechaEmision()
    {
        return FechaEmision;
    }

    public void setFechaEmision(Date date)
    {
    }

    public int getTotal()
    {
        return Total;
    }

    public void setSubtotal(float subtotal)
    {
    }

    public void setImpuestos(float impuestos)
    {
    }

    public void setDescuentos(float descuentos)
    {
    }

    public void setTotal(float total)
    {
    }
}
