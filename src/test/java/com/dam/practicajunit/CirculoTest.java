/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author PC
 */
public class CirculoTest {
    @Test
    public void testConstructorVacio() {
        Circulo c = new Circulo();
        assertEquals(0.0, c.getRadio(), "El radio debería ser 0");
    }
    
    @Test
    public void testGetRadio() {
        Circulo c = new Circulo(5.0);
        double esperado = 5.0;
        double real = c.getRadio();
        assertEquals(esperado, real);
    }
    
    @Test
    public void testSetRadio() {
        Circulo c = new Circulo(2.0);
        c.setRadio(10.0);
        assertEquals(10.0, c.getRadio());
    }
    
    @Test
    public void testCalcularArea() {
        Circulo c = new Circulo(1.0);
        double esperado = Math.PI; // PI * 1^2
        double real = c.calcularArea();
        assertEquals(esperado, real, 0.0); // Margen de error 0.0
    }
    
    @Test
    public void testCalcularPerimetro() {
        Circulo c = new Circulo(2.0);
        double esperado = Math.PI * 4; // PI * radio * 2
        double real = c.calcularPerimetro();
        assertEquals(esperado, real, 0.01); // Margen de error 0.01
    }
    
    @Test
    public void testMostrarRadio() {
        Circulo c = new Circulo(4.0);
        double esperado = 4.0;
        double real = Circulo.mostrarRadio(c);
        assertEquals(esperado, real);
    }
    public CirculoTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }


    /**
     * Test of calcularArea method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testCalcularArea() {
        System.out.println("calcularArea");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.calcularArea();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of calcularPerimetro method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testCalcularPerimetro() {
        System.out.println("calcularPerimetro");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.calcularPerimetro();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testGetRadio() {
        System.out.println("getRadio");
        Circulo instance = new Circulo();
        double expResult = 0.0;
        double result = instance.getRadio();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testSetRadio() {
        System.out.println("setRadio");
        double radio = 0.0;
        Circulo instance = new Circulo();
        instance.setRadio(radio);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of mostrarNombre method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testMostrarNombre() {
        System.out.println("mostrarNombre");
        Circulo instance = new Circulo();
        instance.mostrarNombre();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of mostrarRadio method, of class Circulo.
     */
    @org.junit.jupiter.api.Test
    public void testMostrarRadio() {
        System.out.println("mostrarRadio");
        Circulo circulito = null;
        double expResult = 0.0;
        double result = Circulo.mostrarRadio(circulito);
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
