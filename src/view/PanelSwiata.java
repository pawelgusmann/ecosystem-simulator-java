// PanelSwiata.java
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.*;

public class PanelSwiata extends JPanel {
    private ISwiat swiat;
    private static final int ROZMIAR_POLA = 40;
    private String wybranyGatunek = null;

    public PanelSwiata(ISwiat swiat) {
        this.swiat = swiat;
        setPreferredSize(new Dimension(swiat.getSzerokosc() * ROZMIAR_POLA,swiat.getWysokosc() * ROZMIAR_POLA));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (wybranyGatunek != null) {
                    int x = e.getX() / ROZMIAR_POLA;
                    int y = e.getY() / ROZMIAR_POLA;

                    x = Math.max(0, Math.min(x, swiat.getSzerokosc() - 1));
                    y = Math.max(0, Math.min(y, swiat.getWysokosc() - 1));

                    if (swiat.pobierzOrganizm(x, y) == null) {
                        switch (wybranyGatunek) {
                            case "Wilk":
                                new Wilk(swiat, x, y);
                                break;
                            case "Owca":
                                new Owca(swiat, x, y);
                                break;
                            case "Lis":
                                new Lis(swiat, x, y);
                                break;
                            case "Zolw":
                                new Zolw(swiat, x, y);
                                break;
                            case "Antylopa":
                                new Antylopa(swiat, x, y);
                                break;
                            case "Trawa":
                                new Trawa(swiat, x, y);
                                break;
                            case "Mlecz":
                                new Mlecz(swiat, x, y);
                                break;
                            case "Jagody":
                                new Jagody(swiat, x, y);
                                break;
                            case "Guarana":
                                new Guarana(swiat, x, y);
                                break;
                            case "Barszcz":
                                new Barszcz(swiat, x, y);
                                break;
                            default:
                                JOptionPane.showMessageDialog(PanelSwiata.this, "Nieznany gatunek: " + wybranyGatunek, "Błąd", JOptionPane.ERROR_MESSAGE);
                                return;
                        }
                        repaint();
                    }
                }
            }
        });

        setFocusable(true);
        requestFocusInWindow();


        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke("LEFT"),  "moveLeft");
        im.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
        im.put(KeyStroke.getKeyStroke("UP"),    "moveUp");
        im.put(KeyStroke.getKeyStroke("DOWN"),  "moveDown");
        im.put(KeyStroke.getKeyStroke("E"),  "skip");
        im.put(KeyStroke.getKeyStroke("P"),     "usePower");

        am.put("moveLeft", new AbstractAction(){ public void actionPerformed(ActionEvent e){
            swiat.setPrzycisk('a');
            swiat.nastepnaTura();
            repaint();
        }});
        am.put("moveRight", new AbstractAction(){ public void actionPerformed(ActionEvent e){
            swiat.setPrzycisk('d');
            swiat.nastepnaTura();
            repaint();
        }});
        am.put("moveUp", new AbstractAction(){ public void actionPerformed(ActionEvent e){
            swiat.setPrzycisk('w');
            swiat.nastepnaTura();
            repaint();
        }});
        am.put("moveDown", new AbstractAction(){ public void actionPerformed(ActionEvent e){
            swiat.setPrzycisk('s');
            swiat.nastepnaTura();
            repaint();
        }});
        am.put("skip", new AbstractAction(){ public void actionPerformed(ActionEvent e){
            swiat.setPrzycisk(' ');
            swiat.nastepnaTura();
            repaint();
        }});
        am.put("usePower",  new AbstractAction(){ public void actionPerformed(ActionEvent e){
            if(swiat.getCooldown() == 0){
                swiat.setCooldown(10);
            }
        }});
    }

    public void setWybranyGatunek(String gatunek) {
        this.wybranyGatunek = gatunek;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int y = 0; y < swiat.getWysokosc(); y++) {
            for (int x = 0; x < swiat.getSzerokosc(); x++) {
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x * ROZMIAR_POLA, y * ROZMIAR_POLA, ROZMIAR_POLA, ROZMIAR_POLA);
                Organizm org = swiat.pobierzOrganizm(x, y);
                if (org != null) {
                    g.setColor(org.pobierzKolor());
                    int sx = x * ROZMIAR_POLA + 2;
                    int sy = y * ROZMIAR_POLA + 2;
                    int size = ROZMIAR_POLA - 4;
                    g.fillOval(sx, sy, size, size);
                    String sym = org.pobierzSymbol();
                    g.setColor(Color.BLACK);
                    FontMetrics fm = g.getFontMetrics();
                    int tx = sx + (size - fm.charWidth(sym.charAt(0))) / 2;
                    int ty = sy + ((size - fm.getHeight()) / 2) + fm.getAscent();
                    g.drawString(sym, tx, ty);
                }
            }
        }
    }
}