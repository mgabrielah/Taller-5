package uniandes.dpoo.hamburguesas.tests;
import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ComboTest {
	
	private Combo comboFantastico;
    private ProductoMenu producto1;
    private ProductoMenu producto2;
    private ProductoMenu producto3;
    
    @BeforeEach
    void setUp() {
        producto1 = new ProductoMenu("Hamburguesa", 30000);
        producto2 = new ProductoMenu("Papas", 8000);
        producto3 = new ProductoMenu("Gaseosa", 4500);
        
        ArrayList<ProductoMenu> productosCombo = new ArrayList<>();
        productosCombo.add(producto1);
        productosCombo.add(producto2);
        productosCombo.add(producto3);
        
        comboFantastico = new Combo("Fantastico", 0.15, productosCombo);
    }
    
    @Test
    void testGetNombre() {
        assertEquals("Fantastico", comboFantastico.getNombre(), "El nombre del combo no coincide");
    }
    
    
    @Test
    void testGetPrecio() {
        assertEquals(36125, comboFantastico.getPrecio(), "El precio del combo Fantastico no coincide");
    }
    
    
    @Test
    void testGenerarTextoFactura() {
        String texto = comboFantastico.generarTextoFactura();
        
        assertTrue(texto.contains("Combo Fantastico"));
        assertTrue(texto.contains("Descuento: 0.15")); 
        assertTrue(texto.contains("36125")); 
    }
}
