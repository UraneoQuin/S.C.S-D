package Modelo.Identidades;

public class ImpEstadoPostulacion implements EstadosPostulacion
{
    @Override
    public String AceptarPostulacion()
    {
        System.out.println("Postulacion aceptada");
        return "Postulacion aceptada";
    }

    @Override
    public String RechazarPostulacion()
    {
        System.out.println("Postulacion rechazada");
        return "Postulacion rechazada";
    }

    @Override
    public String EsperarPostulacion()
    {
        System.out.println("Postulacion esperando");
        return "Postulacion esperando";
    }
}
