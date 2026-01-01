package dao;

import java.sql.*;
import model.Application;

public class ApplicationDAO {

    public void addApplication(Application app) {

        try (Connection con = DBConnection.getConnection()) {

            String sql =
              "INSERT INTO Applications(student_id,course_id,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, app.getStudentId());
            ps.setInt(2, app.getCourseId());
            ps.setString(3, app.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
