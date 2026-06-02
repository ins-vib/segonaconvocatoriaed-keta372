package org.dam.segonaconvo;

import java.util.ArrayList;


public class SegonaConvo0487 {

    public static void main(String[] args) {
        System.out.println("Prova bombo loteria");
        ArrayList<Integer> boles = new ArrayList<>();
        boles.add(1); boles.add(5); boles.add(12);
        MaquinaAleatoria bombo = new Bombo(boles);
        int numero = bombo.llencar();
        System.out.println("Ha sortit el "+ numero);
    }
}
