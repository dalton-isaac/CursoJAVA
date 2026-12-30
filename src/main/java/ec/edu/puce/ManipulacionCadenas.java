package ec.edu.puce;

public class ManipulacionCadenas {
    public static void main (String[]args) {

        String nombre = "Isaac ";
        //metodo length
        //nombre.length();
        System.out.println("Mi nombre tiene : " + nombre.length() +" letras");
        //Metodo Char
        System.out.println("La primera letra de mi nombre es : " + nombre.charAt(0));
        //System.out.println("La ultima letra de mi nombre es : " + nombre.charAt(nombre.length()-1));

        //Metodo Substring
        String frase = " Hoy es un estupendo dia para aprender a programar JAVAS";
        String subacadena =  frase.substring(4, 6);
        //System.out.println("Hoy " + subacadena + " viernes");
        System.out.println(subacadena);

        //metodo equals
        /*
        String alumno1 = "Dalton";
        String alumno2 = "Dalton";

        System.out.println(alumno1.equals(alumno2));

        */
        String alumno1 = "Dalton";
        String alumno2 = "dalton";

        System.out.println(alumno1.equalsIgnoreCase(alumno2));
    }
}
