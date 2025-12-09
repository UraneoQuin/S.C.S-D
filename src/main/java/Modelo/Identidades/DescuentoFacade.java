package Modelo.Identidades;

public class DescuentoFacade
{
    public ImplGestorDescuentos gestor;
    public String descuentoTemporada;
    public String descuentoVolumen;
    public float precioBase;

    public DescuentoFacade(String descuentoTemporada,String descuentoVolumen, float precioBase)
    {
        this.descuentoTemporada = descuentoTemporada;
        this.descuentoVolumen = descuentoVolumen;
        this.precioBase = precioBase;
        this.gestor = new ImplGestorDescuentos();
    }
    public void AplicarTodoslosDescuentos()
    {
        gestor.reiniciarDescuentos();
        gestor.aplicarDescuentoBase();
        gestor.aplicarDescuentoTemporada(descuentoTemporada);
        gestor.aplicarDescuentoVolumen(descuentoVolumen);
    }
    public ResultadoDescuento ObtenerDescuentoFinal()
    {
        return gestor.calcularDescuento(precioBase);
    }
}
