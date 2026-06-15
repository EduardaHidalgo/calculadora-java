package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    Calculadora calculadora = new Calculadora();

    @Test
    void testarSomaPositivos() {
        assertEquals(10, calculadora.somar(5,5));
    }

    @Test
    void testarSomaNegativos() {
        assertEquals(-10, calculadora.somar(-5,-5));
    }

    @Test
    void testarSomaZero() {
        assertEquals(5, calculadora.somar(5,0));
    }

    @Test
    void testarSubtracao() {
        assertEquals(3, calculadora.subtrair(5,2));
    }

    @Test
    void testarMultiplicacao() {
        assertEquals(20, calculadora.multiplicar(4,5));
    }

    @Test
    void testarDivisao() {
        assertEquals(2, calculadora.dividir(10,5));
    }

    @Test
    void testarDivisaoPorZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.dividir(10,0)
        );
    }
}