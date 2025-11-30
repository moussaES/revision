import javax.swing.*;

public class LabelDemo {
    public static void main(String[] args) {
        // Création de la fenêtre
        JFrame frame = new JFrame("Exemple JLabel");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Création du JLabel avec du texte
        JLabel label = new JLabel("Bonjour, je suis un JLabel !");
        
        // Ajout du label à la fenêtre
        frame.add(label);

        // Rendre la fenêtre visible
        frame.setVisible(true);
        LabelDemo f = new LabelDemo();
    }
}
  container.setBackground(Color.white);
    container.setLayout(new BorderLayout());
    container.add(pan, BorderLayout.CENTER);
   
    JPanel buttonPanel = new JPanel();      // Création du panneau pour les boutons
    buttonPanel.setLayout(new BorderLayout()); // position horizontale pour les boutons
    JButton bouton2 = new JButton("Deuxième bouton");  // Ajout des boutons au panneau
        bouton2.addActionListener(this); // pour faire l'action 

    buttonPanel.add(bouton, BorderLayout.WEST);
    buttonPanel.add(bouton2, BorderLayout.EAST);
    container.add(buttonPanel, BorderLayout.SOUTH); // Ajout du panneau des boutons au conteneur principal
    
    JLabel label = new JLabel("BONJOUR TOUT LE MONDE");
    container.add(label, BorderLayout.NORTH);
    this.setContentPane(container);
    this.setVisible(true);    
    go();  // permet de changer les coordonnées  
   // import java.awt.BorderLayout;
/*import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.*;


public class Fenetree extends JFrame implements ActionListener{
  private Panneau pan = new Panneau();
  private Bouton bouton = new Bouton("mon bouton");
  private JPanel container = new JPanel();
  
  
 

  public Fenetree(){
    this.setTitle("Animation");
    this.setSize(300, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    container.setBackground(Color.white);
    container.setLayout(new BorderLayout());
    container.add(pan, BorderLayout.CENTER);
   
    JPanel buttonPanel = new JPanel();      // Création du panneau pour les boutons
    buttonPanel.setLayout(new BorderLayout()); // position horizontale pour les boutons
    JButton bouton2 = new JButton("Deuxième bouton");  // Ajout des boutons au panneau
  
    buttonPanel.add(bouton, BorderLayout.WEST);
    buttonPanel.add(bouton2, BorderLayout.EAST);
    container.add(buttonPanel, BorderLayout.SOUTH); // Ajout du panneau des boutons au conteneur principal
    
    JLabel label = new JLabel("BONJOUR TOUT LE MONDE");
    container.add(label, BorderLayout.NORTH);
    this.setContentPane(container);
    this.setVisible(true);    
    go();  // permet de changer les coordonnées  
}

  
  private void go(){  
    //Les coordonnées de départ de notre rond
    int x = pan.getPosX(), y = pan.getPosY();
    //Le booléen pour savoir si l'on recule ou non sur l'axe x
    boolean backX = false;
    //Le booléen pour savoir si l'on recule ou non sur l'axe y
    boolean backY = false;
    
    //Dans cet exemple, j'utilise une boucle while
    //Vous verrez qu'elle fonctionne très bien
    while(true){
      //Si la coordonnée x est inférieure à 1, on avance
      if(x < 1)backX = false;
      //Si la coordonnée x est supérieure à la taille du Panneau moins la taille du rond, on recule
      if(x > pan.getWidth()-50)backX = true;
      //Idem pour l'axe y
      if(y < 1)backY = false;
      if(y > pan.getHeight()-50)backY = true;
      
      //Si on avance, on incrémente la coordonnée
      if(!backX)
        pan.setPosX(++x);
      //Sinon, on décrémente
      else
        pan.setPosX(--x);
      //Idem pour l'axe Y
      if(!backY)
        pan.setPosY(++y);
      else
        pan.setPosY(--y);
        
      //On redessine notre Panneau
      pan.repaint();
      //Comme on dit : la pause s'impose ! Ici, trois millièmes de seconde
      try {
        Thread.sleep(5);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }   
  }  
    public void actionPerformed(ActionEvent arg0) {
    //Lorsque l'on clique sur le bouton, on met à jour le JLabel
    this.compteur++;
    label.setText("Vous avez cliqué " + this.compteur + " fois");
  } 
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/
