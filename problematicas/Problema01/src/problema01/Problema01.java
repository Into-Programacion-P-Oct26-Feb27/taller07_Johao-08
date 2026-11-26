/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author johao
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String posicion;
        int edad;
        double estatura;
        boolean seguir = true;
        double promedioed = 0;
        double promedioest = 0;
        int vueltas = 0;

        String lista = "Listado de jugadores\n";

        String edades = "Listado de edades\n";

        while (seguir = true) {

            System.out.println("Ingrese el nombre del jugador:");
            nombre = entrada.nextLine();

            System.out.println("Ingrese la posicion del jugador:");
            posicion = entrada.nextLine();

            System.out.println("Ingrese la edad del jugador:");
            edad = entrada.nextInt();

            System.out.println("Ingrese la estatura del jugador:");
            estatura = entrada.nextDouble();
            entrada.nextLine();

            lista = String.format("%s%s -%s-, edad %d, estura %.2f\n ",
                    lista,
                    nombre,
                    posicion,
                    edad,
                    estatura);

            edades = String.format("%s%d\n",
                    edades,
                    edad);

            vueltas = vueltas + 1;

            promedioed = (promedioed + edad) / vueltas;
            promedioest = (promedioest + estatura) / vueltas;

            String salir;

            System.out.println("Desea salir del ciclo, ingrese si.");
            salir = entrada.nextLine();

            if (salir.equals("si")) {
                seguir = false;
            }
        }
        System.out.printf("%s\n%s\nEl promedio de edad es:%.2f\n"
                + "El promedio de estatura es: %.2f", lista, edades, promedioed,
                promedioest);

    }

}
