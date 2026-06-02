package org.dam.segonaconvo;

import java.util.ArrayList;
import java.util.Random;

public class Bombo implements MaquinaAleatoria {

    private ArrayList<Integer> boles;
    private Random random;

    public Bombo(ArrayList<Integer> boles) {
        this.boles = new ArrayList<>(boles);
        this.random = new Random();
    }

    @Override
    public int llencar() {

        if (boles.isEmpty()) {
            throw new IllegalStateException("El bombo està buit");
        }

        int posicio = random.nextInt(boles.size());
        return boles.remove(posicio);
    }
}
