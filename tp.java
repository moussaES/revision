import java.util.Scanner;
public class Montre{
    int heure ;
    int minute;
    int seconde;
    int ajoutHeure;
    


    public Montre(int heure, int minute, int seconde) {
        this.heure = heure;
        this.minute = minute;
        this.seconde = seconde;
    } 

    public Montre(){

    }
    void Affiche(){
        System.out.println(this.heure+"h"+this.minute+"mn"+this.seconde+"s");

    }
    void ajoutHeure(){
                if(this.heure==24){
            this.heure=0;
        }
        if(this.heure>24){
            this.heure-=23;
        }
        this.heure=this.heure+ajoutHeure;
    }
    void ajoutMinute(int ajoutM){
        System.out.println("ajouter minute");
        int m = montre1.nextInt();
        this.minute=this.minute+minute;
        if(this.minute>59){
            ajoutHeure=this.minute/60;
            this.minute=this.minute%60;
        }

    }
    void ajoutSeconde(){
        this.seconde=this.seconde+seconde;
    }
  

    public static void main(String[] args){
                        Scanner montre1 = new Scanner(System.in);


        int h ;
        int m ;
        int s ;
        int ajoutminute;
        int ajoutseconde;

     System.out.println("Entrer l'heure de la montre");
               h = montre1.nextInt();
                       while(h<0 || h>23){
          System.out.println("Entrer les minutes a ajouter");
          h = montre1.nextInt();
        }

     System.out.println("Entrer la minute de la montre");
               this.m = montre1.nextInt();
                       while(m<0 || m>59){
          System.out.println("Entrer les minutes a ajouter");
          m = montre1.nextInt();
        }

     System.out.println("Entrer la seconde de la montre"); 
               s = montre1.nextInt();
                       while(s<0 || s>59){
          System.out.println("Entrer les minutes a ajouter");
          s = montre1.nextInt();
        }
               Montre montre2 = new Montre(h, m, s);
                montre2.Affiche();
                montre2.ajoutMinute();
                 montre2.Affiche();
                                
                                
          }
          


    }

