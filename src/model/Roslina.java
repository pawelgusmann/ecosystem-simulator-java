package model;

import java.awt.*;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Roslina extends Organizm {
    protected int szansa;

    public Roslina(ISwiat swiat, int x, int y, int sila) {
        super(swiat, x, y, sila, 0);
    }

    @Override
    public void kolizja(Organizm inny) {}

    @Override
    public void akcja() {
        if (ThreadLocalRandom.current().nextInt(100) < szansa) {
            List<Point> dirs = swiat.getMozliweKierunki(y);
            Point s = dirs.get(ThreadLocalRandom.current().nextInt(dirs.size()));
            int nx = x + s.y;
            int ny = y + s.x;
            if (nx>=0 && nx<swiat.getSzerokosc() && ny>=0 && ny<swiat.getWysokosc() && swiat.pobierzOrganizm(nx, ny)==null) {
                wstawMlode(nx, ny);
            }
        }
    }
}