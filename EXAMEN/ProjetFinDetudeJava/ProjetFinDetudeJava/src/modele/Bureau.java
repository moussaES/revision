package modele;

public class Bureau {
    private int idv;
    private String nomv;

    public Bureau(String nomv) {
        this.nomv = nomv;
    }

    public Bureau(int idv, String nomv) {
        this.idv = idv;
        this.nomv = nomv;
    }

    public int getid() {
        return idv;
    }

    public String getnom() {
        return nomv;
    }

    public void setid(int idv) {
        this.idv = idv;
    }

    public void setNom(String nomv) {
        this.nomv = nomv;
    }
}
