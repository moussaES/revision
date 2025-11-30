
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class InscriptionForm extends JFrame {

    public InscriptionForm() {
        inscrire();
        setTitle("S'inscrire");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setVisible(true);
    };
    public void inscrire(){
        

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,50,30,50)); 

        JLabel lbNom = new JLabel("Nom:");
        JTextField tfNom = new JTextField();

        JLabel lbEmail = new JLabel("Email:");
        JTextField tfEmail = new JTextField();

        JLabel lbPassword = new JLabel("Password:");
        JPasswordField tfpassword = new JPasswordField();

        JLabel lbContact = new JLabel("Contact:");
        JTextField tfContact = new JTextField();

        formPanel.add(lbNom);
        formPanel.add(tfNom);
        formPanel.add(lbEmail);
        formPanel.add(tfEmail);
        formPanel.add(lbPassword);
        formPanel.add(tfpassword);
        formPanel.add(lbContact);
        formPanel.add(tfContact);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30,50,30,50)); 

        JButton btnSignUp = new JButton("Sign Up");
        JButton btnQuitter = new JButton("Quitter");

        buttonPanel.add(btnSignUp);
        buttonPanel.add(btnQuitter);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnSignUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = tfNom.getText();
                String email = tfEmail.getText();
                String password = String.valueOf(tfpassword.getPassword());
                String contact = tfContact.getText();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || contact.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Veuillez remplir tous les champs,SVP");
                } else {
                    new GererInscription(name, email, password, contact);
                    JOptionPane.showMessageDialog(InscriptionForm.this,"Inscription Valider");
                    new LoginForm();
                    dispose();
                }
            }
        });

        btnQuitter.addActionListener(e -> System.exit(0));

    }

}
