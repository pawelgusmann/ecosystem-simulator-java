package model;

import java.awt.Point;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public abstract class ISwiat implements Serializable {
    protected int szerokosc, wysokosc;
    protected int tura = 1;
    protected int cooldown = 0;
    protected char przycisk = ' ';
    protected List<Organizm> organizmy = new ArrayList<>();

    public ISwiat(int szerokosc, int wysokosc) {
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
    }

    public abstract boolean znajdzWolnePole(int cx, int cy, Point out);
    public abstract List<Point> getMozliweKierunki(int x);

    public abstract void zapiszDoPliku(String nazwaPliku) throws IOException;
    public abstract void wczytajZPliku(String nazwaPliku) throws IOException, ClassNotFoundException;


    public boolean losoweWolnePole(Point out) {
        List<Point> wolne = new ArrayList<>();
        for (int i = 0; i < szerokosc; i++) {
            for (int j = 0; j < wysokosc; j++) {
                if (pobierzOrganizm(i, j) == null) {
                    wolne.add(new Point(i, j));
                }
            }
        }
        if (wolne.isEmpty()) return false;
        Point wyb = wolne.get(ThreadLocalRandom.current().nextInt(wolne.size()));
        out.x = wyb.x;
        out.y = wyb.y;
        return true;
    }

    public void rozmiescOrganizmy() {
        Point p = new Point();
        int zwierzeta   = 1;

        if (losoweWolnePole(p)) {
            new Czlowiek(this, p.x, p.y);
        }

        for (int i = 0; i < zwierzeta; i++) {
            if (losoweWolnePole(p)) new Wilk(this, p.x, p.y);
            if (losoweWolnePole(p)) new Lis(this, p.x, p.y);
            if (losoweWolnePole(p)) new Owca(this, p.x, p.y);
            if (losoweWolnePole(p)) new Zolw(this, p.x, p.y);
            if (losoweWolnePole(p)) new Antylopa(this, p.x, p.y);
        }

        if (losoweWolnePole(p)) new Trawa(this, p.x, p.y);
        if (losoweWolnePole(p)) new Mlecz(this, p.x, p.y);
        if (losoweWolnePole(p)) new Guarana(this, p.x, p.y);
        if (losoweWolnePole(p)) new Jagody(this, p.x, p.y);
        if (losoweWolnePole(p)) new Barszcz(this, p.x, p.y);
    }

    public void nastepnaTura() {
        this.dodajLog("Tura: " + tura);
        organizmy.sort(Comparator.comparingInt(Organizm::getInicjatywa)
                .thenComparingInt(Organizm::getWiek).reversed());
        for (Organizm o : new ArrayList<>(organizmy)) {
            if (o.czyZyje()) { o.akcja(); o.zwiekszWiek(); }
        }
        organizmy.removeIf(o->!o.czyZyje());
        tura++;
    }

    public Organizm pobierzOrganizm(int x, int y) {
        for (Organizm o : organizmy) {
            if (o.getX() == x && o.getY() == y && o.czyZyje()) {
                return o;
            }
        }
        return null;
    }

    public void dodajOrganizm(Organizm o) {
        organizmy.add(o);
    }

    public int getSzerokosc() {
        return szerokosc;
    }

    public int getWysokosc() {
        return wysokosc;
    }

    public void dodajLog(String log) {
        System.out.println(log);
    }

    public char getPrzycisk() {
        return przycisk;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setPrzycisk(char przycisk) {
        this.przycisk = przycisk;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }


}
