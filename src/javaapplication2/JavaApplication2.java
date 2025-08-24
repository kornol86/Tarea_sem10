/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author MAU PALACIOS
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [][] matriz={
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        
        };
        
        for (int x = 0; x < matriz.length; x++){
        for (int y = 0; y < matriz[x].length; y++) {
        System.out.print(matriz [x][y]+ (y== matriz[x].length -1? "" : "") );
        }
        System.out.println();
        }
         matriz[2][2]=200;
        for (int x = 0; x < matriz.length; x++) { 
            for (int y = 0; y < matriz[x].length; y++) { 
                System.out.print(matriz[x][y] + (y == matriz[x].length - 1 ? "" : " "));
        } } System.out.println();
    }
}    

