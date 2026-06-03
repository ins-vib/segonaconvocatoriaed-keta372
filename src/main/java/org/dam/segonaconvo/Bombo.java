package org.dam.segonaconvo;

import java.util.ArrayList;
import java.util.Random;

public class Bombo implements MaquinaAleatoria {

    private ArrayList<Integer> boles;
    private Random random;
    private EstatBombo estatActual; // Referència a l'estat actual

    public Bombo(ArrayList<Integer> boles) {
        this.boles = new ArrayList<>(boles);
        this.random = new Random();
        this.estatActual = new EstatParat(); // Inicialment es troba en estat Parat
    }

    public void girar() {
        this.estatActual = new EstatGirant();
    }

    public void parar() {
        this.estatActual = new EstatParat();
    }

    @Override
    public int llencar() {
        // Deleguem el comportament segons l'estat actual en què es trobi el bombo
        return estatActual.llencar(this.boles, this.random);
    }
}