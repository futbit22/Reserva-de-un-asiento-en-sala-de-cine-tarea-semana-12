package javaapplication17;

import java.util.Scanner;

public class JavaApplication17 {

    public static void main(String[] args) {
        int[][] asientos = new int[3][4];
        Scanner leer = new Scanner(System.in);
        System.out.println("ingrese fila (0 a 2):");
        int f = leer.nextInt();
        System.out.println("Ingrese columna (0 a 3): ");
        int c = leer.nextInt();
        if (f >= 0 && f <= 2 && c >= 0 && c <= 3) {
            asientos[f][c] = 1;
            System.out.println("\nAsiento [" + f + "][" + c + "] reservado con éxito.\n");
        } else {
            System.out.println("\nError: Ubicación fuera de rango (Fila 0-2, Col 0-3).\n");
        }

      
        System.out.println("Estado de la sala:");
        for (int i = 0; i < 3; i++) {           
            for (int j = 0; j < 4; j++) {      
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();             
        }

        leer.close();

    }

}
