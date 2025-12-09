package Modelo.Repositorio;

import Modelo.Identidades.Administrador;
import java.util.HashMap;
import java.util.Map;

public class ImpAdministradorRepo implements AdministradorRepo
{
    private Map<String, Administrador> adminDB = new HashMap<>();

    @Override
    public void insertar(String idAdministrador, Administrador administrador)
    {
        adminDB.put(idAdministrador, administrador);
        System.out.println("Administrador insertado: " + idAdministrador);
    }

    @Override
    public Administrador consultar(String idAdministrador)
    {
        return adminDB.get(idAdministrador);
    }

    @Override
    public void actualizar(String idAdministrador, Administrador administrador)
    {
        if (adminDB.containsKey(idAdministrador)) {
            adminDB.put(idAdministrador, administrador);
            System.out.println("Administrador actualizado: " + idAdministrador);
        } else {
            System.out.println("No se puede actualizar, administrador no encontrado: " + idAdministrador);
        }
    }

    @Override
    public void eliminar(String idAdministrador)
    {
        if (adminDB.remove(idAdministrador) != null) {
            System.out.println("Administrador eliminado: " + idAdministrador);
        } else {
            System.out.println("No se puede eliminar, administrador no encontrado: " + idAdministrador);
        }
    }
}
