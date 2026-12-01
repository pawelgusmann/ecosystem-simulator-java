package model;

import java.awt.Color;

public class Mlecz extends Roslina {
    public Mlecz(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 0);
        this.szansa = 30;
    }

    @Override
    public void akcja() {
        for(int i = 0; i<3; i++){
            super.akcja();
        }
    }

    @Override
    public Color pobierzKolor() {
        return Color.YELLOW;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Mlecz(swiat, nx, ny);
    }
}
