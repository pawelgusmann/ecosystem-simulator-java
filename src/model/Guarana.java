package model;

import java.awt.Color;

public class Guarana extends Roslina {
    public Guarana(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 0);
        this.szansa = 50;
    }

    @Override
    public void kolizja(Organizm inny) {
        inny.sila += 3;
        swiat.dodajLog(inny.getClass().getSimpleName() + " zyskał +3 siły od guarany");
        zabij();
    }

    @Override
    public Color pobierzKolor() {
        return Color.MAGENTA;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Guarana(swiat, nx, ny);
    }
}