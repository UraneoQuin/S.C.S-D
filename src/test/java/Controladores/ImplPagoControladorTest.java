package Controladores;

import Modelo.Identidades.Factura;
import Modelo.Identidades.TarjetaCredito;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ImplPagoControladorTest {

    @Mock
    private TarjetaCredito tarjetaMock;

    @Mock
    private Factura facturaMock;

    @InjectMocks
    private ImplPagoControlador pagoControlador;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar comportamiento de los mocks
        when(tarjetaMock.getNumero()).thenReturn("4111111111111111");
        when(tarjetaMock.getFechaExpiracion()).thenReturn(new Date(System.currentTimeMillis() + 31536000000L)); // Un año en el futuro
        when(tarjetaMock.getLimiteCredito()).thenReturn(5000.0f);
        when(tarjetaMock.getFondosRetenidos()).thenReturn(0.0f);

        when(facturaMock.getId()).thenReturn("FAC001");
        when(facturaMock.getTotal()).thenReturn(1000);
    }

    @Test
    public void pagoRealizado_conTarjetaValida_debeRetornarTrue() {
        // Act
        boolean resultado = pagoControlador.pagoRealizado(tarjetaMock);

        // Assert
        assertTrue(resultado, "Debe retornar true con una tarjeta válida");
        verify(tarjetaMock).getNumero();
        verify(tarjetaMock).setFondosRetenidos(0);
    }

    @Test
    public void pagoRealizado_conTarjetaNula_debeRetornarFalse() {
        // Act
        boolean resultado = pagoControlador.pagoRealizado(null);

        // Assert
        assertFalse(resultado, "Debe retornar false con una tarjeta nula");
    }

    @Test
    public void pagoFallido_conTarjetaValida_debeRetornarTrue() {
        // Act
        boolean resultado = pagoControlador.pagoFallido(tarjetaMock);

        // Assert
        assertTrue(resultado, "Debe retornar true al registrar pago fallido");
        verify(tarjetaMock).getNumero();
        verify(tarjetaMock).setFondosRetenidos(0);
    }

    @Test
    public void pagoFallido_conTarjetaNula_debeRetornarFalse() {
        // Act
        boolean resultado = pagoControlador.pagoFallido(null);

        // Assert
        assertFalse(resultado, "Debe retornar false con una tarjeta nula");
    }

    @Test
    public void pagoCancelado_conTarjetaValida_debeEjecutarCorrectamente() {
        // Act
        pagoControlador.pagoCancelado(tarjetaMock);

        // Assert
        verify(tarjetaMock).getNumero();
        verify(tarjetaMock).setFondosRetenidos(0);
    }

    @Test
    public void pagoCancelado_conTarjetaNula_noDebeLanzarExcepcion() {
        // Act & Assert
        assertDoesNotThrow(() -> pagoControlador.pagoCancelado(null));
    }

    @Test
    public void pagoEnCurso_conTarjetaValida_debeRegistrarEstado() {
        // Act
        pagoControlador.pagoEnCurso(tarjetaMock);

        // Assert
        verify(tarjetaMock).getNumero();
    }

    @Test
    public void pagoEnCurso_conTarjetaNula_noDebeLanzarExcepcion() {
        // Act & Assert
        assertDoesNotThrow(() -> pagoControlador.pagoEnCurso(null));
    }

    @Test
    public void retenerCredito_conTarjetaValida_debeRetenerFondos() {
        // Act
        pagoControlador.retenerCredito(tarjetaMock);

        // Assert
        verify(tarjetaMock).setFondosRetenidos(anyFloat());
    }

    @Test
    public void cancelarRetencion_conTarjetaValida_debeLiberarFondos() {
        // Act
        pagoControlador.cancelarRetencion(tarjetaMock);

        // Assert
        verify(tarjetaMock).setFondosRetenidos(0);
    }

    @Test
    public void generarFactura_conFacturaValida_debeRetornarFacturaGenerada() {
        // Act
        Factura resultado = pagoControlador.generarFactura(facturaMock);

        // Assert
        assertNotNull(resultado, "Debe retornar una factura no nula");
    }

    @Test
    public void generarFactura_conFacturaNula_debeRetornarNull() {
        // Act
        Factura resultado = pagoControlador.generarFactura(null);

        // Assert
        assertNull(resultado, "Debe retornar null con factura nula");
    }

    @Test
    public void guardarFactura_conFacturaValida_debeAlmacenarFactura() {
        // Act
        pagoControlador.guardarFactura(facturaMock);

        // Assert - Verificar que la factura se puede recuperar
        Factura recuperada = pagoControlador.verFactura(facturaMock);
        assertNotNull(recuperada, "Debe recuperar la factura guardada");
    }

    @Test
    public void eliminarFactura_conFacturaValida_debeEliminarFactura() {
        // Arrange - Guardar primero la factura
        pagoControlador.guardarFactura(facturaMock);

        // Act
        pagoControlador.eliminarFactura(facturaMock);

        // Assert - Verificar que la factura ya no se puede recuperar
        Factura recuperada = pagoControlador.verFactura(facturaMock);
        assertNull(recuperada, "No debe recuperar la factura eliminada");
    }

    @Test
    public void verFacturas_conFacturasGuardadas_debeRetornarListaNoVacia() {
        // Arrange - Guardar algunas facturas
        pagoControlador.guardarFactura(facturaMock);

        // Act
        List<Factura> facturas = pagoControlador.verFacturas();

        // Assert
        assertNotNull(facturas, "Debe retornar una lista no nula");
        assertFalse(facturas.isEmpty(), "La lista no debe estar vacía");
    }
}
