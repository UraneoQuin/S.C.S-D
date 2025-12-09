package Modelo.Identidades;

public class ResultadoDescuento
{
    public float PrecioBase;
    public float PrecioFinal;
    public float MontoDescuento;
    public String Descuento;

    public ResultadoDescuento(Float PrecioBase, Float PrecioFinal, Float MontoDescuento, String Descuento)
    {
        this.PrecioBase = PrecioBase;
        this.PrecioFinal = PrecioFinal;
        this.MontoDescuento = MontoDescuento;
        this.Descuento = Descuento;
    }
    public float GetPrecioOriginal()
    {
        return PrecioBase;
    }
    public float GetPrecioFinal()
    {
        return PrecioFinal;
    }
    public float GetMontoDescuento()
    {
        return MontoDescuento;
    }
    public String GetDescripcionDescuentos()
    {
        return Descuento;
    }
    public float GetPorcentaje() {return MontoDescuento / PrecioBase * 100; };
}

