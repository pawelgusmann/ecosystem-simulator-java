package view;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import model.ISwiat;
import model.Swiat;
import model.SwiatHex;

public class OknoSwiata extends JFrame {
    private ISwiat swiat;
    private JPanel panel;

    public OknoSwiata() {
        super("Symulacja Świata");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        int szerokosc = 10;
        int wysokosc = 10;

        String[] opcje = {"Kwadratowy", "Sześciokątny"};
        int wybor = JOptionPane.showOptionDialog(this, "Wybierz typ świata:", "Rozpocznij symulację", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null,  opcje, opcje[0]);

        if (wybor == 1) {
            swiat = new SwiatHex(szerokosc, wysokosc);
            panel = new PanelSwiataHex(swiat);
        } else {
            swiat = new Swiat(szerokosc, wysokosc);
            panel = new PanelSwiata(swiat);
        }
        swiat.rozmiescOrganizmy();

        utworzMenu();
        utworzPasekNarzędzi();

        add(panel, BorderLayout.CENTER);
        panel.requestFocusInWindow();

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void utworzMenu() {
        JMenuBar mb = new JMenuBar();
        JMenu plik = new JMenu("Plik");
        JMenuItem zapisz = new JMenuItem("Zapisz");
        JMenuItem wczytaj = new JMenuItem("Wczytaj");
        JMenuItem wyjscie = new JMenuItem("Wyjście");

        zapisz.addActionListener(e -> {
            try {
                swiat.zapiszDoPliku("stan.dat");
                JOptionPane.showMessageDialog(this, "Zapisano stan świata");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"Błąd zapisu: " + ex.getMessage(),"Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        wczytaj.addActionListener(e -> {
            try {
                swiat.wczytajZPliku("stan.dat");
                panel.repaint();
                JOptionPane.showMessageDialog(this, "Wczytano stan świata");
            } catch (IOException | ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this,"Błąd odczytu: " + ex.getMessage(),"Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        wyjscie.addActionListener(e -> System.exit(0));

        plik.add(zapisz);
        plik.add(wczytaj);
        plik.addSeparator();
        plik.add(wyjscie);
        mb.add(plik);
        setJMenuBar(mb);
    }

    private void utworzPasekNarzędzi() {
        JToolBar tb = new JToolBar();
        JButton nastepnaTura = new JButton("Następna tura");
        nastepnaTura.addActionListener(e -> {
            swiat.nastepnaTura();
            panel.repaint();
        });

        JButton wybierzZwierze = new JButton("Wybierz zwierzę");
        wybierzZwierze.addActionListener(e -> {
            String[] gatunki = {"Wilk", "Owca", "Lis", "Zolw", "Antylopa", "Trawa", "Mlecz", "Jagody", "Guarana", "Barszcz"};
            String wyborGatunku = (String) JOptionPane.showInputDialog(this,"Wybierz zwierzę:","Wybór zwierzęcia",
                    JOptionPane.PLAIN_MESSAGE,null,gatunki,gatunki[0]);

            if (wyborGatunku != null) {
                if (panel instanceof PanelSwiata) {
                    ((PanelSwiata) panel).setWybranyGatunek(wyborGatunku);
                } else if (panel instanceof PanelSwiataHex) {
                    ((PanelSwiataHex) panel).setWybranyGatunek(wyborGatunku);
                }
            }
        });

        nastepnaTura.setFocusable(false);
        wybierzZwierze.setFocusable(false);
        tb.add(nastepnaTura);
        tb.addSeparator();
        tb.add(wybierzZwierze);
        add(tb, BorderLayout.NORTH);
    }
}
