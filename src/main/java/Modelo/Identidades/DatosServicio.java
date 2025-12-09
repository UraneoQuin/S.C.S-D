package Modelo.Identidades;

public class DatosServicio
{
    private String IDservicio;
    private String NombreServicio;
    private String DescripcionServicio;
    private String FechaInicioServicio;
    private String FechaFinServicio;
    private String FechaEntregaServicio;
    private String FechaCancelacionServicio;
    private String EstadoServicio;

    public DatosServicio(String IDservicio, String NombreServicio, String DescripcionServicio,
                         String FechaInicioServicio, String FechaFinServicio, String FechaEntregaServicio,
                         String FechaCancelacionServicio, String EstadoServicio)
    {
        this.IDservicio = IDservicio;
        this.NombreServicio = NombreServicio;
        this.DescripcionServicio = DescripcionServicio;
        this.FechaInicioServicio = FechaInicioServicio;
        this.FechaFinServicio = FechaFinServicio;
        this.FechaEntregaServicio = FechaEntregaServicio;
    }
}
