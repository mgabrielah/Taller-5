package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class ProductoAjustadoTest {
	
	private ProductoAjustado productoA;
	private ProductoMenu productoBase;
	
	@BeforeEach
	void setUp( ) throws Exception
	{
		productoBase = new ProductoMenu("Hamburguesa", 30000);		
		productoA = new ProductoAjustado(productoBase);
		Ingrediente quesoCosteno = new Ingrediente("Queso costeño ", 2000);
		Ingrediente lechuga = new Ingrediente("Lechuga", 1000);
		productoA.agregarIngrediente(quesoCosteno);
	    productoA.quitarIngrediente(lechuga); 
	}
	
	@Test
    void testGetNombre() {
        assertEquals("Hamburguesa", productoA.getNombre(), "El nombre del producto ajustado no coincide con el base.");
    }
	
	@Test
	void testGetPrecio() {
		assertEquals(32000, productoA.getPrecio(), "No es el precio esperado");
	}
	
	@Test
	void testGenerarTextoFactura() {
	    
	    String textoEsperado = 
	        "Hamburguesa\n" +
	        "            30000\n" +
	        "    +Queso costeño                 2000\n" +
	        "    -Lechuga\n" +
	        "            32000\n";
	         
	    String textoGenerado = productoA.generarTextoFactura();
	    
	    assertEquals(textoEsperado, textoGenerado, "El texto de la factura generada tiene problemas de formato o calculo.");
	}
	
}