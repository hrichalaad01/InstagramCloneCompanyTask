package Model;

import DB.DBconnector;
import java.sql.*;

public class FollowDAO {
    public static boolean isFollowing(int followerId, int followingId) {
        String sql = "SELECT * FROM followers WHERE follower_id=? AND following_id=?";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, followerId);
            ps.setInt(2, followingId);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("❌ isFollowing error: " + e.getMessage());
        }
        return false;
    }

    public static void follow(int followerId, int followingId) {
        String sql = "INSERT INTO followers VALUES (?, ?)";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, followerId);
            ps.setInt(2, followingId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("❌ follow error: " + e.getMessage());
        }
    }

    public static void unfollow(int followerId, int followingId) {
        String sql = "DELETE FROM followers WHERE follower_id=? AND following_id=?";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, followerId);
            ps.setInt(2, followingId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("❌ unfollow error: " + e.getMessage());
        }
    }

    public static int countFollowers(int userId) {
        String sql = "SELECT COUNT(*) FROM followers WHERE following_id=?";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println("❌ countFollowers error: " + e.getMessage());
        }
        return 0;
    }

    public static int countFollowing(int userId) {
        String sql = "SELECT COUNT(*) FROM followers WHERE follower_id=?";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println("❌ countFollowing error: " + e.getMessage());
        }
        return 0;
    }
}
