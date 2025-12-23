package src.service;

import src.entity.Enrollment;
import src.entity.Student;
import src.entity.Course;
import src.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAOImpl implements EnrollmentDAO {

    @Override
    public boolean enrollStudent(Enrollment e) {
        String sql = "INSERT INTO enrollments(sid, course_id, enroll_date) VALUES(?, ?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getSid());
            ps.setInt(2, e.getCourseId());
            ps.setDate(3, new java.sql.Date(e.getEnrollDate().getTime()));

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteEnrollment(int enrollmentId) {
        String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, enrollmentId);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE sid = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Enrollment e = new Enrollment(
                        rs.getInt("enrollment_id"),
                        rs.getInt("sid"),
                        rs.getInt("course_id"),
                        rs.getDate("enroll_date")
                );
                list.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE course_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Enrollment e = new Enrollment(
                        rs.getInt("enrollment_id"),
                        rs.getInt("sid"),
                        rs.getInt("course_id"),
                        rs.getDate("enroll_date")
                );
                list.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Course> getCoursesOfStudent(int studentId) {
        List<Course> list = new ArrayList<>();

        String sql = "SELECT c.* FROM courses c "
                   + "JOIN enrollments e ON c.course_id = e.course_id "
                   + "WHERE e.sid = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course c = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("credits")
                );
                list.add(c);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Student> getStudentsInCourse(int courseId) {
        List<Student> list = new ArrayList<>();

        String sql = "SELECT s.* FROM students s "
                   + "JOIN enrollments e ON s.sid = e.sid "
                   + "WHERE e.course_id = ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("sid"),
                        rs.getString("sname"),
                        rs.getString("email"),
                        rs.getInt("phone"),
                        rs.getDate("dob"),
                        rs.getString("department")
                );
                list.add(s);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean isStudentEnrolled(int studentId, int courseId) {
        String sql = "SELECT 1 FROM enrollments WHERE sid = ? AND course_id = ? LIMIT 1";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    @Override
public List<Student> getStudentnotEnrolledinanyCourse() {
    List<Student> list = new ArrayList<>();

    String sql = "SELECT * FROM students " +
                 "WHERE sid NOT IN (SELECT sid FROM enrollments)";

    try (Connection con = DBConnectionUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Student s = new Student(
                    rs.getInt("sid"),
                    rs.getString("sname"),
                    rs.getString("email"),
                    rs.getInt("phone"),
                    rs.getDate("dob"),
                    rs.getString("department")
            );
            list.add(s);
        }

    } catch (Exception ex) {
        ex.printStackTrace();
    }

    return list;
}

}
