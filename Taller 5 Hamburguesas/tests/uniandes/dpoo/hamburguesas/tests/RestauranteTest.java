package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;
import uniandes.dpoo.hamburguesas.excepciones.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class RestauranteTest {
    
    private Restaurante restaurante;
    private File archivoIngredientes;
    private File archivoMenu;
    private File archivoCombos;
    private ProductoMenu producto;
    
    @BeforeEach
    
    void setUp() throws IOException {
        restaurante = new Restaurante();
        producto  = new ProductoMenu("Hamburgesa", 30000);
        
        File carpetaFacturas = new File("./facturas/");
 
        archivoIngredientes = File.createTempFile("ingredientes", ".txt");
        archivoMenu = File.createTempFile("menu", ".txt");
        archivoCombos = File.createTempFile("combos", ".txt");
        

        try (FileWriter w = new FileWriter(archivoIngredientes)) {
            w.write("Queso Costeño;2000\nLechuga;500\n");
        }
        try (FileWriter w = new FileWriter(archivoMenu)) {
            w.write("Hamburguesa;30000\nPapas;8000\n");
        }
        try (FileWriter w = new FileWriter(archivoCombos)) {
            w.write("Combo WOW;15%;Hamburguesa;Papas\n");
        }
    }
    	
    @Test
    void testRestauranteInicialVacio() {
        assertNull(restaurante.getPedidoEnCurso(), "El restaurante no debería tener pedidos en curso al iniciar.");
        assertEquals(0, restaurante.getPedidos().size(), "La lista de pedidos históricos debería estar vacía.");
    }

    
    @Test
    void testIniciarPedido() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Sara C", "Calle 134");
        assertNotNull(restaurante.getPedidoEnCurso());
        assertEquals("Sara C", restaurante.getPedidoEnCurso().getNombreCliente());
    }
    
    @Test
    void testIniciarPedidoCuandoYaHayUno() throws YaHayUnPedidoEnCursoException {
        restaurante.iniciarPedido("Sara C", "Calle 134");
        
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
            restaurante.iniciarPedido("Otro Cliente", "Otra Calle");
        });
    }
    
    @Test

    void testCargarProductoRepetidoEnMenu() throws IOException {
        File menuRepetido = File.createTempFile("menuRep", ".txt");
        try (FileWriter w = new FileWriter(menuRepetido)) {
            w.write("Hamburguesa;30000\nHamburguesa;25000\n");
        }
        
        assertThrows(ProductoRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientes, menuRepetido, archivoCombos);
        });
        
        menuRepetido.delete();
    }


    @Test
    void testCerrarYGuardarPedido() throws Exception {
        restaurante.iniciarPedido("Sara C", "Calle 134");
        restaurante.getPedidoEnCurso().agregarProducto(producto);
        
        restaurante.cerrarYGuardarPedido();
        
        assertNull(restaurante.getPedidoEnCurso());
    }
    
    @Test
    void testCerrarPedidoLanzaExcepcion() {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {
            restaurante.cerrarYGuardarPedido();
        }, "El sistema permitió cerrar un pedido cuando no había ninguno en curso.");
    }
    
    @Test
    void testCargarIngredientes() throws Exception {
        restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
        
        assertEquals(2, restaurante.getIngredientes().size());
        assertEquals("Queso Costeño", restaurante.getIngredientes().get(0).getNombre());
        assertEquals(2000, restaurante.getIngredientes().get(0).getCostoAdicional());
    }
    

    @Test
    void testCargarMenu() throws Exception {
        restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
        
        assertEquals(2, restaurante.getMenuBase().size());
        assertEquals("Hamburguesa", restaurante.getMenuBase().get(0).getNombre());
        assertEquals(30000, restaurante.getMenuBase().get(0).getPrecio());
    }
    
    
    @Test
    void testCargarIngredienteRepetido() throws IOException {
        File repetido = File.createTempFile("repetido", ".txt");
        try (FileWriter w = new FileWriter(repetido)) {
            w.write("Queso Costeño;2000\nQueso Costeño;2500\n");
        }
        
        assertThrows(IngredienteRepetidoException.class, () -> {
            restaurante.cargarInformacionRestaurante(repetido, archivoMenu, archivoCombos);
        });
        
        repetido.delete();
    }
    
    @Test
    void testCargarProductoFaltanteEnCombo() throws IOException {
        File combosFal = File.createTempFile("combosFal", ".txt");
        try (FileWriter w = new FileWriter(combosFal)) {
            w.write("Combo Mal;15%;ProductoInexistente;Papas\n");
        }
        
        assertThrows(ProductoFaltanteException.class, () -> {
            restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, combosFal);
        });
        
        combosFal.delete();
    }
     
}


