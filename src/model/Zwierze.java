package model;

import java.util.concurrent.ThreadLocalRandom;
import java.awt.Point;
import java.util.*;

public abstract class Zwierze extends Organizm {
    public Zwierze(ISwiat swiat,int x,int y,int sila,int inicjatywa){
        super(swiat,x,y,sila,inicjatywa);
    }

    @Override
    public void akcja() {
        int nx = 0, ny = 0;

        List<Point> dirs = swiat.getMozliweKierunki(y);
        Iterator<Point> it = dirs.iterator();
        while (it.hasNext()) {
            Point d = it.next();

            nx = x + d.y;
            ny = y + d.x;

            if (nx < 0 || nx >= swiat.getSzerokosc() || ny < 0 || ny >= swiat.getWysokosc()) {
                it.remove();
            }
        }

        Point s = dirs.get(ThreadLocalRandom.current().nextInt(dirs.size()));

        nx = x + s.y;
        ny = y + s.x;

        Organizm cel = swiat.pobierzOrganizm(nx, ny);
        if (cel != null) {
            kolizja(cel);
        } else {
            utworzLogPrzejscie(nx,ny);
            przejdzDo(nx, ny);
        }
    }

    @Override
    public void kolizja(Organizm inny) {
        if(this.getClass()==inny.getClass()) {
            Point p=new Point();
            if(swiat.znajdzWolnePole(x,y,p)) {
                wstawMlode(p.x,p.y);
                utworzLogRozmnozenie(true,inny, p.x, p.y);
            }
            else{
                utworzLogRozmnozenie(false,inny, p.x, p.y);
            }
        }
        else{
            walka(inny);
        }
    }

    public void walka(Organizm inny) {
        // ucieczka
        if (inny instanceof Zwierze && ((Zwierze) inny).czyUciekl()) {
            Point p = new Point();
            if (swiat.znajdzWolnePole(x, y, p)) {
                this.przejdzDo(inny.getX(), inny.getY());
                inny.przejdzDo(p.x, p.y);
                utworzLogUcieczka(inny, p.x, p.y);
            }
        }
        // walka
        else if (this.sila >= inny.getSila()) {
            // odbicie
            if (inny instanceof Zwierze && ((Zwierze) inny).czyOdbilAtak(this)) {
                utworzLogOdbicie(inny);
            } else {
                if (inny instanceof Roslina) {
                    inny.kolizja(this);
                }
                inny.zabij();
                utworzLogWalkaWygrana(inny);
                this.przejdzDo(inny.getX(), inny.getY());
            }
        } else {
            utworzLogWalkaPrzegrana(inny);
            this.zabij();
        }
    }

    protected void utworzLogOdbicie(Organizm inny) {
        String t = pobierzSymbol();
        String o = inny.pobierzSymbol();
        String log = o + " z pola: " + inny.getX()+","+inny.getY()
                + " odbija " + t + " z pola: " + x+","+y
                + " o sile: " + sila;
        swiat.dodajLog(log);
    }

    protected void utworzLogWalkaWygrana(Organizm inny) {
        String t = pobierzSymbol();
        String o = inny.pobierzSymbol();
        String log = t + " o sile: " + sila
                + " atakuje z pola: " + x+","+y
                + " na pole " + inny.getX()+","+inny.getY()
                + " i wygrywa zabijajac: " + o + " o sile: " + inny.getSila();
        swiat.dodajLog(log);
    }

    protected void utworzLogWalkaPrzegrana(Organizm inny) {
        String t = pobierzSymbol();
        String o = inny.pobierzSymbol();
        String log = t + " o sile: " + sila
                + " atakuje z pola: " + x+","+y
                + " i przegrywa z " + o + " o sile: " + inny.getSila();
        swiat.dodajLog(log);
    }

    protected void utworzLogRozmnozenie(boolean czyPowiodloSie, Organizm inny, int nx, int ny) {
        String t = pobierzSymbol();
        String log;
        if(czyPowiodloSie) {
            log = t + " z pola: " + x+","+y
                    + " + " + t + " z pola: " + inny.getX()+","+inny.getY()
                    + " = " + t + " na polu: " + nx+","+ny;
        } else {
            log = t + " z pola: " + x+","+y
                    + " + " + t + " z pola: " + inny.getX()+","+inny.getY()
                    + " = nie powiodlo sie - brak miejsca";
        }
        swiat.dodajLog(log);
    }

    protected void utworzLogUcieczka(Organizm inny, int nx, int ny) {
        String o = inny.pobierzSymbol();
        String t = pobierzSymbol();
        String log = o + " ucieka przed " + t
                + " z pola: " + nx+","+ny;
        swiat.dodajLog(log);
    }

    protected void utworzLogPrzejscie(int nx, int ny) {
        String t = pobierzSymbol();
        String log = t
                + " przechodzi z pola: " + x+","+y
                + " na pole: " + nx+","+ny;
        swiat.dodajLog(log);
    }

    public boolean czyUciekl() {
        return false;
    }

    public boolean czyOdbilAtak(Zwierze atakujacy) {
        return false;
    }
}