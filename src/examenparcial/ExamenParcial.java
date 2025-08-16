/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenparcial;

import java.util.Scanner;

/**
 *
 * @author David Calderon
 */
public class ExamenParcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner sc = new Scanner(System.in);
        
        double suma = 0;
        double promedio;
        int nota;

        // Pedir 10 notas
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = sc.nextInt();
            suma += nota;
        }

        // Calcular promedio
        promedio = suma / 10;

        System.out.println("El promedio del alumno es: " + promedio);

        // Evaluar promedio
        if (promedio > 7) {
            System.out.println("PROMOCIONADO");
        } else if (promedio >= 4 && promedio <= 7) {
            System.out.println("REGULAR");
        } else {
            System.out.println("REPROBADO");
        }

        sc.close();
    }
}

