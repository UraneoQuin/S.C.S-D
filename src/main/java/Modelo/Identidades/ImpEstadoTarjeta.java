package Modelo.Identidades;

public class ImpEstadoTarjeta implements EstadosTarjeta
{
    @Override
    public String ActivarTarjeta()
    {
        System.out.println("Activando tarjeta");
        return "Activada";
    }

    @Override
    public String DesactivarTarjeta()
    {
        System.out.println("Desactivando tarjeta");
        return "Desactivada";
    }

    @Override
    public String BloquearTarjeta()
    {
        System.out.println("Bloqueando tarjeta");
        return "Bloqueada";
    }

    @Override
    public String DesbloquearTarjeta()
    {
        System.out.println("Desbloqueando tarjeta");
        return "Desbloqueada";
    }

    public boolean ValidarTarjeta()
    {
        return true;
    }

    public boolean ValidarFondos()
    {
        return true;
    }
}
