package model;

import java.awt.*;
import java.util.List;

public class Czlowiek extends Zwierze {
    public Czlowiek(ISwiat swiat, int x, int y) {
        super(swiat, x, y, 5, 4);
    }

    @Override
    public void akcja() {
        char kierunek = swiat.getPrzycisk();
        int cooldown = swiat.getCooldown();

        if (kierunek != ' ') {
            List<Point> dirs = swiat.getMozliweKierunki(y);
            int dx = 0, dy = 0;
            if(dirs.size() == 6) {
                if(kierunek == 'h'){
                    dx = -1;
                }
                else if(kierunek == 'j'){
                    dx = 1;
                }
                else if(kierunek == 'y'){
                    dy = -1;
                    if(y%2 == 0){
                        dx = -1;
                    }
                }
                else if(kierunek == 'u'){
                    dy = -1;
                    if(y%2 == 1){
                        dx = 1;
                    }
                }
                else if(kierunek == 'b'){
                    dy = 1;
                    if(y%2 == 0){
                        dx = -1;
                    }
                }
                else if(kierunek == 'n'){
                    dy = 1;
                    if(y%2 == 1){
                        dx = 1;
                    }
                }
            }
            else {
                switch (kierunek) {
                    case 'a': dx = -1; break;
                    case 'd': dx = +1; break;
                    case 'w': dy = -1; break;
                    case 's': dy = +1; break;
                }
            }

            int nx = x + dx, ny = y + dy;
            if (nx>=0 && nx<swiat.getSzerokosc() && ny>=0 && ny<swiat.getWysokosc()) {
                Organizm cel = swiat.pobierzOrganizm(nx, ny);
                if (cel != null) kolizja(cel);
                else przejdzDo(nx, ny);
                utworzLogPrzejscie(nx, ny);
            }
        }

        swiat.setPrzycisk(' ');

        if(cooldown > 5 && czyZyje()){
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    int nx = x+dx, ny = y+dy;

                    if (dx == 0 && dy == 0) {
                        continue;
                    }

                    Organizm inny = swiat.pobierzOrganizm(nx, ny);
                    if (inny != null) {
                        utworzLogMoc(inny);
                        inny.zabij();
                    }
                }
            }
        }

        if(cooldown > 0) {
            swiat.dodajLog("Cooldown: " + cooldown);
            swiat.setCooldown(cooldown - 1);
        }
    }

    protected void utworzLogMoc(Organizm inny) {
        String t = pobierzSymbol();
        String o = inny.pobierzSymbol();
        String log = o + " znalazlo sie w obrebie podczas mocy: " + t;
        swiat.dodajLog(log);
    }

    @Override protected void wstawMlode(int nx, int ny) {}

    @Override public Color pobierzKolor() {
        return Color.RED;
    }
}
