package model;

import java.awt.Point;
import java.io.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class SwiatHex extends ISwiat {
    public SwiatHex(int szerokosc, int wysokosc) {
        super(szerokosc, wysokosc);
    }

    @Override
    public boolean znajdzWolnePole(int cx, int cy, Point out) {
        List<Point> wolne = new ArrayList<>();
        List<Point> dirs = this.getMozliweKierunki(cy);
        for (Point dir : dirs) {
            int nq = cx + dir.x, nr = cy + dir.y;
            if (nq>=0 && nq<szerokosc && nr>=0 && nr<wysokosc
                    && pobierzOrganizm(nq,nr)==null) {
                wolne.add(new Point(nq,nr));
            }
        }
        if (wolne.isEmpty()) return false;
        Point wyb = wolne.get(ThreadLocalRandom.current().nextInt(wolne.size()));
        out.setLocation(wyb);
        return true;
    }

    @Override
    public void zapiszDoPliku(String f) throws IOException {
        try (ObjectOutputStream o=new ObjectOutputStream(new FileOutputStream(f))){
            o.writeObject(this);
        }
    }

    @Override
    public void wczytajZPliku(String nazwaPliku) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nazwaPliku))) {
            Object obj = in.readObject();
            if (!(obj instanceof SwiatHex)) {
                throw new IOException("Odczytany plik to nie \"Swiat\" (hex).");
            }
            SwiatHex kopia = (SwiatHex) obj;
            if (this.szerokosc != kopia.szerokosc || this.wysokosc != kopia.wysokosc) {
                throw new IOException("Odczytany plik ma inne wymiary");
            }
            this.tura=kopia.tura; this.cooldown=kopia.cooldown;
            this.organizmy=kopia.organizmy;
            for (Organizm o : organizmy) {
                o.setSwiat(this);
            }
        }
    }

    @Override
    public java.util.List<Point> getMozliweKierunki(int y){
        List<Point> dirs = new ArrayList<>();
        dirs.add(new Point( -1,  0));
        dirs.add(new Point(0,  -1));
        dirs.add(new Point( 1,  0));
        dirs.add(new Point( 0, 1));

        if(y%2 == 0) {
            dirs.add(new Point(-1, -1));
            dirs.add(new Point(1, -1));
        }
        else {
            dirs.add(new Point(-1,  1));
            dirs.add(new Point( 1,  1));
        }
        return dirs;
    }
}
