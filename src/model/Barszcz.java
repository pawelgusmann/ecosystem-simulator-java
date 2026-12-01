package model;

import java.awt.Color;
import java.util.*;
import java.awt.Point;

public class Barszcz extends Roslina {
    public Barszcz(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 10);
        this.szansa = 10;
    }

    @Override
    public void kolizja(Organizm inny) {
        swiat.dodajLog("Barszcz zabił " + inny.getClass().getSimpleName());
        inny.zabij();
    }

    @Override
    public void akcja() {
        super.akcja();

        List<Point> dirs = swiat.getMozliweKierunki(y);

        for (Point d : dirs) {
            int nx = x + d.y;
            int ny = y + d.x;
            Organizm inny = swiat.pobierzOrganizm(nx, ny);
            if (inny != null && !(inny instanceof Roslina)) {
                utworzLogZabicieWOkolo(inny);
                inny.zabij();
            }
        }
    }

    protected void utworzLogZabicieWOkolo(Organizm inny) {
        String t = pobierzSymbol();
        String o = inny.pobierzSymbol();
        String log = o + " znalazlo sie w obrebie: " + t + " przez co umiera";
        swiat.dodajLog(log);
    }

    @Override
    public Color pobierzKolor() {
        return new Color(0x8B008B);
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Barszcz(swiat, nx, ny);
    }
}