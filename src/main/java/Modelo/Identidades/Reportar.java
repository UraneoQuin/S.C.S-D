package Modelo.Identidades;


public class Reportar
{
    private static Reportar singletonInstance;

    private String idReportado;
    private String idEmisor;
    private String motivoReporte;
    private String descripcion;
    private ImpEstadoReportar estadoReporte;
    private String fechaReporte;
    private int numeroReportes;

    private Reportar(String idReportado, String idEmisor, String motivoReporte, String descripcion,
                     ImpEstadoReportar estadoReporte, String fechaReporte, int numeroReportes)
    {
        validarDatos(idReportado, idEmisor, motivoReporte, descripcion);

        this.idReportado = idReportado;
        this.idEmisor = idEmisor;
        this.motivoReporte = motivoReporte;
        this.descripcion = descripcion;
        this.estadoReporte = estadoReporte;
        this.fechaReporte = fechaReporte;
        this.numeroReportes = numeroReportes;
    }

    private void validarDatos(String idReportado, String idEmisor, String motivoReporte, String descripcion) {
        if (idReportado == null || idReportado.trim().isEmpty()) {
            throw new IllegalArgumentException("ID del reportado no puede estar vacío");
        }
        if (idEmisor == null || idEmisor.trim().isEmpty()) {
            throw new IllegalArgumentException("ID del emisor no puede estar vacío");
        }
        if (motivoReporte == null || motivoReporte.trim().isEmpty()) {
            throw new IllegalArgumentException("Motivo del reporte no puede estar vacío");
        }
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción no puede ser nula");
        }
    }

    public static synchronized Reportar getInstance(String idReportado, String idEmisor, 
                                              String motivoReporte, String descripcion,
                                              ImpEstadoReportar estadoReporte, String fechaReporte, 
                                              int numeroReportes) {
        if (singletonInstance == null) {
            singletonInstance = new Reportar(idReportado, idEmisor, motivoReporte, descripcion,
                                           estadoReporte, fechaReporte, numeroReportes);
        }
        return singletonInstance;
    }

    // Constructor sin parámetros para las pruebas
    public Reportar() {
        this("REP001", "EMI001", "Comportamiento inadecuado", "Descripción del reporte", 
             null, "2025-06-05", 1);
    }

    // Método para resetear el singleton (útil para pruebas)
    public static void resetInstance() {
        singletonInstance = null;
    }

    // Getters
    public String getIdReportado() { return idReportado; }
    public String getIdEmisor() { return idEmisor; }
    public String getMotivoReporte() { return motivoReporte; }
    public String getDescripcion() { return descripcion; }
    public ImpEstadoReportar getEstadoReporte() { return estadoReporte; }
    public String getFechaReporte() { return fechaReporte; }
    public int getNumeroReportes() { return numeroReportes; }

    // Setters con validación
    public void setMotivoReporte(String motivoReporte) {
        if (motivoReporte == null || motivoReporte.trim().isEmpty()) {
            throw new IllegalArgumentException("Motivo del reporte no puede estar vacío");
        }
        this.motivoReporte = motivoReporte;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción no puede ser nula");
        }
        this.descripcion = descripcion;
    }

    public void setEstadoReporte(ImpEstadoReportar estadoReporte) {
        this.estadoReporte = estadoReporte;
    }

    public void setFechaReporte(String fechaReporte) {
        this.fechaReporte = fechaReporte;
    }

    public void setNumeroReportes(int numeroReportes) {
        if (numeroReportes < 0) {
            throw new IllegalArgumentException("El número de reportes no puede ser negativo");
        }
        this.numeroReportes = numeroReportes;
    }

    // Método para incrementar el contador de reportes
    public void incrementarNumeroReportes() {
        this.numeroReportes++;
    }
}
