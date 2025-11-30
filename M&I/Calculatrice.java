import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculatrice extends JFrame implements ActionListener {
    private JTextField ecran;
    private String expression = "0";
    private boolean operateurAppuye = false;

    private final String[] operateurs = {"+", "-", "*", "/"};
    private final JButton[] boutonsOperateurs = new JButton[4];

    public Calculatrice() {
        setTitle("Calculatrice");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        ecran = new JTextField("0");
        ecran.setHorizontalAlignment(JTextField.RIGHT);
        ecran.setFont(new Font("Arial", Font.BOLD, 46));
        ecran.setEditable(false);
        ecran.setForeground(Color.BLUE);
        add(ecran, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4));

        String[][] boutons = {
            {"", "C", "sup", "+"},
            {"1", "2", "3", "-"},
            {"4", "5", "6", "/"},
            {"7", "8", "9", "*"},
            {"", "0", ".", "="}
        };

        int opIndex = 0;
        for (String[] ligne : boutons) {
            for (String text : ligne) {
                if (!text.isEmpty()) {
                    JButton bouton = new JButton(text);
                    bouton.setFont(new Font("Calibri", Font.BOLD, 20));
                    bouton.setForeground(Color.BLUE);
                    bouton.addActionListener(this);

                    if ("+-*/".contains(text)) {
                        boutonsOperateurs[opIndex++] = bouton;
                    }

                    panel.add(bouton);
                } else {
                    panel.add(new JLabel());
                }
            }
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        switch (input) {
            case "C":
                expression = "0";
                operateurAppuye = false;
                activerOperateurs(true);
                break;

            case "sup":
                if (expression.length() > 1) {
                    expression = expression.substring(0, expression.length() - 1);
                } else {
                    expression = "0";
                }
                break;

            case "=":
                try {
                    String resultat = String.valueOf(evaluer(expression));
                    expression = resultat;
                    operateurAppuye = false;
                    activerOperateurs(true);
                } catch (Exception ex) {
                    expression = "Erreur";
                }
                break;

            case "+":
            case "-":
            case "*":
            case "/":
                if (!operateurAppuye && !expression.endsWith(" ")) {
                    expression += " " + input + " ";
                    operateurAppuye = true;
                    activerOperateurs(false);
                }
                break;

            case ".":
                String[] parties = expression.split(" ");
                String dernier = parties[parties.length - 1];
                if (!dernier.contains(".")) {
                    expression += ".";
                }
                break;

            default: // chiffres
                if (expression.equals("0")) {
                    expression = input;
                } else {
                    expression += input;
                }
                operateurAppuye = false;
                activerOperateurs(true);
                break;
        }

        ecran.setText(expression);
    }

    // Méthode d’évaluation avec priorité des opérateurs
    private double evaluer(String expr) {
        String[] tokens = expr.trim().split(" ");
        java.util.List<String> liste = new java.util.ArrayList<>(java.util.Arrays.asList(tokens));

        // *, / en premier
        for (int i = 0; i < liste.size(); i++) {
            if (liste.get(i).equals("*") || liste.get(i).equals("/")) {
                double a = Double.parseDouble(liste.get(i - 1));
                double b = Double.parseDouble(liste.get(i + 1));
                double res = liste.get(i).equals("*") ? a * b : a / b;
                liste.set(i - 1, String.valueOf(res));
                liste.remove(i); // opérateur
                liste.remove(i); // b
                i--; // recule car la liste a changé
            }
        }

        // Puis +, -
        double result = Double.parseDouble(liste.get(0));
        for (int i = 1; i < liste.size(); i += 2) {
            String op = liste.get(i);
            double num = Double.parseDouble(liste.get(i + 1));
            switch (op) {
                case "+": result += num; break;
                case "-": result -= num; break;
            }
        }

        return result;
    }

    private void activerOperateurs(boolean actif) {
        for (JButton bouton : boutonsOperateurs) {
            bouton.setEnabled(actif);
        }
    }
}