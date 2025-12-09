package Modelo.Repositorio;

import Modelo.Identidades.Factura;

public class ImpPagoRepo implements PagoRepo<Object, Object>
{
    @Override
    public void Pagar(Object tarjetacredito, Object idcliente)
    {
    }

    @Override
    public void Rechazar(Object tarjetacredito, Object idcliente)
    {
    }

    @Override
    public void Aprobar(Object tarjetacredito, Object idcliente)
    {
    }

    @Override
    public void Cancelar(Object tarjetacredito, Object idcliente)
    {
    }

    @Override
    public Factura GenerarReporte(Object tarjetacredito, Object idcliente)
    {
        return null;
    }
}
