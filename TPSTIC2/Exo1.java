import java.util.Scanner;
import javax.swing.JFrame;

public class Exo1 extends JFrame{
    public class Exo1(){
         this.setVisible(true);//pour ouvrir une fenetre
        this.setSize(500,600);//pour donner une taille a la fenetre 
        this.setLocationRelativeTo(null);//c'est de donner la localisation de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//ca veut dire la facon de fermer c'est de sapuier sur close
        this.setTitle("Bonjour tous le monde");    
    }
	public static void main(String[] args) { 
       Exo1 fenetre = new (Exo1);
        System.out.println("Veuillez saisir une valeur");
        Scanner sc = new Scanner(System.in); 
        int val = sc.nextInt();
        if(val%2==0){
        System.out.println("Vous avez saisi un nombre pair"); 
        }else{
            System.out.println("Vous avez saisi un nombre impair");
        }

    }
}