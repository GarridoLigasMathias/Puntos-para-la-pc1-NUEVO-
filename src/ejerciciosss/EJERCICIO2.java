/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosss;

import java.util.Scanner;


public class EJERCICIO2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double prom, montoB, montoF, montoD, descuento;
        int pagoContado, desPorcentaje;

        descuento = 0;
        
        System.out.print("Ingrese la pension base: ");
        montoB = sc.nextDouble();
        System.out.print("Ingrese el promedio ponderado: ");
        prom = sc.nextDouble();
        System.out.print("Pagara al contado? (1:Si / 2:No): ");
        pagoContado = sc.nextInt();

        
        
        if (prom >= 18 && prom <= 20) {
            descuento = 0.20;
        } else if (prom >= 15 && prom < 18) {
            descuento = 0.10;
        } else if (prom >= 13 && prom < 15) {
            descuento = 0.05;
        } else {
            descuento = 0;
        }

        montoD = montoB * descuento;

        double bonoEx;
        if (pagoContado == 1) {
            bonoEx = 50.0;
        } else {
            bonoEx = 0.0;
        }

        montoF = montoB - montoD - bonoEx;
        desPorcentaje = (int) (descuento * 100);
        System.out.println("\n---DESGLOSE DE MATRICULA---");
        System.out.printf("Pension Base: S/ %.2f%n", montoB);
        System.out.printf("Descuento promedio (%d%%): S/ %.2f%n", desPorcentaje, montoD);
        System.out.printf("Bono al pago contado: S/ %.2f%n", bonoEx);
        System.out.printf("Monto Final a pagar: S/ %.2f%n", montoF);

        sc.close();
    }
}

