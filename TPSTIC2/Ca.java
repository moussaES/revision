import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Ca extends JFrame implements ActionListener {
   private JTextField ecran;
   private double num1;
   private double num2;
   private double resultat;
   private char operation;

   public Ca() {
      this.setTitle("Calculatrice");
      this.setSize(300, 400);
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      this.setLayout(new BorderLayout());

      this.ecran = new JTextField();
      this.ecran.setHorizontalAlignment(JTextField.RIGHT);
      this.ecran.setFont(new Font("Arial", Font.BOLD, 20));
      this.add(this.ecran, BorderLayout.NORTH);

      JPanel panel = new JPanel();
      panel.setLayout(new GridLayout(5, 4, 5, 5));

      String[] boutons = {" "," "," C","sup" ,"1", "2", "3", "/", "4", "5", "6", "*", "7", "8", "9", "-", ".", "0", "=", "+"};

      for (String chiffre : boutons) {
         JButton bouton = new JButton(chiffre);
         bouton.setFont(new Font("Arial", Font.BOLD, 20));
         bouton.addActionListener(this);
         panel.add(bouton);
      }

      this.add(panel, BorderLayout.CENTER);
      this.setVisible(true);
   }

   public void actionPerformed(ActionEvent event) {
      String boutonText = event.getActionCommand();

      if (boutonText.matches("[0-9]") || boutonText.equals(".")) {
         this.ecran.setText(this.ecran.getText() + boutonText);
      } else if (boutonText.equals("C")) {
         this.ecran.setText("");
         this.num1 = this.num2 = this.resultat = 0;
      } else if (boutonText.equals("=")) {
         this.num2 = Double.parseDouble(this.ecran.getText());
         switch (this.operation) {
            case '*':
               this.resultat = this.num1 * this.num2;
               break;
            case '+':
               this.resultat = this.num1 + this.num2;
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
               break;
         }
         this.ecran.setText(String.valueOf(this.resultat));
      } else {
         this.num1 = Double.parseDouble(this.ecran.getText());
         this.operation = boutonText.charAt(0);
         this.ecran.setText("");
      }
   }

   public static void main(String[] args) {
      new Ca();
   }
}
