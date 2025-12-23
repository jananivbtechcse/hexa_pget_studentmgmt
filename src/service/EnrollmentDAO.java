package src.service;

import src.entity.Enrollment;
import src.entity.Student;
import src.entity.Course;
import java.util.*;

public interface EnrollmentDAO{
boolean enrollStudent(Enrollment e);
boolean deleteEnrollment(int enrollmentId);

List<Enrollment> getEnrollmentsByStudent(int studentId);
List<Enrollment> getEnrollmentsByCourse(int courseId);

List<Course> getCoursesOfStudent(int studentId);
List<Student> getStudentsInCourse(int courseId);

boolean isStudentEnrolled(int studentId, int courseId);
List<Student> getStudentnotEnrolledinanyCourse();
}