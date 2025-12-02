package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class CalculadoraTest {

    @Test
    public void sumarTest() {
        Calculadora c1 = new Calculadora();
        assertEquals(4, c1.sumar(2, 2));
    }

    @Test
    public void restaTest() {
        Calculadora c1 = new Calculadora();
        assertEquals(4, c1.resta(6, 2));
    }

    @Test
    public void multiplicacionTest() {
        Calculadora c1 = new Calculadora();
        assertEquals(4, c1.multiplicacion(2, 2));
    }

    @Test
    public void divisionCero() {
        Calculadora c1 = new Calculadora();
        try {
            c1.division(8, 0);
            fail("se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("El divisor no puede ser cero", e.getMessage());
        }
        assertEquals(4, c1.sumar(2, 2));
    }

    @Test
    public void divisionTest() {
        Calculadora c1 = new Calculadora();
        assertEquals(4, c1.division(12, 3));
    }

}
