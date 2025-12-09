package Modelo.Identidades;

public class ReporteDano
{
    private String IDreporte;
    private String Fechaemision;
    private String Ubicacion;
    private String Descripcion;
    private String Causapresunta;
    private String IDcliente;
    private String Prioridad;
    private ImpEstadosReporteDano Estado;
    private String Evidencia;

    private ReporteDano(Builder build)
    {

        this.IDreporte = build.IDreporte;
        this.Fechaemision = build.FechaEmision;
        this.Ubicacion = build.Ubicacion;
        this.Descripcion = build.Descripcion;
        this.Causapresunta = build.CausaPresunta;
        this.IDcliente = build.IDcliente;
        this.Prioridad = build.Prioridad;
        this.Estado = build.Estado;
        this.Evidencia = build.Evidencia;

    }
    private static class Builder
    {
        private String IDreporte;
        private String FechaEmision;
        private String Ubicacion;
        private String Descripcion;
        private String CausaPresunta;
        private String IDcliente;
        private String Prioridad;
        private ImpEstadosReporteDano Estado;
        private String Evidencia;

        public Builder (String IDreporte, String FechaEmision, String Ubicacion, String Descripcion, String CausaPresunta)
        {
            this.IDreporte = IDreporte;
            this.FechaEmision = FechaEmision;
            this.Ubicacion = Ubicacion;
            this.Descripcion = Descripcion;
            this.CausaPresunta = CausaPresunta;
        }

        public Builder SetIDcliente(String IDcliente)
        {
            this.IDcliente = IDcliente;
            return this;
        }

        public Builder SetEstado(ImpEstadosReporteDano Estado)
        {
            this.Estado = Estado;
            return this;
        }

        public Builder SetEvidencia(String Evidencia)
        {
            this.Evidencia = Evidencia;
            return this;
        }

        public Builder SetPrioridad(String Prioridad)
        {
            this.Prioridad = Prioridad;
            return this;
        }

        public ReporteDano build()
        {
            return new ReporteDano(this);
        }
    }
}
