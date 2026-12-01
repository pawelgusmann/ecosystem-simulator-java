package model;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Antylopa extends Zwierze {
    public Antylopa(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 4, 4);
    }

    @Override
    public void akcja() {
        super.akcja();
        super.akcja();
    }

    @Override
    public Color pobierzKolor() {
        return Color.ORANGE;
    }

    @Override
    public boolean czyUciekl() {
        return ThreadLocalRandom.current().nextInt(100) < 50;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Antylopa(swiat, nx, ny);
    }
}