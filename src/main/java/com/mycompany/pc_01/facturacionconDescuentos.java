package com.mycompany.pc_01;

import java.util.Scanner;

public class facturacionconDescuentos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el precio unitario del producto : ");
        double precio = sc.nextDouble();

        System.out.println("Ingrese la cantidad comprada: ");
        int cantidad = sc.nextInt();

        double subtotal = precio * cantidad;

        double porcentaje = 0;

        if (cantidad >= 1 && cantidad <= 5) {
            porcentaje = 0;
        } else if (cantidad <= 15) {
            porcentaje = 0.08;
        } else if (cantidad <= 30) {
            porcentaje = 0.12;
        } else {
            porcentaje = 0.20;
        }

        double descuento = subtotal * porcentaje;
        double total = subtotal - descuento;

        double bono = (total > 1000) ? 50 : 0;

        double totalFinal = total - bono;

        System.out.println("\n--- RECIBO DE COMPRA ---");
        System.out.printf("Subtotal: $ %.2f\n", subtotal);
        System.out.printf("Descuento por cantidad (%.0f%%): $ %.2f\n", porcentaje * 100, descuento);
        System.out.printf("Bono adicional aplicado: $ %.2f\n", bono);
        System.out.printf("Total final a pagar: $ %.2f\n", totalFinal);

    }
}
