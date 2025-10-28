package com.example.kartkowaka;

import android.widget.ImageView;

public class Grafika {
    private int zdjecie;
    private int iloscPolubien;

    public Grafika(int iloscPolubien, int zdjecie) {
        this.iloscPolubien = iloscPolubien;
        this.zdjecie = zdjecie;
    }

    public int getZdjecie() {
        return zdjecie;
    }

    public int getIloscPolubien() {
        return iloscPolubien;
    }

    public void setIloscPolubien(int iloscPolubien) {
        this.iloscPolubien = iloscPolubien;
    }
}
