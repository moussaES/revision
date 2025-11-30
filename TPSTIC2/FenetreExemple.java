import javax.swing.*;

public class FenetreExemple {
    public static void main(String[] args) {
        // Créer une nouvelle fenêtre
        JFrame frame = new JFrame("Ma Fenêtre");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Créer un panneau
        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        // Rendre la fenêtre visible
        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        // Créer une étiquette
        JLabel label = new JLabel("Bonjour, Swing!");
        label.setBounds(10, 20, 200, 25);
        panel.add(label);

        // Créer un bouton
        JButton button = new JButton("Cliquez-moi");
        button.setBounds(10, 200, 200, 25);
        panel.add(button);
    }
}
