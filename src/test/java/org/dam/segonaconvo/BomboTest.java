package org.dam.segonaconvo;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;

public class BomboTest {

    @Test
    public void testLlencarPertanyAlConjuntInicial() {
        ArrayList<Integer> bolesInicials = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        Bombo bombo = new Bombo(bolesInicials);
        int valorRetornat = bombo.llencar();
        assertTrue("El valor extret hauria de formar part del conjunt.", bolesInicials.contains(valorRetornat));
    }

    @Test
    public void testBolaExtretaNoTornaAApareixer() {
        ArrayList<Integer> bolesInicials = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        Bombo bombo = new Bombo(bolesInicials);
        int primeraBola = bombo.llencar();
        
        int segonaBola = bombo.llencar();
        int terceraBola = bombo.llencar();
        int quartaBola = bombo.llencar();
        
        assertNotEquals(primeraBola, segonaBola);
        assertNotEquals(primeraBola, terceraBola);
        assertNotEquals(primeraBola, quartaBola);
    }
}