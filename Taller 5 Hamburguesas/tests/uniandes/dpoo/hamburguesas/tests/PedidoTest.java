package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PedidoTest {
    
    private Pedido pedido;
    private ProductoMenu gaseosa;
    private ProductoMenu papas;
    private Pedido pedido2;
    private ProductoMenu hamburguesa;
    
    @BeforeEach
    void setup() {
    	
    	Pedido.reiniciarNumP();  
        
        pedido = new Pedido("Sara C", "Cll 134");
        pedido2 = new Pedido("Ana S", "Cll 127");
        
        gaseosa = new ProductoMenu("Gaseosa", 4500);
        papas = new ProductoMenu("Papas", 8000);
        hamburguesa = new ProductoMenu("Hamburguesa", 30000);
    }
    
    @Test
    void testGetIdPedido() {
        assertEquals(0, pedido.getIdPedido(), "El ID del pedido no coincide");
        assertEquals(1, pedido2.getIdPedido(), "El ID del pedido no coincide");
    }
    
    @Test
    void testGetNombreCliente() {
        assertEquals("Sara C", pedido.getNombreCliente());
        assertEquals("Ana S", pedido2.getNombreCliente());       
    }
    
    @Test
    void testAgregarProducto() {
        pedido.agregarProducto(gaseosa); 
        pedido.agregarProducto(papas);
        
        String factura = pedido.generarTextoFactura();
        
        assertTrue(factura.contains("Gaseosa"), "Debe contener Gaseosa");
        assertTrue(factura.contains("Papas"), "Debe contener Papas");
        

    }
    
    @Test
    void testGetPrecioNetoPedido() {
        pedido.agregarProducto(papas);   
        pedido.agregarProducto(hamburguesa); 

        
        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("Precio Neto:  38000"), "El precio neto no coincide deberia ser 38000");
    }
    
    @Test
    void testGetPrecioIVAPedido() {
        pedido.agregarProducto(papas);     
        pedido.agregarProducto(hamburguesa); 

        
        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("IVA:          7220"), "El IVA no coincide debería ser 7220");
    }
    
    @Test
    void testGetPrecioTotalPedido() {
        pedido.agregarProducto(papas);      
        pedido.agregarProducto(hamburguesa); 
        String factura = pedido.generarTextoFactura();
        
        assertTrue(factura.contains("Precio Total: 45220"), "El precio total no coincide debería ser 45220");
    }
    
    @Test
    void testGenerarTextoFacturaCompleto() {
        pedido.agregarProducto(hamburguesa);
        pedido.agregarProducto(papas);
        
        String factura = pedido.generarTextoFactura();

        assertTrue(factura.contains("Cliente: Sara C"));
        assertTrue(factura.contains("Dirección: Cll 134"));
        assertTrue(factura.contains("----------------"));
        assertTrue(factura.contains("Hamburguesa"));
        assertTrue(factura.contains("Papas"));
        assertTrue(factura.contains("Precio Neto:  38000"));
        assertTrue(factura.contains("IVA:          7220"));
        assertTrue(factura.contains("Precio Total: 45220"));
    }
    
    
    
    @Test
    void testGuardarFactura() throws FileNotFoundException {
        // Preparar
        pedido.agregarProducto(hamburguesa);
        pedido.agregarProducto(papas);
        
        File archivoTemp = new File("factura_test.txt");
        
        // Ejecutar
        pedido.guardarFactura(archivoTemp);
        
        // Verificar que el archivo existe
        assertTrue(archivoTemp.exists(), "El archivo de factura no se creó");
        

        StringBuilder contenido = new StringBuilder();
        try (Scanner scanner = new Scanner(archivoTemp)) {
            while (scanner.hasNextLine()) {
                contenido.append(scanner.nextLine()).append("\n");
            }
        }
        
        String factura = contenido.toString();

        assertTrue(factura.contains("Cliente: Sara C"));
        assertTrue(factura.contains("Dirección: Cll 134"));
        assertTrue(factura.contains("Hamburguesa"));
        assertTrue(factura.contains("Papas"));
        assertTrue(factura.contains("Precio Neto:  38000"));
        assertTrue(factura.contains("IVA:          7220"));
        assertTrue(factura.contains("Precio Total: 45220"));

        archivoTemp.delete();
    }
}
