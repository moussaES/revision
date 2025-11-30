import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PageInformation extends JFrame {

    public void dataUser(User user){
        JPanel pan=new JPanel();
        pan.setLayout(new GridLayout(0,2,5,5));
        pan.setBorder(BorderFactory.createEmptyBorder(30,50,30,50)); 
        pan.add(new JLabel("email"));
        pan.add(new JLabel(user.email));
        pan.add(new JLabel("prenom"));
        pan.add(new JLabel(user.name));
        pan.add(new JLabel("Contact"));
        pan.add(new JLabel(user.tel));
        add(pan);

        setTitle("login");
        setSize(700,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setPreferredSize(new Dimension(15,20));
        setVisible(true);
    }
}
