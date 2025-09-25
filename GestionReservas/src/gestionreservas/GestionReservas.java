/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionreservas;

import java.util.Scanner;

/**
 *
 * @author Cetecom
 */
public class GestionReservas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int op = 0;
        
        while (op != 5){
            System.out.println("[1]. Agregar Cliente");
            System.out.println("[2]. Agregar Evento");
            System.out.println("[3]. Agregar Lugar");
            System.out.println("[4]. Agregar Reservas");
            System.out.println("[5]. Salir");
            System.out.println("Selecciones una opcion (1-7)");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    System.out.println("--- AGREGAR CLIENTE ---");
                    break;
                case 2:
                    System.out.println("--- AGREGAR EVENTO ---");
                    break;
                case 3:
                    System.out.println("--- AGREGAR LUGAR ---");
                    break;
                case 4:
                    System.out.println("--- AGREGAR RESERVA ---");
                    break;
                case 5:
                    System.out.println("--- SALIR ---");
                    break;
                default:
                    System.out.println("Opcion inválida...");
                    
            }
            
        }
    }
    
}
