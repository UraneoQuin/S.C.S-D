package Modelo.Repositorio;

public interface PostulacionRepo
{
    public void Insertar(Object idpostulacion, Object postulacion);
    public Object Consultar(Object idpostulacion);
    public void Actualizar(Object idpostulacion, Object postulacion);
    public void Eliminar(Object idpostulacion);
}
