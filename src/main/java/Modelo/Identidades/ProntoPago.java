package Modelo.Identidades;

public class ProntoPago extends DescuentoDecorator
{
    private ValorDescuento valordescuento;

    public ProntoPago(ValorDescuento valordescuento)
    {
        super(valordescuento);
        this.valordescuento = valordescuento;
    }

    @Override
    public String getDescripcion()
    {
        return valordescuento.getDescripcion() + " + Prontopago";
    }
    @Override
    public float getPorcentaje()
    {
        return valordescuento.getPorcentaje() + 0.05f;
    }
}
