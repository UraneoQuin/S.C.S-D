package Controladores;

import Modelo.Identidades.*;
import java.util.List;

/**
 * Interfaz que define las operaciones disponibles para un controlador de PQR.
 */
public interface PQRControlador {
    /**
     * Acepta un PQR.
     *
     * @param pqr PQR a aceptar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean aceptarPQR(PQR pqr);

    /**
     * Rechaza un PQR.
     *
     * @param pqr PQR a rechazar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    boolean rechazarPQR(PQR pqr);

    /**
     * Marca un PQR como en espera.
     *
     * @param pqr PQR a marcar como en espera
     */
    void esperarPQR(PQR pqr);

    /**
     * Obtiene la lista de PQRs.
     *
     * @return Lista de PQRs
     */
    List<PQR> verPQRs();
}
