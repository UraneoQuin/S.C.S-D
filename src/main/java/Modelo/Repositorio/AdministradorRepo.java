package Modelo.Repositorio;

import Modelo.Identidades.Administrador;

public interface AdministradorRepo
{
    public void insertar(String idAdministrador, Administrador administrador);
    public Administrador consultar(String idAdministrador);
    public void actualizar(String idAdministrador, Administrador administrador);
    public void eliminar(String idAdministrador);
}
