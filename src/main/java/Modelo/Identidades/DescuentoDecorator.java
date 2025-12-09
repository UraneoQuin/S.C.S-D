package Modelo.Identidades;

public abstract class DescuentoDecorator implements ValorDescuento
{
    private ValorDescuento valorDescuento;

    public DescuentoDecorator(ValorDescuento valorDescuento)
    {
        this.valorDescuento = valorDescuento;
    }

    public ValorDescuento GetValordescuento(ValorDescuento valorDescuento)
    {
        return this.valorDescuento = valorDescuento;
    }

    public ValorDescuento GetValorDescuento()
    {
        return this.valorDescuento;
    }
}
