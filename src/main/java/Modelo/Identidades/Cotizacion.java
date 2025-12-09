package Modelo.Identidades;

public class Cotizacion
{
    private String IDcotizacion;
    private String FechaEmision;
    private String IDcliente;
    private String FechaEntrega;
    private String Servicio;
    private String Precio;
    private ImpEstadoPostulacion Estado;
    private String Observaciones;
    private String Firma;

    private Cotizacion(Builder build)
    {
        this.IDcotizacion = build.IDcotizacion;
        this.FechaEmision = build.FechaEmision;
        this.IDcliente = build.IDcliente;
        this.FechaEntrega = build.FechaEntrega;
        this.Servicio = build.Servicio;
        this.Precio = build.Precio;
        this.Estado = build.Estado;
        this.Observaciones = build.Observaciones;
        this.Firma = build.Firma;
    }

    public static class Builder
    {
        public String FechaEmision;
        public String FechaEntrega;
        private String IDcotizacion;
        private String IDcliente;
        private String Servicio;
        private String Precio;
        private ImpEstadoPostulacion Estado;
        private String Observaciones;
        private String Firma;

        public Builder()
        {
        }

        public Builder SetIDcotizacion(String IDcotizacion)
        {
            this.IDcotizacion = IDcotizacion;
            return this;
        }

        public Builder SetFechaemision(String Fechaemision)
        {
            this.FechaEmision = Fechaemision;
            return this;
        }

        public Builder SetIDcliente(String IDcliente)
        {
            this.IDcliente = IDcliente;
            return this;
        }

        public Builder SetFechaEntrega(String Fechaentrega)
        {
            this.FechaEntrega = Fechaentrega;
            return this;
        }

        public Builder SetServicio(String Servicio)
        {
            this.Servicio = Servicio;
            return this;
        }

        public Builder SetPrecio(String Precio)
        {
            this.Precio  = Precio;
            return this;
        }

        public Builder SetEstado(String Estado)
        {
            this.Estado = new ImpEstadoPostulacion();
            return this;
        }

        public Builder SetObservaciones(String Observaciones)
        {
            this.Observaciones = Observaciones;
            return this;
        }

        public Builder SetFirma(String Firma)
        {
            this.Firma = Firma;
            return this;
        }
        public Cotizacion build()
        {
            return new Cotizacion(this);
        }
    }
    public String getIDcotizacion() {
        return IDcotizacion;
    }
    public String getFechaEmision() {
        return FechaEmision;
    }
    public String getIDcliente() {
        return IDcliente;
    }
    public String getFechaEntrega() {
        return FechaEntrega;
    }
    public String getServicio() {
        return Servicio;
    }
    public String getPrecio() {
        return Precio;
    }
    public ImpEstadoPostulacion getEstado() {
        return Estado;
    }
}
