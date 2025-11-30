import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FormulaireSwing {
   public static void main(String[] args) {
       // Création de la fenêtre principale
       JFrame frame = new JFrame("Formulaire");
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setSize(400, 400);
       frame.setLayout(new GridLayout(0, 1));
       
       
     
       // Champ de texte
       JLabel labelNom = new JLabel("Nom:");
       JTextField champNom = new JTextField();

       // Liste déroulante
       JLabel labelPays = new JLabel("Pays:");
       String[] pays = {"Sénégal", "France", "Canada", "Maroc"};
       JComboBox<String> listePays = new JComboBox<>(pays);

       // Checkbox
       JLabel labelLangues = new JLabel("Langues parlées:");
       JCheckBox cbFrancais = new JCheckBox("Français");
       JCheckBox cbAnglais = new JCheckBox("Anglais");
       JCheckBox cbArabe = new JCheckBox("Arabe");

       // Radio buttons
       JLabel labelGenre = new JLabel("Genre:");
       JRadioButton rbHomme = new JRadioButton("Homme");
       JRadioButton rbFemme = new JRadioButton("Femme");
       ButtonGroup groupGenre = new ButtonGroup();
       groupGenre.add(rbHomme);
       groupGenre.add(rbFemme);

       // Bouton de validation
       JButton btnValider = new JButton("Valider");

       // Ajout des composants à la fenêtre
       frame.add(labelNom);
       frame.add(champNom);

       frame.add(labelPays);
       frame.add(listePays);

       frame.add(labelLangues);
       frame.add(cbFrancais);
       frame.add(cbAnglais);
       frame.add(cbArabe);

       frame.add(labelGenre);
       frame.add(rbHomme);
       frame.add(rbFemme);

       frame.add(btnValider);

       // Action du bouton
       btnValider.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               String nom = champNom.getText();
               String paysChoisi = (String) listePays.getSelectedItem();

               StringBuilder langues = new StringBuilder();
               if (cbFrancais.isSelected()) langues.append("Français ");
               if (cbAnglais.isSelected()) langues.append("Anglais ");
               if (cbArabe.isSelected()) langues.append("Arabe ");

               String genre = rbHomme.isSelected() ? "Homme" : rbFemme.isSelected() ? "Femme" : "Non précisé";

               String message = "Nom: " + nom +
                                "\nPays: " + paysChoisi +
                                "\nLangues: " + langues.toString().trim() +
                                "\nGenre: " + genre;

               JOptionPane.showMessageDialog(frame, message, "Informations", JOptionPane.INFORMATION_MESSAGE);
           }
       });

       // Afficher la fenêtre
       frame.setVisible(true);
    }



}
