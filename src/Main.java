import javax.swing.SwingUtilities;
import view.OknoSwiata;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OknoSwiata okno = new OknoSwiata();
            okno.setVisible(true);
        });
    }
}