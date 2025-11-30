import java.sql.Connection;
import java.sql.DriverManager;                        

public class DataBase {
    final private String url="jdbc:mysql://localhost:3306/tpjava";
    public Connection conn;

    public DataBase(){
        db();
    }

    public void db(){
        try {
            this.conn=DriverManager.getConnection(url, "root", "");
            
        } catch (Exception e) {
            
            System.err.println(e.getMessage());
        }
    }
}
