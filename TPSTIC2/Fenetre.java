/*import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
public class Fenetre extends JFrame{
    public Fenetre(){
        this.setVisible(true);//pour ouvrir une fenetre
        this.setSize(800,400);//pour donner une taille a la fenetre 
        this.setLocationRelativeTo(null);//c'est de donner la localisation de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//ca veut dire la facon de fermer c'est de sapuier sur close
        this.setTitle("Bonjour tous le monde"); 
         //JPanel panneau = new JPanel();
        //panneau.setBackground(Color.blue);
        //Panneau p1 = new panneau();
        this.setContentPane(new Panneau());    
           
    } 
    public static void main(String[] args){
        Fenetre fenetre = new Fenetre();
       
        
    }                                      
}  */
import java.awt.Dimension; 
import javax.swing.JFrame;
 
public class Fenetre extends JFrame{
  private Panneau pan = new Panneau();

  public Fenetre(){        
    this.setTitle("Animation");
    this.setSize(300, 300);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    this.setContentPane(pan);
    this.setVisible(true);
    go();
  }
//boucle infinie et booleen pour faire marcher le point dans tous le cercle apres chaque coin il change de direction
  private void go(){
    for(int i = -50; i < pan.getWidth(); i++){
      int y = pan.getPosY()x = pan.getPosX(), ;
      x++;
      y++;
      pan.setPosX(x);
      pan.setPosY(y);
      pan.repaint();  // faire plusieur choseen meme temp
      try {
        Thread.sleep(10);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
                                          
  } 
  public static void main(String[] args){
        Fenetre fenetre = new Fenetre();
       
        
    }       
}
        