package Modelo.Identidades;

public class PrimerCompra extends DescuentoDecorator
{
    private ValorDescuento valorDescuento;

    public PrimerCompra(ValorDescuento valorDescuento)
    {
        super(valorDescuento);
        this.valorDescuento = valorDescuento;
    }

    @Override
    public String getDescripcion ()
    {
        return valorDescuento.getDescripcion() + " + Primer compra";
    }

    @Override
    public float getPorcentaje()
    {
        return valorDescuento.getPorcentaje() + 0.1f;
    }
}
