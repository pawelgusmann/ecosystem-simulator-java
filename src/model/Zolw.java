package model;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Zolw extends Zwierze {
    public Zolw(ISwiat swiat, int x, int y) { super(swiat, x, y, 2, 1); }

    @Override
    public void akcja() {
        if (ThreadLocalRandom.current().nextInt(4)==0) {
            super.akcja();
        }
    }

    @Override
    public Color pobierzKolor() {
        return Color.GREEN;
    }

    @Override
    public boolean czyOdbilAtak(Zwierze atakujacy) {
        return atakujacy.getSila() < 5;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Zolw(swiat, nx, ny);
    }
}