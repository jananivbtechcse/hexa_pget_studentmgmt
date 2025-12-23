package src.util;
import java.sql.*;

public class DBConnectionUtil{
   private static final String url="jdbc:mysql://localhost:3306/studb";
   private static final String uname="root";
   private static final String password="root";

   public static Connection getConnection(){
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(url,uname,password);
    }
    catch(Exception e){
        System.out.println("DB connection error "+e.getMessage());
        return null;
    }
   }

}