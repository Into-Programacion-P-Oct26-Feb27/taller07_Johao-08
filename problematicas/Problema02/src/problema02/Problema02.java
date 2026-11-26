/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

/**
 *
 * @author johao
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         int contador = 1;
        int limite = 10;
        int termino;
        String cadenaSerie = "";

        while (contador <= limite) {
            termino = contador * (contador + 1);
            cadenaSerie = String.format("%s%d\n", cadenaSerie, termino);
            contador = contador + 1;
        }

        System.out.printf("%s", cadenaSerie);
    }
    }

