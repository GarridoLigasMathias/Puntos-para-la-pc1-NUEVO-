/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosss;



import java.util.Scanner;

public class EJERCICIOSSS {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        int hora, minuto, segundo;

        
        System.out.print("Ingrese la hora (0-23): ");
        hora = sc.nextInt();

        System.out.print("Ingrese los minutos (0-59): ");
        minuto = sc.nextInt();

        System.out.print("Ingrese los segundos (0-59): ");
        segundo = sc.nextInt();

        
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59) {
            System.out.println("Error: Hora inválida");
        } else {

           
            segundo++;

            if (segundo > 59) {
                segundo = 0;
                minuto++;

                if (minuto > 59) {
                    minuto = 0;
                    hora++;

                    if (hora > 23) {
                        hora = 0;
                    }
                }
            }
           
            System.out.printf("Hora siguiente: %02d:%02d:%02d%n", hora, minuto, segundo);
        }

        sc.close();
    }
}
    }
    
}
