/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosss;
import java.util.Scanner;
public class EJERCICIO3 {
    public class Problema3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sol, resultado;
        int eleccion;
        String abreviatura;

        System.out.print("Ingrese la cantidad en Soles (PEN): ");
        sol = sc.nextDouble();

        System.out.println("Seleccione la moneda destino (1-4): ");
        System.out.println("1. Dolares Americanos (USD)");
        System.out.println("2. Euros (EUR)");
        System.out.println("3. Libras Esterlinas (GBP)");
        System.out.println("4. Pesos Mexicanos (MXN)");
        eleccion = sc.nextInt();

        System.out.println("Opcion elegida: " + eleccion);

        switch (eleccion) {
            case 1-> {
                resultado = sol * 0.27;
                     abreviatura = "USD";
              } 

            case 2-> {
                   resultado = sol * 0.25;
                     abreviatura = "EUR";
                
            }
            case 3 ->{
                resultado = sol * 0.21;
                abreviatura = "GBP";
           }

            case 4->{
                resultado = sol * 4.50;
                abreviatura = "MXN";
           }

            default ->{
                System.out.println("\nmoneda desconocida");           
                return;
            }

        } }}

  }
    


