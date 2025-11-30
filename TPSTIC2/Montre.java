Public class Montre{
    int heure;
    int minute'
    int seconde'

    public Montre(int heure, int minute, int seconde) {
        this.heure = heure;
        this.minute = minute;
        this.seconde = seconde;
    } 

    public Montre(int heure, int minute){
        this.heure = heure;
        this.minute = minute;
    }
     
     void ajoutHeure(int heure){
        this.heure = this.heure  + heure;
        System.out.println(this.heure + "h, " + this.minute + "m, " + this.seconde + "s");

     }

      void ajoutHeure(int minute){
        this.minute = this.minute  + minute;
        System.out.println(this.heure + "h, " + this.minute + "m, " + this.seconde + "s");

     }

 void ajoutHeure(int seconde){
        this.seconde = this.seconde  + seconde;
        System.out.println(this.heure + "h, " + this.minute + "m, " + this.seconde+ "s");

     }

}
public static void Main(String[] args){
montre mon = new Montre(13,45,37);
mon.ajoutMinute(2);
mon.ajoutSeconde(3);
}