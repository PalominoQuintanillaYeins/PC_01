package com.mycompany.pc_01;

import java.util.Scanner;

public class conversorMultiunidades {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la distancia en metros: ");
        double metros = sc.nextDouble();

        System.out.println("\nSeleccione la unidad de destino:");
        System.out.println("1. Kilómetros");
        System.out.println("2. Centímetros");
        System.out.println("3. Milímetros");
        System.out.println("4. Pulgadas");
        System.out.println("5. Pies");

        System.out.print("Opción elegida: ");
        int opcion = sc.nextInt();

        double resultado;

        switch (opcion) {
            case 1:
                resultado = metros * 0.001;
                System.out.printf("\nResultado: %.3f metros equivalen a %.3f kilómetros\n", metros, resultado);
                break;
            case 2:
                resultado = metros * 100;
                System.out.printf("\nResultado: %.3f metros equivalen a %.3f centímetros\n", metros, resultado);
                break;
            case 3:
                resultado = metros * 1000;
                System.out.printf("\nResultado: %.3f metros equivalen a %.3f milímetros\n", metros, resultado);
                break;
            case 4:
                resultado = metros * 39.3701;
                System.out.printf("\nResultado: %.3f metros equivalen a %.3f pulgadas\n", metros, resultado);
                break;
            case 5:
                resultado = metros * 3.28084;
                System.out.printf("\nResultado: %.3f metros equivalen a %.3f pies\n", metros, resultado);
                break;
            default:
                System.out.println("\nOpción inválida");
        }
    }
}
