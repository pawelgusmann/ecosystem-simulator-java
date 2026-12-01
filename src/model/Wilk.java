package model;

import java.awt.Color;

public class Wilk extends Zwierze {
    public Wilk(ISwiat swiat,int x,int y){
        super(swiat,x,y,9,5);
    }

    @Override
    public Color pobierzKolor(){
        return Color.DARK_GRAY;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Wilk(swiat, nx, ny);
    }
}