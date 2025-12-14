package Model;

import DB.DBconnector;
import DTO.RegisterDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utils.PasswordHasher;

public class LoginAuthenticator {

    public int isLogin(RegisterDTO user) throws SQLException {
        String email = user.getEmail();
        String password = user.getPassword(); 
        int id = 0;

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            System.out.println("⚠️ Email or password is empty.");
            return 0;
        }

        String query = "SELECT user_id, password FROM people_users WHERE email=?";
             Connection con = DBconnector.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
        try{

            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String tablePassword = rs.getString("password");

                String hashedInput = PasswordHasher.hashPassword(password);

                if (hashedInput.equals(tablePassword) || password.equals(tablePassword)) {
                    id = rs.getInt("user_id");
                    System.out.println("✅ Login verified for ID: " + id);
                    return id;
                } else {
                    System.out.println("❌ Wrong password for " + email);
                    return 0;
                }

            } else {
                System.out.println("❌ No user found with email: " + email);
                return 0;
            }

        } catch (SQLException e) {
            System.out.println("❌ Database error: " + e.getMessage());
        }

        return 0;
    }
}
