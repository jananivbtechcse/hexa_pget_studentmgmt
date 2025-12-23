package src.service;

import src.service.CourseDAO;
import src.entity.Course;
import java.util.*;
import java.sql.*;
import src.util.DBConnectionUtil;

public class CourseDAOImpl implements CourseDAO {

    @Override
    public boolean addCourse(Course c) {
        String sql = "INSERT INTO courses (courseId, courseName, credits) VALUES (?, ?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getCourseId());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getCredits());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    
    @Override
    public boolean updateCourse(Course c) {
        String sql = "UPDATE courses SET courseName=?, credits=? WHERE courseId=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getCredits());
            ps.setInt(3, c.getCourseId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteCourse(int courseId) {
        String sql = "DELETE FROM courses WHERE courseId=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

   
    @Override
    public Course getCourseById(int courseId) {
        String sql = "SELECT * FROM courses WHERE courseId=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getInt("credits")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

 
    @Override
    public List<Course> viewAllCourse() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";

        try (Connection con = DBConnectionUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Course c = new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getInt("credits")
                );

                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Course> getCoursesByCredits(int credits) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE credits=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, credits);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course c = new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getInt("credits")
                );
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
