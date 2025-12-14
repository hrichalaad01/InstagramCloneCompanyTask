package Model;

import DTO.RegisterDTO;
import DB.DBconnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterAuthenticator
{
    public boolean isRegister(RegisterDTO user)
    {
       String username = user.getUsername();
       String email = user.getEmail();
       String password = user.getPassword();

       String query = "INSERT INTO people_users (username , email , password) VALUES(?,?,?)";
       
       try
       {
        Connection con = DBconnector.getConnection();
        System.out.println("Connected");
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1,username);
        pst.setString(2,email);
        pst.setString(3,password);
        
        int row = pst.executeUpdate();
        return row > 0;
       }
       catch(SQLException e)
    {
        System.out.println(e);
    }
       return false;
    }
}