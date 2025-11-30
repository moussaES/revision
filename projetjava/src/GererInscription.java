import java.sql.Connection;
import java.sql.PreparedStatement;

public class GererInscription {
    DataBase db=new DataBase();
    Connection co=db.conn;

    public String nom;
    public String email;
    public String password;
    public String contact;
    public GererInscription(String nom,String email,String password,String contact ){
        this.email=email;
        this.password=password;
        this.nom=nom;
        this.contact=contact;
        validerInscription();
    }
    public void validerInscription(){
        try {
            String sql="INSERT INTO users(nom,email,password,contact) Values(?,?,?,?)";
            PreparedStatement stmt= co.prepareStatement(sql);
            stmt.setString(1,this.nom );
            stmt.setString(2,this.email );
            stmt.setString(3,this.password );
            stmt.setString(4,this.contact );
            stmt.executeUpdate();
            
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
