package model;

import java.awt.Color;

public class Jagody extends Roslina {
    public Jagody(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 99);
        this.szansa = 20;
    }

    @Override
    public void kolizja(Organizm inny) {
        swiat.dodajLog(inny.getClass().getSimpleName() + " umarł po zjedzeniu jagód");
        inny.zabij();
    }

    @Override
    public Color pobierzKolor() {
        return Color.BLUE;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Jagody(swiat, nx, ny);
    }
}