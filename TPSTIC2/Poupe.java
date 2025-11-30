public class Poupe{
    float taille;
    Poupe p;
    public Poupe(flaot t){
        this.taille=t;
        this.Poupe=null;
         
    }
    boolean ouvrir(){
        Poupe p;
        if(this.ouvrir()!=true && p.p!=this)
        return true;
        else
        return false;
    }
    boolean fermer(){
        Poupe p;
        if(this.fermer()=false && p.p=this){
        return true;
       } else{
        return false;
        }
        
    }
    void placerDans(PoupeRusse p){
        PoupeRusse p1;

        if ((this.fermer()==true)&&(p1.this==null)&&((p1!=p))&&(p.taille>this.taille)){
            p.p=this;
        }
        }
    void sortirDe(PoupeRusse p){
            PoupeRusse p2;
            if((p.p==this)&&(p.ouvrir()==true)){
                p2=this;
                p.p=null;
            }
        }
    
}