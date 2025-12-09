package Modelo.Repositorio;

public class ImpPostulacionRepo implements PostulacionRepo
{
    @Override
    public void Insertar(Object idpostulacion, Object postulacion)
    {
        System.out.println("Insertando postulacion");
    }
    @Override
    public Object Consultar(Object idpostulacion)
    {
        return null;
    }
    @Override
    public void Actualizar(Object idpostulacion, Object postulacion)
    {
        System.out.println("Actualizando postulacion");
    }
    @Override
    public void Eliminar(Object idpostulacion)
    {
        System.out.println("Eliminando postulacion");
    }

}
