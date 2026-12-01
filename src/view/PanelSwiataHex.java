package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import model.*;

public class PanelSwiataHex extends JPanel {
    private final ISwiat swiat;
    private String wybranyGatunek = null;

    private static final int SIZE   = 30;
    private static final double SQ3 = Math.sqrt(3);
    private static final int MARGIN = SIZE;

    private final int cols;
    private final int rows;

    public PanelSwiataHex(ISwiat swiat) {
        this.swiat = swiat;
        this.cols = swiat.getSzerokosc();
        this.rows = swiat.getWysokosc();

        int panelW = (int)(SQ3 * SIZE * (cols + 0.5)) + MARGIN/4;
        int panelH = (int)(1.5  * SIZE * (rows - 1) + 2 * SIZE) + MARGIN/4;
        setPreferredSize(new Dimension(panelW, panelH));
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (wybranyGatunek != null) {
                    Point p = e.getPoint();
                    int r = (int) Math.round((p.y - MARGIN) / (1.5 * SIZE));
                    int q = (int) Math.round(( (p.x - MARGIN) / (SQ3 * SIZE) ) - 0.5 * (r % 2));

                    q = Math.max(0, Math.min(q, cols - 1));
                    r = Math.max(0, Math.min(r, rows - 1));

                    if (swiat.pobierzOrganizm(q, r) == null) {
                        switch (wybranyGatunek) {
                            case "Wilk":     new Wilk(swiat, q, r);      break;
                            case "Owca":     new Owca(swiat, q, r);      break;
                            case "Lis":      new Lis(swiat, q, r);       break;
                            case "Zolw":     new Zolw(swiat, q, r);      break;
                            case "Antylopa": new Antylopa(swiat, q, r);  break;
                            case "Trawa":    new Trawa(swiat, q, r);     break;
                            case "Mlecz":    new Mlecz(swiat, q, r);     break;
                            case "Jagody":   new Jagody(swiat, q, r);    break;
                            case "Guarana":  new Guarana(swiat, q, r);   break;
                            case "Barszcz":  new Barszcz(swiat, q, r);   break;
                            default:
                                JOptionPane.showMessageDialog(PanelSwiataHex.this, "Nieznany gatunek: " + wybranyGatunek, "Błąd", JOptionPane.ERROR_MESSAGE);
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
        ActionMap  am = getActionMap();

        im.put(KeyStroke.getKeyStroke("H"),  "moveLeft");
        im.put(KeyStroke.getKeyStroke("J"), "moveRight");
        im.put(KeyStroke.getKeyStroke("Y"),    "moveUpLeft");
        im.put(KeyStroke.getKeyStroke("U"),    "moveUpRight");
        im.put(KeyStroke.getKeyStroke("B"),    "moveDownLeft");
        im.put(KeyStroke.getKeyStroke("N"),    "moveDownRight");
        im.put(KeyStroke.getKeyStroke("E"),     "skip");
        im.put(KeyStroke.getKeyStroke("P"),     "usePower");

        am.put("moveLeft",  new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('h');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("moveRight", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('j');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("moveUpLeft",    new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('y');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("moveUpRight",    new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('u');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("moveDownLeft",    new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('b');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("moveDownRight",    new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk('n');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("skip",      new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                swiat.setPrzycisk(' ');
                swiat.nastepnaTura();
                repaint();
            }
        });
        am.put("usePower",  new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (swiat.getCooldown() == 0) {
                    swiat.setCooldown(10);
                }
            }
        });
    }

    public void setWybranyGatunek(String gatunek) {
        this.wybranyGatunek = gatunek;
    }

    @Override
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);
        Graphics2D g = (Graphics2D) gg;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int r = 0; r < rows; r++) {
            for (int q = 0; q < cols; q++) {
                Point center = hexToPixel(q, r);
                Polygon hex = createHex(center.x, center.y);

                g.setColor(Color.LIGHT_GRAY);
                g.drawPolygon(hex);

                Organizm o = swiat.pobierzOrganizm(q, r);
                if (o != null && o.czyZyje()) {
                    g.setColor(o.pobierzKolor());
                    g.fillPolygon(hex);
                    g.setColor(Color.BLACK);
                    String sym = o.pobierzSymbol();
                    FontMetrics fm = g.getFontMetrics();
                    int tx = center.x - fm.charWidth(sym.charAt(0)) / 2;
                    int ty = center.y + fm.getAscent() / 2;
                    g.drawString(sym, tx, ty);
                }
            }
        }
    }

    private Point hexToPixel(int q, int r) {
        double x = SQ3 * SIZE * (q + 0.5 * (r % 2));
        double y = 1.5  * SIZE * r;
        int px = (int) Math.round(x) + MARGIN;
        int py = (int) Math.round(y) + MARGIN;
        return new Point(px, py);
    }

    private Polygon createHex(int x0, int y0) {
        Polygon p = new Polygon();
        for (int i = 0; i < 6; i++) {
            double angle = Math.toRadians(60 * i - 30);
            int x = (int) Math.round(x0 + SIZE * Math.cos(angle));
            int y = (int) Math.round(y0 + SIZE * Math.sin(angle));
            p.addPoint(x, y);
        }
        return p;
    }
}
