import javax.swing.SwingUtilities;
import fenetre.MainFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
        
    }
}

