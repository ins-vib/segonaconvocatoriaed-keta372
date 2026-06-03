package org.dam.segonaconvo;

import java.util.ArrayList;
import java.util.Random;

public class EstatParat implements EstatBombo {
    @Override
    public int llencar(ArrayList<Integer> boles, Random random) {
        if (boles.isEmpty()) {
            throw new IllegalStateException("El bombo està buit");
        }
        int posicio = random.nextInt(boles.size());
        return boles.remove(posicio);
    }
}