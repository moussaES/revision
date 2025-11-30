import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculatrice extends JFrame implements ActionListener {
    private JTextField nombre;
    private JTextField ecran;
    private double num1;
    private double num2;
    private double resultat;
    private char operation;

    public Calculatrice() {
        setTitle("Calculatrice");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        nombre = new JTextField();
        nombre.setHorizontalAlignment(JTextField.RIGHT);
        nombre.setFont(new Font("Arial", Font.BOLD, 20));
        nombre.setEditable(false);
        add(nombre, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        //JPanel panel1 = new JPanel();
        //hgap espace en pixel horizontal entre les boutons
        //vgap espace en pixel vertical entre les bout 
        panel.setLayout(new GridLayout(5, 4, 5, 5)); // 4 lignes, 4 colonnes
        //panel1.setLayout(new GridLayout(1, 2, 5, 5)); // 1 lignes, 2 colonnes

        String[][] boutons = {
            {" ", " ", "C","sup"},
            {"1", "2", "3","/"},
            {"4", "5", "6", "*"},
            {"7", "8", "9", "-"},
            {" ", "0", ".", "+"}
        };

        for (String[] ligne : boutons) {
            for (String text : ligne) {
                JButton bouton = new JButton(text);
                bouton.setFont(new Font("Arial", Font.BOLD, 20));

                  String[][] var3 = boutons;
                  int var4 = boutons.length;

      for(int i = 0; i < var4; ++i) {
        for (int j = 0; j < var4; j++) {
            
        
         String var6 = var3[i][j];
         JButton var7 = new JButton(var6);
         var7.setFont(new Font("Arial", 1, 20));
         var7.addActionListener(this);
        }
        panel.add(bouton);
    }


                /*if (!text.isEmpty()) { // Éviter d'ajouter un bouton vide
                    if (!(text.equals(" ") || text.equals("+") || text.equals("*") || text.equals("/") || text.equals("-") )) {
                        // Code à exécuter si text n'est pas l'un des opérateurs
                        bouton.addActionListener(this);
                    }
                
                    panel.add(bouton);

                }*/
            }
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

  
    public void actionPerformed(ActionEvent e) {
        String chiffre = e.getActionCommand();
        if (!chiffre.isEmpty()) {
            String boutons = panel.getActionCommand();
            if (boutons.matches("[0-9]")) {
               JTextField var10000 = this.ecran;
               String var10001 = this.ecran.getText();
               var10000.setText(var10001 + boutons);
            } else if (boutons.equals("C")) {
               this.ecran.setText("");
               this.num1 = this.num2 = this.resultat ;
            } else if (boutons.equals("=")) {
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
            nombre.setText(nombre.getText() + chiffre);
            }
        }
    }

    public static void main(String[] args) {
        Calculatrice calculatrice = new Calculatrice();
    }
}