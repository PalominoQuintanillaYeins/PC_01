package com.mycompany.pc_01;

import java.util.Scanner;

public class siguienteSegundo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int horas, minutos, segundos;

        // Entrada de datos
        System.out.println("Ingrese las horas (0-23): ");
        horas = sc.nextInt();

        System.out.println("Ingrese los minutos (0-59): ");
        minutos = sc.nextInt();

        System.out.println("Ingrese los segundos (0-59): ");
        segundos = sc.nextInt();

        if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59 || segundos < 0 || segundos > 59) {
            System.out.println("Error: valores ingresados inválidos.");
            return;
        }

        segundos++;

        if (segundos == 60) {
            segundos = 0;
            minutos++;

            if (minutos == 60) {
                minutos = 0;
                horas++;

                if (horas == 24) {
                    horas = 0;
                }
            }
        }

        System.out.printf("El siguiente segundo es: %02d:%02d:%02d\n", horas, minutos, segundos);

    }
}
