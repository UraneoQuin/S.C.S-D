package Controladores;

import Modelo.Identidades.ResultadoDescuento;

public interface GestorDescuentosControlador
{
    void aplicarDescuento(String tipoDescuento, String valor);
    ResultadoDescuento obtenerDescuentoActual(float precioBase);
    void reiniciarDescuentos();
}