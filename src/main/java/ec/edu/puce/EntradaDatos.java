
package ec.edu.puce;

import java.util.Scanner;

public class EntradaDatos {
    public static void main (String[]args){

        //Clase Scanner
        //Se crea un objeto Scanner para leer la entrada del usuario
        Scanner entrada = new Scanner(System.in);
        //Se muestra un mensaje para que el usuario ingrese su nombre
        System.out.println("Ingrese su nombre: ");
        //Se lee la entrada del usuario y se almacena en la variable nombre_usuario
        String nombre_usuario = entrada.nextLine();
        //Se muestra un mensaje para que el usuario ingrese su edad
        System.out.println("Ingrese su edad: ");
        //Variable para almacenar la edad del usuario
        int edad = entrada.nextInt();
        //Se muestra un mensaje de bienvenida con el nombre del usuario y se concatena con la edad
        System.out.println("Hola " + nombre_usuario + " tienes " + edad + " años");

        //para cerrar el objeto Scanner
        //entrada.close();
    }
}
