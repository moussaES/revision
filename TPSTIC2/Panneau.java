/*import java.awt.Graphics;
import javax.swing.JPanel;
 
public class Panneau extends JPanel { 
  public void paintComponent(Graphics g){
    System.out.println("Je suis exécutée !"); 
    g.drawOval(this.getWidth()/4,this.getHeight()/4,this.getWidth()/2,this.getHeight()/2);// g.fillOval pour remplir la panneau(creer un cercle)
   g.drawRect(this.getWidth()/4,this.getHeight()/4,this.getWidth()/2,this.getHeight()/2);//g.fillRect c'est pour creer un rectangle
   //gdrawLine(0,0,this.getWidth(),this.getHeight());
     //g.drawLine(this.getWidth(),0,0,this.getHeight());
   g.drawLine(this.getWidth()/4,this.getHeight()/4,this.getWidth()*3/4,this.getHeight()*3/4);
      g.drawLine(this.getWidth()*3/4,this.getHeight()/4,this.getWidth()/4,this.getHeight()*3/4);
   g.drawLine(this.getWidth()/2,this.getHeight()/4,this.getWidth()/2,this.getHeight()*3/4);
      g.drawLine(this.getWidth()*3/4,this.getHeight()/2,this.getWidth()/4,this.getHeight()/2);

  }               
}*/
/*import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
 
import javax.swing.JPanel;
 
public class Panneau extends JPanel {
  public void paintComponent(Graphics g){                
    Font font = new Font("Courier", Font.BOLD, 20);
    g.setFont(font);
    g.setColor(Color.red);          
    g.drawString("Message Test !", 10, 20);                
  }               
}*/
/*import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
 
public class Panneau extends JPanel {
  public void paintComponent(Graphics g){
    try {
      Image img = ImageIO.read(new File("sunset.jpg"));
      g.drawImage(img, 0, 0, this);
      //Pour une image de fond
      //g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this);
    } catch (IOException e) {
      e.printStackTrace();//ecrire la nature de l'erreur
    }                
  }               
}*/
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class Panneau extends JPanel {
  private int posX = 50;
  private int posY = 50;

  public void paintComponent(Graphics g){
     super.paintComponent(g);
    g.setColor(Color.red);
    g.fillOval(posX, posY, 50, 50);
  }

  public int getPosX() {
    return posX;
  }

  public void setPosX(int posX) {
    this.posX = posX;
  }

  public int getPosY() {
    return posY;
  }

  public void setPosY(int posY) {
    this.posY = posY;
  }        
}


