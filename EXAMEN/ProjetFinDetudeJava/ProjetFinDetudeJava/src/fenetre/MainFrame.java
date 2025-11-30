package fenetre;

import javax.swing.*;
import java.awt.*;
import modele.Bureau;
import actions.BureauActions;

public class MainFrame extends JFrame {
    private DessinPanel dessinPanel;

    public MainFrame() {
        setTitle("Entreprise Ibni&Faye business");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        dessinPanel = new DessinPanel();
        add(dessinPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton btnAjouterBureau = new JButton("Ajouter un nouveau bureau");
        JButton btnAjouterVisiteur = new JButton("Ajouter nouveau visiteur");

        btnAjouterBureau.addActionListener(e -> {
            String nom = JOptionPane.showInputDialog(this, "Nom du bureau :");
            if (nom != null && !nom.isEmpty()) {
                Bureau bureau = new Bureau(nom);
                BureauActions.ajouterBureau(bureau);
                dessinPanel.rafraichirBureaux();
            }
        });

        btnAjouterVisiteur.addActionListener(e -> {
            dessinPanel.creerEtAfficherFormulaireVisiteur();
        });

        controlPanel.add(btnAjouterBureau);
        controlPanel.add(btnAjouterVisiteur);
        add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
