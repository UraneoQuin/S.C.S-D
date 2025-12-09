package Modelo.Identidades;

import java.util.Date;

public abstract class TarjetaCredito
{
    private String NombreEntidad;
    private String BIN;
    private Date FechaExpiracion;
    private String NombreTitular;
    private String NombreEmisor;
    private String CVV;
    private String Firma;
    private ImpEstadoTarjeta estado;
    private float LimiteCredito;
    private float FondosRetenidos;

    public TarjetaCredito(String NombreEntidad, String BIN, Date FechaExpiracion,
                          String NombreTitular, String NombreEmisor, String CVV, String Firma,
                          EstadosTarjeta estado, float LimiteCredito, float FondosRetenidos)
    {
        this.NombreEntidad = NombreEntidad;
        this.BIN = BIN;
        this.FechaExpiracion = FechaExpiracion;
        this.NombreTitular = NombreTitular;
        this.NombreEmisor = NombreEmisor;
        this.CVV = CVV;
        this.Firma = Firma;
        this.estado = new ImpEstadoTarjeta();
        this.LimiteCredito = LimiteCredito;
        this.FondosRetenidos = FondosRetenidos;
    }

    public TarjetaCredito(String nombreentidad, String bin, String fechaexpiracion, String nombretitular, String nombreemisor, String cvv, String firma, ImpEstadoTarjeta estado) {
    }

    public String GetNombreEntidad()
    {
        return NombreEntidad;
    }
    public String GetBIN()
    {
        return BIN;
    }
    public Date GetFechaExpiracion() {return FechaExpiracion;}
    public String GetCVV() {return CVV;}
    public String GetNombreEmisor()
    {
        return NombreEmisor;
    }
    public String GetNombreTitular()
    {
        return NombreTitular;
    }
    public String GetFirma()
    {
        return Firma;
    }
    public void encriptamientoTarjeta()
    {
    }
    public void activar()
    {
    }
    public void desactivar()
    {
    }
    public void bloquear()
    {
    }
    public void desbloquear()
    {
    }
    public String getNumero() {return null;}

    public void setFondosRetenidos(float montoRetencion)
    {
    }

    public Date getFechaExpiracion() {return FechaExpiracion;}

    public float getLimiteCredito() {return LimiteCredito;}

    public float getFondosRetenidos() {return FondosRetenidos;}

    /**
     * Decorador que aplica descuentos adicionales según la temporada.
     */
    public static class Temporada extends DescuentoDecorator {
        private ValorDescuento valorDescuento;

        /**
         * Constructor para la clase Temporada.
         *
         * @param valorDescuento Descuento base a decorar
         */
        public Temporada(ValorDescuento valorDescuento) {
            super(valorDescuento);
            this.valorDescuento = valorDescuento;
        }

        @Override
        public String getDescripcion() {
            return valorDescuento.getDescripcion() + " + Temporada";
        }

        /**
         * Calcula el porcentaje para temporada baja.
         *
         * @return Porcentaje de descuento para temporada baja
         */
        public float porcentajeTemporadaB() {
            return valorDescuento.getPorcentaje() + 0.3f; // 30% adicional
        }

        /**
         * Calcula el porcentaje para temporada media.
         *
         * @return Porcentaje de descuento para temporada media
         */
        public float porcentajeTemporadaM() {
            return valorDescuento.getPorcentaje() + 0.15f; // 15% adicional
        }

        /**
         * Calcula el porcentaje para temporada alta.
         *
         * @return Porcentaje de descuento para temporada alta
         */
        public float porcentajeTemporaA() {
            return valorDescuento.getPorcentaje() + 0.05f; // 5% adicional
        }

        @Override
        public float getPorcentaje() {
            return valorDescuento.getPorcentaje();
        }
    }
}
