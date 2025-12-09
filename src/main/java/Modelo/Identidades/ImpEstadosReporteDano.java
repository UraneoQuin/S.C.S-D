package Modelo.Identidades;

public class ImpEstadosReporteDano implements EstadosReporteDano
{
    @Override
    public String AceptarReporte()
    {
        return "Aceptado";
    }
    @Override
    public String RechazarReporte()
    {
        return "Rechazado";
    }
    @Override
    public String EsperarReporte()
    {
        return "Esperando";
    }
}
