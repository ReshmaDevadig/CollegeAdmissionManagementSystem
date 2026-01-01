package dao;

import java.sql.*;
import java.util.*;

public class ApplicationViewDAO {

    public List<String> getAdmissionList() {

        List<String> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql =
              "SELECT s.name, c.course_name, a.status " +
              "FROM Applications a " +
              "LEFT JOIN Students s ON a.student_id = s.student_id " +
              "LEFT JOIN Courses c ON a.course_id = c.course_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(
                  rs.getString("name") + " | " +
                  rs.getString("course_name") + " | " +
                  rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
