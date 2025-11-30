package modele;

public class Visiteur {
    private int idv;
    private String nomv;
    private String prenom;
    private String bureau;
    private int x, y;


    public Visiteur(String nomv, String prenom, String bureau) {
        this.nomv = nomv;
        this.prenom = prenom;
        this.bureau = bureau;
        this.x = 120;
        this.y = 250;
    }

    public Visiteur(int idv, String nomv, String prenom, String bureau) {
        this.idv = idv;
        this.nomv = nomv;
        this.prenom = prenom;
        this.bureau = bureau;
    }

    public int getId() {
        return idv;
    }

    public String getNom() {
        return nomv;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getBureau() {
        return bureau;
    }

    public void setId(int idv) {
        this.idv = idv;
    }

    public void setNom(String nomv) {
        this.nomv = nomv;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setBureau(String bureau) {
        this.bureau = bureau;
    }

    public int getX() { return x; }

    public int getY() { return y; }

    public void setX(int x) { this.x = x; }
    
    public void setY(int y) { this.y = y; }
}
