// Source code is decompiled from a .class file using FernFlower decompiler.
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculatriceGUI extends JFrame implements ActionListener {
   private JTextField ecran;
   private double num1;
   private double num2;
   private double resultat;
   private char operation;

   public CalculatriceGUI() {
      this.setTitle("Calculatrice");
      this.setSize(300, 400);
      this.setDefaultCloseOperation(3);
      this.setLayout(new BorderLayout());
      this.ecran = new JTextField();
      this.ecran.setHorizontalAlignment(4);
      this.ecran.setFont(new Font("Arial", 1, 20));
      this.add(this.ecran, "North");
      JPanel panel = new JPanel();
      panel.setLayout(new GridLayout(5, 5, 5, 5));
      String[] bouton2 = new String[]{" "," "," C","sup" ,"1", "2", "3", "/", "4", "5", "6", "*", "7", "8", "9", "-", ".", "0", "=", "+"};
      String[] bouton3 = bouton2;
      int var4 = bouton2.length;

      for(int i = 0; i < var4; ++i) {
         String chiffre = bouton3[i];
         JButton bouton = new JButton(chiffre);
         bouton.setFont(new Font("Arial", 1, 20));
         bouton.addActionListener(this);
        
        
         
         panel.add(bouton);
      }

      this.add(panel, "Center");
      this.setVisible(true);
   }
   

   public void actionPerformed(ActionEvent panel) {
      String bouton2 = panel.getActionCommand();
      if (bouton2.matches("[0-9]")) {
         JTextField panel0000 = this.ecran;
         String panel0001 = this.ecran.getText();
         panel0000.setText(panel0001 + bouton2);
      } else if (bouton2.equals("C")) {
         this.ecran.setText("");
         this.num1 = this.num2 = this.resultat ;
      } else if (bouton2.equals("=")) {
         this.num2 = Double.parseDouble(this.ecran.getText());
         switch (this.operation) {
            case '*':
               this.resultat = this.num1 * this.num2;
               break;
            case '+':
               this.resultat = this.num1 + this.num2;
            case ',':
              
            case '.':
            default:
               break;
            case '-':
               this.resultat = this.num1 - this.num2;
               break;
            case '/':
               if (this.num2 == 0.0) {
                  this.ecran.setText("Erreur !");
                  return;
               }

               this.resultat = this.num1 / this.num2;
         }

         this.ecran.setText(String.valueOf(this.resultat));
      } else {
         this.num1 = Double.parseDouble(this.ecran.getText());
         this.operation = bouton2.charAt(0);
         this.ecran.setText("");
      }
      

   }

   public static void main(String[] args) {
      new CalculatriceGUI();
   }
}


