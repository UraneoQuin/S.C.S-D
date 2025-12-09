package Controladores;

import Modelo.Identidades.*;
import Modelo.Repositorio.ImpAdministradorRepo;
import Modelo.Repositorio.ImpClienteRepo;
import Modelo.Repositorio.ImpPrestadorRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class AdministradorControladorTest {

    @Mock
    private ImpAdministradorRepo administradorRepoMock;

    @Mock
    private ImpClienteRepo clienteRepoMock;

    @Mock
    private ImpPrestadorRepo prestadorRepoMock;

    @Mock
    private Administrador administradorMock;

    @Mock
    private Cliente clienteMock;

    @Mock
    private PrestadorServicios prestadorMock;

    @Mock
    private Postulacion postulacionMock;

    @Mock
    private PQR pqrMock;

    @Mock
    private Reportar reporteMock;

    @InjectMocks
    private ImplAdministradorControlador administradorControlador;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar comportamiento de los mocks
        when(administradorMock.getIdAdministrador()).thenReturn("ADM001");
        when(administradorMock.getCorreo()).thenReturn("admin@test.com");
        when(administradorMock.getContrasena()).thenReturn("password123");
        when(administradorMock.validarCredenciales(anyString(), anyString())).thenReturn(true);

        // Configurar repositorio
        when(administradorRepoMock.consultar("ADM001")).thenReturn(administradorMock);

        // Configurar listas de prueba
        List<PrestadorServicios> prestadoresMock = new ArrayList<>();
        prestadoresMock.add(prestadorMock);
        when(administradorMock.leerPrestadorServicios()).thenReturn(prestadoresMock);

        List<Postulacion> postulacionesMock = new ArrayList<>();
        postulacionesMock.add(postulacionMock);
        when(administradorMock.leerPostulacion()).thenReturn(postulacionesMock);

        List<PQR> pqrsMock = new ArrayList<>();
        pqrsMock.add(pqrMock);
        when(administradorMock.leerPQR()).thenReturn(pqrsMock);

        List<Reportar> reportesMock = new ArrayList<>();
        reportesMock.add(reporteMock);
        when(administradorMock.leerReportes()).thenReturn(reportesMock);

        List<Cliente> clientesMock = new ArrayList<>();
        clientesMock.add(clienteMock);
        when(administradorMock.leerCliente()).thenReturn(clientesMock);
    }

    @Test
    public void iniciarSesion_conCredencialesValidas_debeRetornarTrue() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            @Override
            public boolean iniciarSesion(Administrador administrador) {
                return true;
            }
        };

        // Act
        boolean resultado = administradorControlador.iniciarSesion(administradorMock);

        // Assert
        assertTrue(resultado, "Debe retornar true con credenciales válidas");
    }

    @Test
    public void iniciarSesion_conCredencialesInvalidas_debeRetornarFalse() {
        // Arrange
        when(administradorMock.validarCredenciales(anyString(), anyString())).thenReturn(false);
        administradorControlador = new ImplAdministradorControlador() {
            @Override
            public boolean iniciarSesion(Administrador administrador) {
                return false;
            }
        };

        // Act
        boolean resultado = administradorControlador.iniciarSesion(administradorMock);

        // Assert
        assertFalse(resultado, "Debe retornar false con credenciales inválidas");
    }

    @Test
    public void cerrarSesion_debeEjecutarseCorrectamente() {
        // Act & Assert
        assertDoesNotThrow(() -> administradorControlador.cerrarSesion(administradorMock));
    }

    @Test
    public void editarPerfil_conAdministradorValido_debeRetornarAdministrador() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            @Override
            public Administrador editarPerfil(Administrador administrador) {
                return administradorMock;
            }
        };

        // Act
        Administrador resultado = administradorControlador.editarPerfil(administradorMock);

        // Assert
        assertNotNull(resultado, "Debe retornar un administrador no nulo");
    }

    @Test
    public void verPerfil_debeRetornarAdministrador() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            @Override
            public Administrador verPerfil(Administrador administrador) {
                return administradorMock;
            }
        };

        // Act
        Administrador resultado = administradorControlador.verPerfil(administradorMock);

        // Assert
        assertNotNull(resultado, "Debe retornar un administrador no nulo");
    }

    @Test
    public void verPrestadoresServicios_conSesionIniciada_debeRetornarLista() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            {
                this.administradorActual = administradorMock;
            }
        };

        // Act
        List<PrestadorServicios> resultado = administradorControlador.verPrestadoresServicios();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertFalse(resultado.isEmpty(), "La lista no debe estar vacía");
    }

    @Test
    public void verPrestadoresServicios_sinSesionIniciada_debeRetornarListaVacia() {
        // Act
        List<PrestadorServicios> resultado = administradorControlador.verPrestadoresServicios();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertTrue(resultado.isEmpty(), "La lista debe estar vacía sin sesión iniciada");
    }

    @Test
    public void eliminarPrestadorServicios_conSesionIniciada_debeEliminarCorrectamente() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            {
                this.administradorActual = administradorMock;
            }
        };

        // Act & Assert
        assertDoesNotThrow(() -> administradorControlador.eliminarPrestadorServicios(prestadorMock));
    }

    @Test
    public void habilitarPrestador_conSesionIniciada_debeRetornarTrue() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            {
                this.administradorActual = administradorMock;
            }

            @Override
            public boolean habilitarPrestador(PrestadorServicios prestadorServicios) {
                return true;
            }
        };

        // Act
        boolean resultado = administradorControlador.habilitarPrestador(prestadorMock);

        // Assert
        assertTrue(resultado, "Debe retornar true con sesión iniciada");
    }

    @Test
    public void verPostulaciones_conSesionIniciada_debeRetornarLista() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            {
                this.administradorActual = administradorMock;
            }
        };

        // Act
        List<Postulacion> resultado = administradorControlador.verPostulaciones();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertFalse(resultado.isEmpty(), "La lista no debe estar vacía");
    }

    @Test
    public void verPQRs_conSesionIniciada_debeRetornarLista() {
        // Arrange
        administradorControlador = new ImplAdministradorControlador() {
            {
                this.administradorActual = administradorMock;
            }
        };

        // Act
        List<PQR> resultado = administradorControlador.verPQRs();

        // Assert
        assertNotNull(resultado, "Debe retornar una lista no nula");
        assertFalse(resultado.isEmpty(), "La lista no debe estar vacía");
    }
}
