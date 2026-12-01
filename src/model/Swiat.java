package model;

import java.io.*;
import java.util.*;
import java.awt.Point;
import java.util.concurrent.ThreadLocalRandom;

public class Swiat extends ISwiat {
    public Swiat(int szerokosc, int wysokosc) {
        super(szerokosc, wysokosc);
    }

    @Override
    public boolean znajdzWolnePole(int cx, int cy, Point out) {
        List<Point> wolne = new ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = cx + dx, ny = cy + dy;
                if (nx >= 0 && nx < szerokosc && ny >= 0 && ny < wysokosc
                        && pobierzOrganizm(nx, ny) == null) {
                    wolne.add(new Point(nx, ny));
                }
            }
        }
        if (wolne.isEmpty()) return false;
        Point wyb = wolne.get(ThreadLocalRandom.current().nextInt(wolne.size()));
        out.x = wyb.x;
        out.y = wyb.y;
        return true;
    }

    public void zapiszDoPliku(String nazwaPliku) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(nazwaPliku))) {
            out.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void wczytajZPliku(String nazwaPliku) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nazwaPliku))) {
            Object obj = in.readObject();
            if (!(obj instanceof Swiat)) {
                throw new IOException("Odczytany plik to nie \"Swiat\" (kwadratowy).");
            }
            Swiat kopia = (Swiat) obj;

            if (this.szerokosc != kopia.szerokosc || this.wysokosc != kopia.wysokosc) {
                throw new IOException("Odczytany plik ma inne wymiary");
            }

            this.tura = kopia.tura;
            this.organizmy = kopia.organizmy;
            this.cooldown = kopia.cooldown;

            for (Organizm o : organizmy) {
                o.setSwiat(this);
            }
        }
    }


    @Override
    public List<Point> getMozliweKierunki(int x){
        List<Point> dirs = new ArrayList<>();
        dirs.add(new Point( 1,  0));
        dirs.add(new Point(-1,  0));
        dirs.add(new Point( 0,  1));
        dirs.add(new Point( 0, -1));
        dirs.add(new Point( 1,  1));
        dirs.add(new Point( 1, -1));
        dirs.add(new Point(-1,  1));
        dirs.add(new Point(-1, -1));
        return dirs;
    }
}