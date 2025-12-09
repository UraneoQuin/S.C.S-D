package Modelo.Identidades;

public class Postulacion
{
    private String IDpostulacion;
    private String FechaEmision;
    private String IDcliente;
    private String Documento;
    private String Descripcion;;
    private String Justificacion;
    private String Evidencia;
    private ImpEstadoPostulacion estado;

    private Postulacion(Builder build)
    {
        this.IDpostulacion = build.IDpostulacion;
        this.FechaEmision = build.FechaEmision;
        this.IDcliente = build.IDcliente;
        this.Documento = build.Documento;
        this.Descripcion = build.Descripcion;
        this.Justificacion = build.Justificacion;
        this.estado = build.estado;
        this.Evidencia = build.Evidencia;
    }

    public static class Builder
    {
        private String IDpostulacion;
        private String FechaEmision;
        private String IDcliente;
        private String Documento;
        private String Descripcion;
        private String Justificacion;
        private String Evidencia;
        private ImpEstadoPostulacion estado;

        public Builder (){}

        public Builder setIDpostulacion(String IDpostulacion)
        {
            this.IDpostulacion = IDpostulacion;
            return this;
        }

        public Builder setFechaemision(String FechaEmision)
        {
            this.FechaEmision = FechaEmision;
            return this;
        }

        public Builder setIDcliente(String IDcliente)
        {
            this.IDcliente = IDcliente;
            return this;
        }

        public Builder setDocumento(String Documento)
        {
            this.Documento = Documento;
            return this;
        }

        public Builder setDescripcion(String Descripcion)
        {
            this.Descripcion = Descripcion;
            return this;
        }

        public Builder setJustificacion(String Justificacion)
        {
            this.Justificacion = Justificacion;
            return this;
        }

        public Builder setEvidencia(String Evidencia)
        {
            this.Evidencia = Evidencia;
            return this;
        }

        public Builder setEstado(ImpEstadoPostulacion estado)
        {
            this.estado = estado;
            return this;
        }

        public Postulacion build()
        {
            return new Postulacion(this);
        }
    }
}
