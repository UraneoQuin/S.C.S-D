package Modelo.Repositorio;

public interface ClienteRepo<IDcliente, Cliente>
{
    public void Insertar(IDcliente idcliente, Cliente cliente);
    public Cliente Consultar(IDcliente idcliente);
    public void Actualizar(IDcliente idcliente, Cliente cliente);
    public void Eliminar(IDcliente idcliente);
}
