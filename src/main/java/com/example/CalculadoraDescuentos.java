package com.example;

public class CalculadoraDescuentos {

    public static double calcularPrecioFinal(double precioOriginal, double porcentajeDescuento) {
        // 2. Si el precio original es menor o igual que 0 → IllegalArgumentException
        if (precioOriginal <= 0) {
            throw new IllegalArgumentException("El precio original debe ser mayor que cero");
        }

        // 1. Si el porcentaje de descuento es menor que 0 o mayor que 100 → IllegalArgumentException
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }

        // cálculo normal: precioFinal = precioOriginal - (precioOriginal * descuento/100)
        double descuento = precioOriginal * (porcentajeDescuento / 100.0);
        double precioFinal = precioOriginal - descuento;

        // 3. método debe retornar el precio final con dos decimales
        return Math.round(precioFinal * 100.0) / 100.0;
    }
}
