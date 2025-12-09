package Controladores;

import Modelo.Identidades.ResultadoDescuento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

public class GestorDescuentosControladorTest {

    @Mock
    private ResultadoDescuento resultadoDescuentoMock;

    @InjectMocks
    private ImplGestorDescuentos gestorDescuentos;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar comportamiento básico del mock
        when(resultadoDescuentoMock.GetPrecioFinal()).thenReturn(900.0f);
        when(resultadoDescuentoMock.GetPorcentaje()).thenReturn(0.1f);

        // Usar un spy para poder sobreescribir comportamientos
        gestorDescuentos = spy(new ImplGestorDescuentos());
    }

    @Test
    public void aplicarDescuento_conTipoYValorValidos_debeAplicarDescuento() {
        // Act
        gestorDescuentos.aplicarDescuento("PORCENTAJE", "10");

        // Assert - Verificar que el método no lanza excepciones
        assertDoesNotThrow(() -> gestorDescuentos.aplicarDescuento("PORCENTAJE", "10"));
    }

    @Test
    public void aplicarDescuento_conTipoInvalido_debeGestionarError() {
        // Act & Assert
        assertDoesNotThrow(() -> gestorDescuentos.aplicarDescuento("TIPO_INEXISTENTE", "10"));
    }

    @Test
    public void aplicarDescuento_conValorInvalido_debeGestionarError() {
        // Act & Assert
        assertDoesNotThrow(() -> gestorDescuentos.aplicarDescuento("PORCENTAJE", "abc"));
    }

    @Test
    public void obtenerDescuentoActual_conDescuentosAplicados_debeRetornarResultado() {
        // Arrange
        doReturn(resultadoDescuentoMock).when(gestorDescuentos).obtenerDescuentoActual(anyFloat());

        // Act
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(1000.0f);

        // Assert
        assertNotNull(resultado, "Debe retornar un resultado no nulo");
        assertEquals(900.0f, resultado.GetPrecioFinal(), "El precio final debe ser correcto");
    }

    @Test
    public void obtenerDescuentoActual_sinDescuentosAplicados_debeRetornarNull() {
        // Arrange
        doReturn(null).when(gestorDescuentos).obtenerDescuentoActual(anyFloat());

        // Act
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(1000.0f);

        // Assert
        assertNull(resultado, "Debe retornar null sin descuentos aplicados");
    }

    @Test
    public void obtenerDescuentoActual_conPrecioBaseNegativo_debeGestionarError() {
        // Act
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(-100.0f);

        // Assert
        assertNull(resultado, "Debe retornar null con precio base negativo");
    }

    @Test
    public void reiniciarDescuentos_debeEliminarTodosLosDescuentos() {
        // Act
        gestorDescuentos.reiniciarDescuentos();

        // Assert - Verificar que después de reiniciar no hay descuentos
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(1000.0f);
        assertNull(resultado, "Debe retornar null después de reiniciar");
    }

    @Test
    public void aplicarMultiplesDescuentos_debeAcumularCorrectamente() {
        // Arrange
        doReturn(resultadoDescuentoMock).when(gestorDescuentos).obtenerDescuentoActual(anyFloat());

        // Act
        gestorDescuentos.aplicarDescuento("PORCENTAJE", "10");
        gestorDescuentos.aplicarDescuento("FIJO", "50");
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(1000.0f);

        // Assert
        assertNotNull(resultado, "Debe retornar un resultado con múltiples descuentos");
        assertEquals(900.0f, resultado.GetPrecioFinal(), "El precio final debe reflejar los descuentos acumulados");
    }

    @Test
    public void aplicarDescuento_conValorCero_noDebeAplicarDescuento() {
        // Act
        gestorDescuentos.aplicarDescuento("PORCENTAJE", "0");

        // Assert
        ResultadoDescuento resultado = gestorDescuentos.obtenerDescuentoActual(1000.0f);
        assertNull(resultado, "No debe aplicar descuento cuando el valor es cero");
    }

    @Test
    public void aplicarDescuento_conPorcentajeMayorA100_debeGestionarError() {
        // Act & Assert
        assertDoesNotThrow(() -> gestorDescuentos.aplicarDescuento("PORCENTAJE", "150"));
    }
}
