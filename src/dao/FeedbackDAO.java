package dao;

import db.DBConnection;
import model.Feedback;

import java.sql.*;
import java.util.ArrayList;

public class FeedbackDAO {

    public void addFeedback(Feedback f) {
        String sql = "INSERT INTO feedback(name,email,message) VALUES(?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getName());
            ps.setString(2, f.getEmail());
            ps.setString(3, f.getMessage());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public ArrayList<Feedback> getAllFeedback() {
        ArrayList<Feedback> list = new ArrayList<>();
        String sql = "SELECT * FROM feedback";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Feedback f = new Feedback();
                f.setId(rs.getInt("feedback_id"));
                f.setName(rs.getString("name"));
                f.setEmail(rs.getString("email"));
                f.setMessage(rs.getString("message"));
                f.setRating(rs.getInt("rating"));
                f.setReview(rs.getString("review"));
                list.add(f);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void reviewFeedback(int id, int rating, String review) {
        String sql = "UPDATE feedback SET rating=?, review=? WHERE feedback_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rating);
            ps.setString(2, review);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void updateFeedback(int id, String message) {
        String sql = "UPDATE feedback SET message=? WHERE feedback_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, message);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void deleteFeedback(int id) {
        String sql = "DELETE FROM feedback WHERE feedback_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}
