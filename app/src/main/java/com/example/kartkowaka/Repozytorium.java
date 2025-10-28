package com.example.kartkowaka;

import java.util.ArrayList;

public class Repozytorium {
    private static ArrayList<Grafika> galeria = new ArrayList<>();
    private static int abySieNiePowtarzalo = 0;

    public static ArrayList<Grafika> zwrocZdjecie() {
        if(abySieNiePowtarzalo == 0){
            galeria.add(new Grafika(0, R.drawable.knight));
            galeria.add(new Grafika(0, R.drawable.hornet));
            galeria.add(new Grafika(0, R.drawable.together));
        }
        abySieNiePowtarzalo++;

        return galeria;
    }
}
