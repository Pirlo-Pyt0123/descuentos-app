package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescuentosTest {

    // 4. Si el descuento es 0, el precio final es igual al original.
    @Test
    void descuentoCeroDevuelveMismoPrecio() {
        assertEquals(100.0,
                CalculadoraDescuentos.calcularPrecioFinal(100.0, 0.0));
    }

    // 5. Si el descuento es 100, el precio final debe ser 0.
    @Test
    void descuentoCienDevuelveCero() {
        assertEquals(0.0,
                CalculadoraDescuentos.calcularPrecioFinal(100.0, 100.0));
    }

    // Caso de descuento normal, verifica dos decimales.
    @Test
    void descuentoVeintePorciento() {
        assertEquals(80.0,
                CalculadoraDescuentos.calcularPrecioFinal(100.0, 20.0));
    }

    // 2. precio original <= 0 lanza IllegalArgumentException
    @Test
    void precioOriginalMenorOIgualCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraDescuentos.calcularPrecioFinal(0.0, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraDescuentos.calcularPrecioFinal(-5.0, 10.0));
    }

    // 1. porcentaje < 0 o > 100 lanza IllegalArgumentException
    @Test
    void porcentajeFueraDeRangoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraDescuentos.calcularPrecioFinal(100.0, -1.0));
        assertThrows(IllegalArgumentException.class,
                () -> CalculadoraDescuentos.calcularPrecioFinal(100.0, 101.0));
    }
}
