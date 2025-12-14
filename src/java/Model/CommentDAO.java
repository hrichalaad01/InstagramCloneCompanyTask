package Model;

import DB.DBconnector;
import DTO.CommentDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CommentDAO {

    public static void addComment(int userId, int postId, String text) {

        String sql =
            "INSERT INTO comments (user_id, post_id, comment_text) VALUES (?,?,?)";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ps.setString(3, text);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("❌ addComment error: " + e.getMessage());
        }
    }

    public static List<CommentDTO> getCommentsByPost(int postId) {

        List<CommentDTO> comments = new ArrayList<>();

        String sql =
            "SELECT u.username, c.comment_text " +
            "FROM comments c " +
            "JOIN people_users u ON c.user_id = u.user_id " +
            "WHERE c.post_id = ? " +
            "ORDER BY c.created_at ASC";

        try (Connection con = DBconnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CommentDTO comment = new CommentDTO();
                comment.setUsername(rs.getString("username"));
                comment.setText(rs.getString("comment_text"));
                comments.add(comment);
            }

        } catch (Exception e) {
            System.out.println("❌ getCommentsByPost error: " + e.getMessage());
        }

        return comments;
    }
}
