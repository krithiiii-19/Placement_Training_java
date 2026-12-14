package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connecting {
    public static Connection getConnect(){
        Connection connection=null;
        String url="jdbc:mysql://localhost:3306/nitte2026";
        String user="root";
        String password = System.getenv("DB_PASSWORD");
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection(url, user, password);
            System.out.println("connected");
            
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        catch(SQLException se){
            System.out.println("database connection failed");
        }
        return connection;
    }
}
