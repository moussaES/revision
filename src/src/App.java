//-- Active: 1740005130767@@127.0.0.1@3306@gesstic2

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
//import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
        //new //LoginForm();
         try
        {
            String url="jdbc:mysql://localhost:3306/gesstic2";
            Connection co= DriverManager.getConnection(url,"root","");
            Statement stm= co.createStatement();
            ResultSet rest= stm.executeQuery("SELECT * FROM agent");
            System.out.println(rest.getFetchSize());
            
            while(rest.next()){
                String prenom=rest.getString("prenom");
                System.out.println(prenom);
            }
            co.close();
        }
        catch(Exception e){
            System.err.println("error:"+e.getMessage());
        }
    }
}
