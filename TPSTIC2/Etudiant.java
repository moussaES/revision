
public class Etudiant {
    
        String nom;
        String prenom;
        int age;
        String classe;

    
        void afficheNom(){
            
            System.out.println("L'etudiant s'appel "+nom+" "+prenom);
    
        }
        void afficheAge(){
    
            System.out.println(this.prenom+ " a "+age+" ans");
    
        }
        void afficheClasse(){
            System.out.println(this.prenom+" est en  "+classe);
        }

        void grandir(){
            this.age=this.age+1;
        }

        void grandirDe(int age){
            this.age=this.age+age;
        }
        void affecterClasse(String classe){
            this.classe = classe;
        }
    

        public Etudiant(String nom, String prenom, int age, String classe){
            this.nom=nom;
            this.prenom=prenom;
            this.age=age;
            this.classe=classe;
        }
        public class Etudiant(String nom, String prenom, int age){
            this.nom=nom;
            this.prenom=prenom;
            this.age=age;
        }
        public static void main(string[] args){
            Etudiant etudiant = new Etudiant();
            etudiant.afficheClasse();
            etudiant.affecterClasse;
            etudiant.grandir();
            etudiant.grandirDe();

        }
    }
    