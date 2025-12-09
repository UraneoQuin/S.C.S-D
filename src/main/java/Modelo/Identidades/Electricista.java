package Modelo.Identidades;

public class Electricista extends PrestadorServicios
{
    public Electricista(String IDprestador, String NombreCompleto, String Correo, String Contrasena, String Licencia,
                        Float Calificacion, String Especialidad, String Ubicacion, String Telefono, String Descripcion)
    {
        super(IDprestador, NombreCompleto, Correo, Contrasena, Licencia, Calificacion, Especialidad, Ubicacion,
                Telefono, Descripcion);
    }
}
