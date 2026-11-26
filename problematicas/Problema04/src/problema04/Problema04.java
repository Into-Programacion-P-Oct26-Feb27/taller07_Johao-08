/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

/**
 *
 * @author johao
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int contador = 1;
        int limite = 8;
        int numerador = 1;
        int denominador;
        String signo;
        double valorTermino;
        double suma = 0;
        String cadenaSerie = "";

        while (contador <= limite) {
            denominador = (2 * contador) - 1;
            valorTermino = (double) numerador / denominador;

            if (contador % 2 != 0) {
                signo = "+";
                suma = suma + valorTermino;
            } else {
                signo = "-";
                suma = suma - valorTermino;
            }

            if (contador == 1) {
                cadenaSerie = String.format("%s%d/%d ",
                        cadenaSerie, numerador, denominador);
            } else {
                cadenaSerie = String.format("%s%s %d/%d ",
                        cadenaSerie, signo, numerador, denominador);
            }

            contador = contador + 1;
        }

        String resultadoFinal = String.format("%s\nResultado: %.2f\n", cadenaSerie, suma);
        System.out.printf("%s", resultadoFinal);
    }

}
