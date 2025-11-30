import javax.swing.JFrame;
 
public class Test {
  public static void main(String[] args){       
    JFrame fenetre = new JFrame();
    fenetre.setVisible(true);//pour ouvrir une fenetre
    fenetre.setSize(500,600);//pour donner une taille a la fenetre 
    fenetre.setLocationRelativeTo(null);//c'est de donner la localisation de la fenetre dans ce cas (null veut dire que la fenetre est centree)
    fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//ca veut dire la facon de fermer c'est de sapuier sur close
    fenetre.setTitle("Bonjour tous le monde");
  }       
}
