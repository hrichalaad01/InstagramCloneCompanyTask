package Model;

import DB.DBconnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LikeDAO {

    public static boolean isLiked(int userId, int postId) {

        String sql = "SELECT 1 FROM likes WHERE user_id=? AND post_id=?";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);

            return ps.executeQuery().next();

        } catch (Exception e) {
            System.out.println("❌ isLiked error: " + e.getMessage());
        }
        return false;
    }

    public static void like(int userId, int postId) {

        String sql = "INSERT INTO likes (user_id, post_id) VALUES (?, ?)";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("❌ like error: " + e.getMessage());
        }
    }

    public static void unlike(int userId, int postId) {

        String sql = "DELETE FROM likes WHERE user_id=? AND post_id=?";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("❌ unlike error: " + e.getMessage());
        }
    }

    public static int countLikes(int postId) {

        String sql = "SELECT COUNT(*) FROM likes WHERE post_id=?";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println("❌ countLikes error: " + e.getMessage());
        }
        return 0;
    }
}
