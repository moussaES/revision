import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
//import javax.swing.JLabel;
import javax.swing.JPanel;
 
public class Arreter extends JFrame implements ActionListener{
  private Panneau pan = new Panneau();
  private Panneau pan1 = new Panneau();
  private Panneau pan2 = new Panneau();
  private Bouton bouton = new Bouton(" bouton1");
  private JButton bouton1 = new JButton("START");
  private JButton bouton2 = new JButton("STOP");
  private JPanel container = new JPanel();
  private boolean running = false;
  private Thread animationThread;
  //private JLabel label = new JLabel("Le JLabel1");
 // private JLabel label1 = new JLabel("Le JLabel2");
  //Compteur de clics

  
  public Arreter(){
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

          
    //Font police = new Font("Tahoma", Font.BOLD, 16);  
   // label.setFont(police);  
   // label.setForeground(Color.blue);  
   // label.setHorizontalAlignment(JLabel.CENTER);
    
   // label1.setFont(police);  
   // label1.setForeground(Color.blue);  
   // label1.setHorizontalAlignment(JLabel.CENTER);
    
   
   // pan2.add(label, BorderLayout.WEST);
   // pan2.add(label1, BorderLayout.EAST);
    container.add(pan2, BorderLayout.NORTH);
  
    this.setContentPane(container);
    this.setVisible(true);
   // go();
  }
      
 //private void go(){ 
    private void startAnimation() {
        animationThread = new Thread(() -> { 
            //Les coordonnées de départ de notre rond
            int x = pan.getPosX(), y = pan.getPosY();
            //Le booléen pour savoir si l'on recule ou non sur l'axe x
            boolean backX = false;
            //Le booléen pour savoir si l'on recule ou non sur l'axe y
            boolean backY = false;
            
            //Dans cet exemple, j'utilise une boucle while
            //Vous verrez qu'elle fonctionne très bien
            while(running){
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
        
    } ); 
    animationThread.start();
   }
 
   public void actionPerformed(ActionEvent arg0) {
    //Lorsque l'on clique sur le bouton, on met à jour le JLabel
   
      //label1.setText("Vous avez cliqué sur le 2eme bouton " + this.compteur1 + " fois");
      
      if (arg0.getSource()==bouton1){
            if (!running) {
                running = true;
               startAnimation();
            }
        }
      if (arg0.getSource()==bouton2){
            
                running = false;
               startAnimation();
            
        }
    
    } 
  
  public static void main(String[] args){

    Arreter arret = new Arreter();
   // f.setTitle("Ok Sapin");
  }     
}

