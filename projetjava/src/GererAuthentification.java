import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GererAuthentification {

    DataBase db=new DataBase();
    Connection co=db.conn;

    protected String email;
    protected String password;

    public GererAuthentification(String email,String password ){
        this.email=email;
        this.password=password;
    }

    public User getAuthen() {
        User user=null;
        try {
            String sql="SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement stmt=co.prepareStatement(sql);
            stmt.setString(1, this.email);
            stmt.setString(2, this.password);
            ResultSet res=  stmt.executeQuery();
            if(res.next()){
                 user=new User();
                user.name=res.getString("nom");
                user.email=res.getString("email");
                user.tel=res.getString("contact");
            }

            stmt.close();
            co.close();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return user;
    }
    
}
