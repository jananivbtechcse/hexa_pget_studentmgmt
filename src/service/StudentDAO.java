package src.service;
import src.entity.Student;
import java.util.List;
import java.util.Map;

public interface StudentDAO{

    boolean addStudent(Student s);
    boolean updateStudent(Student s);
    boolean deleteStudent(int id);
    List<Student> getAllStudent();
    Student getStudentById(int id);
    List<Student> getStudentsByDepartment(String department);
    List<Student> searchStudentsByName(String name);
    //different function 
    Map<String, Long> getDepartmentWiseStudentCount();

}