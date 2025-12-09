package Modelo.Identidades;

public class ImpEstadoPQR implements EstadosPQR
{
    @Override
    public String AceptarPQR()
    {
        System.out.println("La PQR fue evaluada");
        return "Aceptado";
    }
    @Override
    public String RechazarPQR()
    {
        System.out.println("La PQR fue descartada");
        return "Rechazado";
    }
    @Override
    public String EsperarPQR()
    {
        System.out.println("La PQR esta en espera");
        return "Esperando";
    }
}
