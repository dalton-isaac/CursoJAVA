package ec.edu.puce;

import java.math.BigInteger;

public class ClasesMath {
    public static void main (String[]args){
        //metodo pow

        int potencia = (int)Math.pow(25,321);
        System.out.println(potencia);

        //clase BigInteger

        BigInteger base = BigInteger.valueOf(25);
        BigInteger potenciaBig = base.pow(321);
        System.out.println(potenciaBig);

        //metodo random
        //math.round()
        //int aleatorio=(int)(Math.random()*100);
        int aleatorio=Math.round((float)(Math.random()*100));
        System.out.println(aleatorio);

        //metodo abs
        int absoluto=Math.abs(-45);
        System.out.println(absoluto);

        //metodo max
        int mayor = Math.max(3,7);
        System.out.println(mayor);
    }
}
