package Modelo.Repositorio;

import Modelo.Identidades.Factura;

public interface PagoRepo<Tarjetacredito,IDcliente>
{
    public void Pagar(Tarjetacredito tarjetacredito, IDcliente idcliente);
    public void Rechazar(Tarjetacredito tarjetacredito, IDcliente idcliente);
    public void Aprobar(Tarjetacredito tarjetacredito, IDcliente idcliente);
    public void Cancelar(Tarjetacredito tarjetacredito, IDcliente idcliente);
    public Factura GenerarReporte(Tarjetacredito tarjetacredito, IDcliente idcliente);
}
