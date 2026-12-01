package model;

import java.util.concurrent.ThreadLocalRandom;
import java.awt.Color;
import java.util.*;
import java.awt.Point;

public class Lis extends Zwierze {
    public Lis(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 3, 7);
    }

    @Override
    public void akcja() {
        List<int[]> kandydaci = new ArrayList<>();
        List<Point> dirs = swiat.getMozliweKierunki(y);

        for (Point d : dirs) {
            int nx = x + d.y;
            int ny = y + d.x;

            Organizm inny = swiat.pobierzOrganizm(nx, ny);

            if (inny == null || inny.getSila() <= this.sila) {
                kandydaci.add(new int[]{nx, ny});
            }
        }

        if (kandydaci.isEmpty()) {
            utworzLogLisBezRuchu();
            return;
        }

        int[] wyb = kandydaci.get(ThreadLocalRandom.current().nextInt(kandydaci.size()));
        Organizm inny=swiat.pobierzOrganizm(wyb[0], wyb[1]);

        if (inny!=null) {
            kolizja(inny);
        } else {
            przejdzDo(wyb[0], wyb[1]);
            utworzLogPrzejscie(wyb[0], wyb[1]);
        }
    }

    protected void utworzLogLisBezRuchu() {
        String log = "L z pola: " + x + "," + y
                + " pozostaje na polu, ze wzgledu na brak dozwolonego ruchu";
        swiat.dodajLog(log);
    }

    @Override
    public Color pobierzKolor() {
        return Color.GRAY;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Lis(swiat, nx, ny);
    }
}