package model;

import java.awt.Color;

public class Trawa extends Roslina {
    public Trawa(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 0);
        this.szansa = 50;
    }

    @Override
    public Color pobierzKolor() {
        return Color.GREEN;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Trawa(swiat, nx, ny);
    }
}