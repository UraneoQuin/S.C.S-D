package Controladores;

import Modelo.Identidades.ResultadoDescuento;

public class ImplGestorDescuentos implements GestorDescuentosControlador
{

    @Override
    public void aplicarDescuento(String tipoDescuento, String valor)
    {
    }

    @Override
    public ResultadoDescuento obtenerDescuentoActual(float precioBase)
    {
        return null;
    }

    @Override
    public void reiniciarDescuentos()
    {
    }
}
