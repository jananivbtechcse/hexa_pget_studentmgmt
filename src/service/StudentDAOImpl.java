package src.service;

import src.entity.Student;
import java.util.*;
import java.sql.*;
import src.util.DBConnectionUtil;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students (sid, sname, email, phone, dob, department) VALUES (?,?,?,?,?,?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getSname());
            ps.setString(3, s.getEmail());
            ps.setInt(4, s.getPhone());
            ps.setDate(5, new java.sql.Date(s.getDob().getTime()));
            ps.setString(6, s.getDepartment());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET sname=?, email=?, phone=?, dob=?, department=? WHERE sid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getSname());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getPhone());
            ps.setDate(4, new java.sql.Date(s.getDob().getTime()));
            ps.setString(5, s.getDepartment());
            ps.setInt(6, s.getStudentId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE sid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Student> getAllStudent() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnectionUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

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

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE sid=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("sid"),
                        rs.getString("sname"),
                        rs.getString("email"),
                        rs.getInt("phone"),
                        rs.getDate("dob"),
                        rs.getString("department")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Student> getStudentsByDepartment(String department) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE department=?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);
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

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Student> searchStudentsByName(String name) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE sname LIKE ?";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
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

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public Map<String, Long> getDepartmentWiseStudentCount(){
      Map<String,Long> map = new HashMap<>();
      String sql = "select department,count(*) as total from students group by department";
      try(Connection con = DBConnectionUtil.getConnection();
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery(sql)){
        while(rs.next()){
            String dept = rs.getString("department");
            Long count = rs.getLong("total");
            map.put(dept,count);  
        }
      }
      catch(SQLException e){
        e.printStackTrace();
      }
      return map;

    }
//     public Map<String, Long> getDepartmentWiseStudentCount() {
//     Map<String, Long> map = new HashMap<>();
//     String sql = "SELECT department, COUNT(*) AS total FROM students GROUP BY department";

//     try (Connection con = DBConnectionUtil.getConnection();
//          PreparedStatement ps = con.prepareStatement(sql);
//          ResultSet rs = ps.executeQuery()) {

//         while (rs.next()) {
//             map.put(rs.getString("department"), rs.getLong("total"));
//         }

//     } catch (SQLException e) {
//         e.printStackTrace();
//     }

//     return map;
// }


}
