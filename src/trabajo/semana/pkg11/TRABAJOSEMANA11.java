/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo.semana.pkg11;

/**
 *
 * @author GF65
 */
import java.util.Scanner;
public class TRABAJOSEMANA11 {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       int filas = 5;
       int columnas = 5;
    int[][] matriz = new int[filas][columnas];
      System.out.print ("Ingresa los valores para la matriz 5x5:");
      for (int i = 0; i < filas;i++){
      for (int j=0;j<columnas;j++){
       System.out.print ("Fila"+(i+1)+",Columna"+(j+1)+":");
         matriz[i][j] = sc.nextInt();   
      }
      }
    System.out.println("/nMatriz resultante:");
        for (int i=0;i<filas;i++){
        for (int j=0;j<columnas;j++){
         System.out.printf("%4d",matriz[i][j]);
        }
        System.out.println();// New line after each row
     }
}
 }   

