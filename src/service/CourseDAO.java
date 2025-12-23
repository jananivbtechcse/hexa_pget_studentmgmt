package src.service;
import src.entity.Course;
import java.util.*;

public interface CourseDAO{
    boolean addCourse(Course c);
    boolean updateCourse(Course c);
    boolean deleteCourse(int courseId);
    Course getCourseById(int courseId);
    List<Course> viewAllCourse();
    List<Course> getCoursesByCredits(int credits);
}