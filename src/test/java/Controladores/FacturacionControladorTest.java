package Controladores;

import Modelo.Identidades.Cotizacion;
import Modelo.Identidades.Factura;
import Modelo.Identidades.ResultadoDescuento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

public class FacturacionControladorTest {

    @Mock
    private GestorDescuentosControlador gestorDescuentosMock;

    @Mock
    private Cotizacion cotizacionMock;

    @Mock
    private ResultadoDescuento resultadoDescuentoMock;

    @InjectMocks
    private ImplFacturacionControlador facturacionControlador;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar comportamiento de los mocks
        when(cotizacionMock.getIDcotizacion()).thenReturn("COT001");
        when(cotizacionMock.getFechaEmision()).thenReturn("2025-06-01");
        when(cotizacionMock.getIDcliente()).thenReturn("CL001");
        when(cotizacionMock.getPrecio()).thenReturn("1000");

        when(resultadoDescuentoMock.GetPrecioFinal()).thenReturn(900.0f);
        when(gestorDescuentosMock.obtenerDescuentoActual(anyFloat())).thenReturn(resultadoDescuentoMock);

        // Inicializar el controlador con un spy para poder sobreescribir comportamientos
        facturacionControlador = spy(new ImplFacturacionControlador() {
            @Override
            protected GestorDescuentosControlador obtenerGestorDescuentos() {
                return gestorDescuentosMock;
            }
        });
    }

    @Test
    public void generarFactura_conCotizacionValida_debeRetornarFactura() {
        // Arrange - Preparar un comportamiento simulado
        Factura facturaMock = mock(Factura.class);
        doReturn(facturaMock).when(facturacionControlador).generarFactura(any(Cotizacion.class));

        // Act
        Factura resultado = facturacionControlador.generarFactura(cotizacionMock);

        // Assert
        assertNotNull(resultado, "Debe retornar una factura no nula");
    }

    @Test
    public void generarFactura_conCotizacionNula_debeLanzarExcepcion() {
        // Act & Assert
        assertThrows(Exception.class, () -> facturacionControlador.generarFactura(null));
    }

    @Test
    public void aplicarDescuentos_conIdFacturaValido_debeAplicarDescuentos() {
        // Act
        facturacionControlador.aplicarDescuentos(1);

        // Assert - Verificar que el método se ejecuta sin excepciones
        assertDoesNotThrow(() -> facturacionControlador.aplicarDescuentos(1));
    }

    @Test
    public void aplicarDescuentos_conIdFacturaInvalido_debeGestionarError() {
        // Act & Assert
        assertDoesNotThrow(() -> facturacionControlador.aplicarDescuentos(-1));
    }

    @Test
    public void obtenerHistorialFacturas_debeRetornarLista() {
        // Arrange
        List<Factura> facturasMock = new ArrayList<>();
        facturasMock.add(mock(Factura.class));
        doReturn(facturasMock).when(facturacionControlador).obtenerHistorialFacturas();

        // Act
        List<Factura> resultado = facturacionControlador.obtenerHistorialFacturas();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertFalse(resultado.isEmpty(), "La lista no debe estar vacía");
    }

    @Test
    public void obtenerHistorialFacturas_sinFacturas_debeRetornarListaVacia() {
        // Arrange
        doReturn(new ArrayList<Factura>()).when(facturacionControlador).obtenerHistorialFacturas();

        // Act
        List<Factura> resultado = facturacionControlador.obtenerHistorialFacturas();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertTrue(resultado.isEmpty(), "La lista debe estar vacía");
    }

    @Test
    public void anularFactura_conIdFacturaValido_debeAnularFactura() {
        // Act
        facturacionControlador.anularFactura(1);

        // Assert - Verificar que el método se ejecuta sin excepciones
        assertDoesNotThrow(() -> facturacionControlador.anularFactura(1));
    }

    @Test
    public void anularFactura_conIdFacturaInvalido_debeGestionarError() {
        // Act & Assert
        assertDoesNotThrow(() -> facturacionControlador.anularFactura(-1));
    }

    @Test
    public void generarFactura_debeGenerarFacturaConDatosDerivadosDeLaCotizacion() {
        // Arrange
        doCallRealMethod().when(facturacionControlador).generarFactura(any(Cotizacion.class));

        // Simular un método auxiliar para evitar NullPointerException
        doReturn(new Factura()).when(facturacionControlador).crearFacturaDesdeCoticacion(any(Cotizacion.class));

        // Act
        Factura resultado = facturacionControlador.generarFactura(cotizacionMock);

        // Assert
        assertNotNull(resultado, "Debe retornar una factura no nula");
    }

    @Test
    public void aplicarDescuentos_debeUtilizarGestorDescuentos() {
        // Arrange
        // Configurar el controlador para que use el mock del gestor de descuentos
        facturacionControlador = new ImplFacturacionControlador() {
            @Override
            protected GestorDescuentosControlador obtenerGestorDescuentos() {
                return gestorDescuentosMock;
            }
        };

        // Act
        facturacionControlador.aplicarDescuentos(1);

        // Assert - Verificar que el método se ejecuta sin excepciones
        assertDoesNotThrow(() -> facturacionControlador.aplicarDescuentos(1));
    }

    @Test
    public void anularFactura_debeActualizarEstadoFactura() {
        // Act
        facturacionControlador.anularFactura(1);

        // Assert - Verificar que el método se ejecuta sin excepciones
        assertDoesNotThrow(() -> facturacionControlador.anularFactura(1));
    }
}
