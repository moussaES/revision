package fenetre;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import modele.Bureau;
import modele.Visiteur;
import actions.BureauActions;
import actions.VisiteurActions;

public class DessinPanel extends JPanel {
    private List<Bureau> bureaux;
    private List<Visiteur> visiteurs;
    private Image visiteurImage;

    public DessinPanel() {
        this.setBackground(Color.WHITE);
        this.visiteurImage = new ImageIcon("src/image/visiteur.png").getImage();
        this.bureaux = BureauActions.getTousLesBureaux();
        this.visiteurs = VisiteurActions.getTousLesVisiteurs();
    }

    public void rafraichirBureaux() {
        this.bureaux = BureauActions.getTousLesBureaux();
        repaint();
    }

    public void creerEtAfficherFormulaireVisiteur() {
        JTextField nomField = new JTextField(10);
        JTextField prenomField = new JTextField(10);
        JComboBox<String> bureauSelect = new JComboBox<>();
        for (Bureau b : bureaux) {
            bureauSelect.addItem(b.getNom());
        }

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));
        panel.add(new JLabel("Nom:"));
        panel.add(nomField);
        panel.add(new JLabel("Prénom:"));
        panel.add(prenomField);
        panel.add(new JLabel("Bureau:"));
        panel.add(bureauSelect);

        int result = JOptionPane.showConfirmDialog(this, panel, "Nouveau Visiteur", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Visiteur visiteur = new Visiteur(nomField.getText(), prenomField.getText(),
                    bureauSelect.getSelectedItem().toString());
            VisiteurActions.ajouterVisiteur(visiteur);
            visiteurs.add(visiteur);
            repaint();
            animerParcoursVisiteur(visiteur);// <- on déclenche l’animation
        }

    }

    private Point getCoordonneesBureau(String nomBureau) {
        int bx = 150;
        int by = 80;
        for (Bureau b : bureaux) {
            if (b.getNom().equals(nomBureau)) {
                return new Point(bx, by);
            }
            by += 60;
        }
        return new Point(150, 80); 
    }

    private void deplacerVers(Visiteur v, int cibleX, int cibleY) {
        System.out.println("Déplacement vers : " + cibleX + "," + cibleY);

        while (v.getX() != cibleX || v.getY() != cibleY) {
            int oldX = v.getX();
            int oldY = v.getY();

            if (v.getX() < cibleX)
                v.setX(v.getX() + 2);
            else if (v.getX() > cibleX)
                v.setX(v.getX() - 2);

            if (v.getY() < cibleY)
                v.setY(v.getY() + 2);
            else if (v.getY() > cibleY)
                v.setY(v.getY() - 2);

            System.out.println("Visiteur bouge a : " + v.getX() + "," + v.getY());

            repaint();
            Toolkit.getDefaultToolkit().sync();
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (v.getX() == oldX && v.getY() == oldY) {
                System.out.println("Boucle bloquee");
                break;
            }
        }
    }

    public void animerParcoursVisiteur(Visiteur v) {
        new Thread(() -> {
            try {
                // ici la fonction permet de deplacer le visiteur vers l'accueil
                deplacerVers(v, 470, 220); 
                Thread.sleep(1000); // on fait une pause de 1mn

                //  le visiteur se deplace vers le bureau attribué
                Point bureauPoint = getCoordonneesBureau(v.getBureau());
                int bx = bureauPoint.x + 26;
                int by = bureauPoint.y + 6;
                deplacerVers(v, bx, by);

                //  Pause dans le bureau durée aléatoire
                int dureeVisite = 1000 + (int) (Math.random() * 2000); 
                Thread.sleep(dureeVisite);

                // le visiteur se deplace vers la sortie
                deplacerVers(v, 880, 250);
                Thread.sleep(1000); //le visiteur met une pause a la porte de sortie

                //  Supprimer le visiteur 
                SwingUtilities.invokeLater(() -> {
                    visiteurs.remove(v);
                    repaint();
                });

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.drawRect(100, 50, 800, 400);

        g.setColor(Color.GREEN);
        g.fillRect(100, 250, 40, 40);
        g.setColor(Color.BLACK);
        g.drawString("Entrée", 100, 245);

        g.setColor(Color.ORANGE);
        g.fillRect(450, 200, 100, 60);
        g.setColor(Color.BLACK);
        g.drawString("Accueil", 470, 195);

        g.setColor(Color.RED);
        g.fillRect(880, 250, 40, 40);
        g.setColor(Color.BLACK);
        g.drawString("Sortie", 880, 245);

        int bx = 150;
        int by = 80;
        for (Bureau b : bureaux) {
            g.setColor(Color.CYAN);
            g.fillRect(bx, by, 80, 40);
            g.setColor(Color.BLACK);
            g.drawRect(bx, by, 80, 40);
            g.drawString(b.getNom(), bx + 10, by + 25);
            by += 60;
        }


        for (Visiteur v : visiteurs) {
            g.drawImage(visiteurImage, v.getX(), v.getY(), 30, 30, this);
        }

    }
}
