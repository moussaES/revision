/*import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Fenetree extends JFrame{
  private JPanel pan = new JPanel();
  private JButton bouton = new JButton("Mon bouton");

  public Fenetree(){
    this.setTitle("Animation");
    this.setSize(300, 150);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    //Ajout du bouton à notre content pane
    pan.add(bouton);
    this.setContentPane(pan);//this fait reference au fenetre . setContentPane() est une methode qui a une variable de type jpanel. set pour definir get=recupere
    this.setVisible(true);
  }       
  public static void main(String[] args){

    Fenetree f = new Fenetree();
   // f.setTitle("Ok Sapin");
  }  
}*/



/*CODE 2*/
 
/*import javax.swing.JButton;
import javax.swing.JFrame;

public class Fenetree extends JFrame{
  private JButton bouton = new JButton("Mon bouton");
       
  public Fenetree(){
    this.setTitle("Bouton");
    this.setSize(300, 150);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    //On ajoute le bouton au content pane de la JFrame
    this.getContentPane().add(bouton);//la methode add est definit dans le jframe; this.getContentPane()->renvoit un jpanel
    this.setVisible(true);
  }   
  public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/


////////CODE 3/////
/// 
/// 
/*import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame; 
 
public class Fenetree extends JFrame{
  public Fenetree(){
    this.setTitle("Bouton");
    this.setSize(300, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    //On définit le layout à utiliser sur le content pane
    this.setLayout(new BorderLayout()); //on a definit une model d'affichage avec la methode layout
    //On ajoute le bouton au content pane de la JFrame
    //Au centre
    this.getContentPane().add(new JButton("CENTER"), BorderLayout.CENTER);// on applique une methode add au panel
    //Au nord
    this.getContentPane().add(new JButton("NORTH"), BorderLayout.NORTH);
    //Au sud
    this.getContentPane().add(new JButton("SOUTH"), BorderLayout.SOUTH);
    //À l'ouest
    this.getContentPane().add(new JButton("WEST"), BorderLayout.WEST);
    //À l'est
    this.getContentPane().add(new JButton("EAST"), BorderLayout.EAST);
    this.setVisible(true);
  }      
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/


////////CODE 4/////
/// 
/// 

/*import java.awt.GridLayout; // c'est une matrice 
import javax.swing.JButton;
import javax.swing.JFrame;
 
public class Fenetree extends JFrame{
  public Fenetree(){
    this.setTitle("Bouton");
    this.setSize(300, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    //On définit le layout à utiliser sur le content pane
    //Trois lignes sur deux colonnes
    this.setLayout(new GridLayout(3, 2));
    //On ajoute le bouton au content pane de la JFrame
    this.getContentPane().add(new JButton("1"));
    this.getContentPane().add(new JButton("2"));
    this.getContentPane().add(new JButton("3"));
    this.getContentPane().add(new JButton("4"));
    this.getContentPane().add(new JButton("5"));
    this.setVisible(true);
  }    
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}  
}*/


////////CODE 5/////
/// 
/// 

/*import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Fenetree extends JFrame{

  public Fenetree(){
		
    this.setTitle("Box Layout");
    this.setSize(300, 120);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);

    JPanel b1 = new JPanel();// on a cree  un nouveau jpanel 
    //On définit le layout en lui indiquant qu'il travaillera en ligne
    b1.setLayout(new BoxLayout(b1, BoxLayout.LINE_AXIS));// AXIS->repere , line_AXIS les bouton serons reparti dans une ligne
    b1.add(new JButton("Bouton 1"));

    JPanel b2 = new JPanel();
    //Idem pour cette ligne
    b2.setLayout(new BoxLayout(b2, BoxLayout.LINE_AXIS));
    b2.add(new JButton("Bouton 2"));
    b2.add(new JButton("Bouton 3"));

    JPanel b3 = new JPanel();
    //Idem pour cette ligne
    b3.setLayout(new BoxLayout(b3, BoxLayout.LINE_AXIS));
    b3.add(new JButton("Bouton 4"));// objet jpanel on a ajoute un bouton
    b3.add(new JButton("Bouton 5"));
    b3.add(new JButton("Bouton 6"));

    JPanel b4 = new JPanel();
    //On positionne maintenant ces trois lignes en colonne
    b4.setLayout(new BoxLayout(b4, BoxLayout.PAGE_AXIS));
    b4.add(b1); //b4 est un jpanel on a ajoute un jpanel (b1)
    b4.add(b2);
    b4.add(b3);
		
    this.getContentPane().add(b4);
    this.setVisible(true);
  }
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/




////////CODE 6/////
/// 
/// 

/*import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Fenetree extends JFrame{

  CardLayout cl = new CardLayout(); //il enpile les elements les un sur les autres
  JPanel content = new JPanel();
  //Liste des noms de nos conteneurs pour la pile de cartes
  String[] listContent = {"CARD_1", "CARD_2", "CARD_3"};// tableau de chaine de caractere qu'on a initialiser
  int indice = 0;

  public Fenetree(){
    this.setTitle("CardLayout");
    this.setSize(300, 120);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
		
    //On crée trois conteneurs de couleur différente
    JPanel card1 = new JPanel();
    card1.setBackground(Color.blue);		
    JPanel card2 = new JPanel();
    card2.setBackground(Color.red);		
    JPanel card3 = new JPanel();
    card3.setBackground(Color.green);

    JPanel boutonPane = new JPanel();
    JButton bouton = new JButton("Contenu suivant");
    //Définition de l'action du bouton
    bouton.addActionListener(new ActionListener(){ une methode qui prend en parametre 
      public void actionPerformed(ActionEvent event){
        //Via cette instruction, on passe au prochain conteneur de la pile
        cl.next(content); // ce bouton permet de passer au bouton suivant
      }
    });
		
    JButton bouton2 = new JButton("Contenu par indice");
    //Définition de l'action du bouton2
    bouton2.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent event){				
        if(++indice > 2)
          indice = 0;
        //Via cette instruction, on passe au conteneur correspondant au nom fourni en paramètre
        cl.show(content, listContent[indice]);
      }
    });
		
    boutonPane.add(bouton);
    boutonPane.add(bouton2);
    //On définit le layout
    content.setLayout(cl);
    //On ajoute les cartes à la pile avec un nom pour les retrouver
    content.add(card1, listContent[0]);
    content.add(card2, listContent[1]);
    content.add(card3, listContent[2]);

    this.getContentPane().add(boutonPane, BorderLayout.NORTH);
    this.getContentPane().add(content, BorderLayout.CENTER);
    this.setVisible(true);
  }	
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/

////////CODE 7/////
/// 

/*import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Fenetree extends JFrame{

  CardLayout cl = new CardLayout(); //il enpile les elements les un sur les autres
  JPanel content = new JPanel();
  //Liste des noms de nos conteneurs pour la pile de cartes
  String[] listContent = {"CARD_1", "CARD_2", "CARD_3"};// tableau de chaine de caractere qu'on a initialiser
  int indice = 0;

  public Fenetree(){
    this.setTitle("CardLayout");
    this.setSize(300, 120);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
		
    //On crée trois conteneurs de couleur différente
    JPanel card1 = new JPanel();
    card1.setBackground(Color.blue);		
    JPanel card2 = new JPanel();
    card2.setBackground(Color.red);		
    JPanel card3 = new JPanel();
    card3.setBackground(Color.green);

    JPanel boutonPane = new JPanel();
    JButton bouton = new JButton("Contenu suivant");
    //Définition de l'action du bouton
    bouton.addActionListener(new ActionListener(){ une methode qui prend en parametre 
      public void actionPerformed(ActionEvent event){
        //Via cette instruction, on passe au prochain conteneur de la pile
        cl.next(content); // ce bouton permet de passer au bouton suivant
      }
    });
		
    JButton bouton2 = new JButton("Contenu par indice");
    //Définition de l'action du bouton2
    bouton2.addActionListener(new ActionListener(){
      public void actionPerformed(ActionEvent event){				
        if(++indice > 2)
          indice = 0;
        //Via cette instruction, on passe au conteneur correspondant au nom fourni en paramètre
        cl.show(content, listContent[indice]);
      }
    });
		
    boutonPane.add(bouton);
    boutonPane.add(bouton2);
    //On définit le layout
    content.setLayout(cl);
    //On ajoute les cartes à la pile avec un nom pour les retrouver
    content.add(card1, listContent[0]);
    content.add(card2, listContent[1]);
    content.add(card3, listContent[2]);

    this.getContentPane().add(boutonPane, BorderLayout.NORTH);
    this.getContentPane().add(content, BorderLayout.CENTER);
    this.setVisible(true);
  }	
   public static void main(String[] args){

    Fenetree f = new Fenetree();   
}
}*/
/// ////////CODE 8/////
/// creer une classe l'interface d'une calculatrice label par defaut il affiche o si japuis sur un chiffre sa affiche les chiffre, 9 chiffre 
/// creer deux boutons start et stop qui permet de demarer et arreter la boule
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
 
public class Fenetree extends JFrame implements ActionListener{
  private Panneau pan = new Panneau();
  private Panneau pan1 = new Panneau();
  private Panneau pan2 = new Panneau();
  private Bouton bouton = new Bouton(" bouton1");
  private JButton bouton1 = new JButton("bouton2");
  private JButton bouton2 = new JButton("bouton3");
  private JPanel container = new JPanel();
  private JLabel label = new JLabel("Le JLabel1");
  private JLabel label1 = new JLabel("Le JLabel2");
  //Compteur de clics
  private int compteur = 0;
  private int compteur1 = 0;
  
  public Fenetree(){
    this.setTitle("Animation");
    this.setSize(300, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
 
    container.setBackground(Color.white);
    container.setLayout(new BorderLayout());
    container.add(pan, BorderLayout.CENTER);
        
    //Nous ajoutons notre fenêtre à la liste des auditeurs de notre bouton
    bouton2.addActionListener(this);
    bouton1.addActionListener(this);
        
    pan1.add(bouton, BorderLayout.WEST);
    pan1.add(bouton1, BorderLayout.EAST);
    pan1.add(bouton2, BorderLayout.EAST);
    container.add(pan1, BorderLayout.SOUTH);

          
    Font police = new Font("Tahoma", Font.BOLD, 16);  
    label.setFont(police);  
    label.setForeground(Color.blue);  
    label.setHorizontalAlignment(JLabel.CENTER);
    
    label1.setFont(police);  
    label1.setForeground(Color.blue);  
    label1.setHorizontalAlignment(JLabel.CENTER);
    
   
    pan2.add(label, BorderLayout.WEST);
    pan2.add(label1, BorderLayout.EAST);
    container.add(pan2, BorderLayout.NORTH);
  
    this.setContentPane(container);
    this.setVisible(true);
    go();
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
        Thread.sleep(3);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }   
   
  }  
 
   public void actionPerformed(ActionEvent arg0) {
    //Lorsque l'on clique sur le bouton, on met à jour le JLabel
    if (arg0.getSource()==bouton2){
    this.compteur++;
    label.setText("Vous avez cliqué sur le 1er bouton " + this.compteur + " fois");
    }
    if (arg0.getSource()==bouton1){
      this.compteur1++;
      label1.setText("Vous avez cliqué sur le 2eme bouton " + this.compteur1 + " fois");
      }
  }  
  
  public static void main(String[] args){

    Fenetree f = new Fenetree();
   // f.setTitle("Ok Sapin");
  }     
}
