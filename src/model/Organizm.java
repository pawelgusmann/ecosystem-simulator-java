package model;

import java.awt.Color;
import java.io.Serializable;

public abstract class Organizm implements Serializable {
    protected ISwiat swiat;
    protected int x, y, sila, inicjatywa, wiek;
    protected boolean zyje = true;

    public Organizm(ISwiat swiat, int x, int y, int sila, int inicjatywa) {
        this.swiat = swiat;
        this.x = x; this.y = y;
        this.sila = sila; this.inicjatywa = inicjatywa;
        this.wiek = 0;
        swiat.dodajOrganizm(this);
    }

    public abstract void akcja();
    public abstract void kolizja(Organizm inny);
    public abstract Color pobierzKolor();

    public String pobierzSymbol() {
        return getClass().getSimpleName().substring(0, 1);
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getSila() {
        return sila;
    }
    public int getInicjatywa() {
        return inicjatywa;
    }
    public int getWiek() {
        return wiek;
    }
    public boolean czyZyje() {
        return zyje;
    }

    public void zwiekszWiek() {
        wiek++;
    }
    public void zabij() {
        zyje = false;
    }

    public void setSwiat(ISwiat s) {
        this.swiat = s;
    }

    protected void przejdzDo(int nx, int ny) {
        x = nx; y = ny;
    }

    protected abstract void wstawMlode(int x, int y);
}