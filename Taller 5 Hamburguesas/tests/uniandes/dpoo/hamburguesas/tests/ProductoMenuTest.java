package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
    
    private ProductoMenu productoInicial;
    
    @BeforeEach 
    void setUp() throws Exception {
        productoInicial = new ProductoMenu("Hamburguesa", 30000);  
    }
     
    @Test
    void testGetNombre() {
        assertEquals("Hamburguesa", productoInicial.getNombre(), "El nombre no coincide con el producto");
    }
    
    @Test  
    void testGetPrecio() {
        assertEquals(30000, productoInicial.getPrecio());
    }
}