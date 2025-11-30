import java.sql.Connection;
import java.sql.DriverManager;                        

public class DataBase {
    final private String url="jdbc:mysql://localhost:3306/tpbd2025";
    public Connection conn;

    public DataBase(){
        db();
    }

    public void db(){
        try {
            this.conn=DriverManager.getConnection(url, "root", "");
            System.out.println("OK");
        } catch (Exception e) {
            
            System.err.println(e.getMessage());
        }
    }
    /*public static void main(String[] args) {
        DataBase db = new DataBase();
    } */ 
}
