package Modelo.Identidades;


public enum ImpEstadoReportar {
    PENDIENTE("Pendiente"),
    ACEPTADO("Aceptado"),
    RECHAZADO("Rechazado"),
    EN_ESPERA("En Espera");

    private final String estado;

    ImpEstadoReportar(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return estado;
    }
}

