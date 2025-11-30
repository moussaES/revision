import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class LoginForm extends JFrame{
    public LoginForm(){
        login();

        setTitle("login");
        setSize(400,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setPreferredSize(new Dimension(15,20));
        setVisible(true);
    }

    public void login(){
        JPanel formPanel=new JPanel();
        formPanel.setLayout(new GridLayout(0,1,15,15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30,50,30,50)); 

        JPanel bouttonPanel=new JPanel();
        bouttonPanel.setLayout(new GridLayout(1,2,15,15));
        bouttonPanel.setBorder(BorderFactory.createEmptyBorder(30,50,30,50)); 

        JLabel lbEmail=new JLabel("Entrer le mail");
        JTextField tfEmail=new JTextField();

        JLabel lbPassWord=new JLabel("Entrer pass word");
        JPasswordField pfPassWord=new JPasswordField();

        formPanel.add(lbEmail);
        formPanel.add(tfEmail);
        formPanel.add(lbPassWord);
        formPanel.add(pfPassWord);

        JButton btnLogin=new JButton("Login");
        JButton btnSignUp=new JButton("S'inscrire");

        bouttonPanel.add(btnLogin);
        bouttonPanel.add(btnSignUp);

        add(formPanel,BorderLayout.NORTH);
        add(bouttonPanel,BorderLayout.SOUTH);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String email=tfEmail.getText();
                String password=String.valueOf(pfPassWord.getPassword());
                GererAuthentification authentification=new GererAuthentification(email, password);
                User user=authentification.getAuthen();
                if(user!=null){
                    PageInformation pgInfos=new PageInformation();
                    pgInfos.dataUser(user);
                    dispose();

                }else{
                    JOptionPane.showMessageDialog(LoginForm.this, "Email ou password incorrect");
                }
            }
        });

        btnSignUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                new InscriptionForm();
                dispose();
            }
        });

    }
    
}
