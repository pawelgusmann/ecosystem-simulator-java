package model;

import java.awt.Color;

public class Owca extends Zwierze {
    public Owca(ISwiat swiat,int x,int y){
        super(swiat,x,y,4,4);
    }

    @Override public Color pobierzKolor(){
        return Color.WHITE;
    }

    @Override
    protected void wstawMlode(int nx, int ny) {
        new Owca(swiat, nx, ny);
    }
}