package Model;

import DB.DBconnector;
import DTO.PostDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostDAO {

    public static List<PostDTO> getAllPosts(int userId) {

        List<PostDTO> posts = new ArrayList<>();

        String sql =
            "SELECT p.post_id, u.username, p.image_url, p.caption " +
            "FROM posts p " +
            "JOIN people_users u ON p.user_id = u.user_id " +
            "ORDER BY p.created_at DESC";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {

                PostDTO post = new PostDTO();
                post.setPostId(rs.getInt("post_id"));
                post.setUsername(rs.getString("username"));
                post.setImageUrl(rs.getString("image_url"));
                post.setCaption(rs.getString("caption"));

                post.setComments(
                    CommentDAO.getCommentsByPost(post.getPostId())
                );

                post.setLikeCount(
                    LikeDAO.countLikes(post.getPostId())
                );

                post.setLikedByUser(
                    LikeDAO.isLiked(userId, post.getPostId())
                );

                posts.add(post);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching feed: " + e.getMessage());
        }

        return posts;
    }

    public static boolean createPost(int userId, String imageUrl, String caption) {

        String sql = "INSERT INTO posts (user_id, image_url, caption) VALUES (?,?,?)";

        try (
            Connection con = DBconnector.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, userId);
            ps.setString(2, imageUrl);
            ps.setString(3, caption);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ Error creating post: " + e.getMessage());
        }

        return false;
    }
}
