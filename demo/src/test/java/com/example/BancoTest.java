package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class BancoTest {

    @Test
    public void saldoInicialCero() {
        Banco banco = new Banco(0);
        assertEquals(0.0, banco.consultarSaldo(), 0.001);
    }

    @Test
    public void depositarTest() {
        Banco banco = new Banco(0);
        banco.depositar(200);
        assertEquals(200.0, banco.consultarSaldo(), 0.001);
    }

    @Test
    public void depositarNegativo() {
        Banco banco = new Banco(0);
        banco.depositar(-200);
    }

    @Test
    public void retirarTest() {
        Banco banco = new Banco(0);
        banco.depositar(300);
        banco.retirar(150);
        assertEquals(150.0, banco.consultarSaldo(), 0.001);
    }

    @Test
    public void retiroExceso() {
        Banco banco = new Banco(0);
        banco.retirar(200);
    }

    @Test
    public void retiroIferior() {
        Banco banco = new Banco(0);
        banco.retirar(-200);
    }

}
