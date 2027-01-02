package ec.edu.puce;

import javax.swing.*;

public class EntradaDatos2 {
    public static void main(String[]args){
        //JOptionPane
        //Se crea una variable de tipo String para almacenar el nombre del usuario
        String nombre_usuario =JOptionPane.showInputDialog("Introduce tu nombre: ");
        //Se crea una variable de tipo int para almacenar la edad del usuario
        //Se utiliza Integer.parseInt para convertir la edad a un entero
        int edad=Integer.parseInt(JOptionPane.showInputDialog("Introduce la edad: "));
        //Se crea otra valio de tipo double para almacenar el salario del usuario
        double salario=Double.parseDouble(JOptionPane.showInputDialog("Introduce tu salario"));
        //Se muestra el mensaje con el nombre y la edad del usuario
        System.out.println("Te llamas: " + nombre_usuario + " y tienes " + edad + " años y " +
                "el proximo año tendras " + (edad+1) + " y tu salario es " + salario);


    }
}
