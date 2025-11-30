public class Main {
    public static void main(String[] args) {
        Etudiant robert=new Etudiant("SEYE", "Madoune Robert", 50, "STIC2");
        robert.afficheNom();
    
        Etudiant moussa=new Etudiant("DIALLO", "Moussa", 50);
    
        moussa.affecterClasse("STIC 3");
        moussa.afficheClasse();
        robert.grandir();
        robert.afficheAge();
        robert.grandirDe(50);
        robert.afficheAge();
        Fenetre fenetre= new Fenetre();
    }
    
    }