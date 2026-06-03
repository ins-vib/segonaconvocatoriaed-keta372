package org.dam.segonaconvo;

import java.util.ArrayList;
import java.util.Random;

public class EstatGirant implements EstatBombo {
    @Override
    public int llencar(ArrayList<Integer> boles, Random random) {
        throw new IllegalStateException("No es pot extreure una bola amb el bombo girant.");
    }
}