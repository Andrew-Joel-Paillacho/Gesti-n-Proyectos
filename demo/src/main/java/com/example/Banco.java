package com.example;

public class Banco {

    private double saldo;

    // este es un metodo para mantener nuestro saldo
    public Banco(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // metodo para depositar dinero
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso: " + monto);
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    // metodo para retirar dinero
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor que cero.");
        } else if (monto > saldo) {
            System.out.println("Fondos insuficientes. Saldo disponible: " + saldo);
        } else {
            saldo -= monto;
            System.out.println("Retiro exitoso: " + monto);
        }
    }

    // Método para consultar el saldo
    public double consultarSaldo() {
        return saldo;
    }

}
