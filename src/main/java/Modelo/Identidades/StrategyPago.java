package Modelo.Identidades;

public interface StrategyPago
{
    ResultadoPago ProcesarPago(DatosPago datos);
    boolean ValidarPago(DatosPago datos);
    String GetDescripcion();
}
