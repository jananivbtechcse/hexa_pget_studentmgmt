package src;

import src.entity.Student;
import src.entity.Course;
import src.service.StudentDAO;
import src.service.StudentDAOImpl;
import src.service.CourseDAO;
import src.service.CourseDAOImpl;
import src.entity.Enrollment;
import src.service.EnrollmentDAO;
import src.service.EnrollmentDAOImpl;

import java.util.*;

public class ConsoleMenu {

    StudentDAO sdao = new StudentDAOImpl();
    CourseDAO cdao = new CourseDAOImpl();
    EnrollmentDAO edao=new EnrollmentDAOImpl();
    Scanner sc = new Scanner(System.in);

    public void startMenu() {
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Add student");
            System.out.println("2. Update student");
            System.out.println("3. Delete student");
            System.out.println("4. View student by ID");
            System.out.println("5. View all students");
            System.out.println("6. View students by department");
            System.out.println("7. Search student by name");

            System.out.println("-------- COURSE MENU --------");
            System.out.println("8. Add course");
            System.out.println("9. Update course");
            System.out.println("10. Delete course");
            System.out.println("11. View course by ID");
            System.out.println("12. View all courses");
            System.out.println("13. View courses by credits");
            System.out.println("14. get Department Wise Student Count");
             System.out.println("-------- ENROLLMENT MENU --------");
            System.out.println("16. Enroll Student");
            System.out.println("17. Delete Enrollment");
            System.out.println("18. View Enrollments By Student");
            System.out.println("19. View Enrollments By Course");
            System.out.println("20. View Courses of a Student");
            System.out.println("21. View Students in a Course");
            System.out.println("22. View Students NOT enrolled in ANY course");

            System.out.println("15. Exit");


            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: addStudent(); break;
                case 2: updateStudent(); break;
                case 3: deleteStudent(); break;
                case 4: getStudentById(); break;
                case 5: getAllStudents(); break;
                case 6: getStudentsByDepartment(); break;
                case 7: searchStudentsByName(); break;
            
                case 8: addCourse(); break;
                case 9: updateCourse(); break;
                case 10: deleteCourse(); break;
                case 11: viewCourseById(); break;
                case 12: viewAllCourse(); break;
                case 13: getCoursesByCredits(); break;
                case 14: getDepartmentWiseStudentCount(); break;
                 case 16: enrollStudentMenu(); break;
                case 17: deleteEnrollmentMenu(); break;
                case 18: viewEnrollmentsByStudent(); break;
                case 19: viewEnrollmentsByCourse(); break;
                case 20: viewCoursesOfStudent(); break;
                case 21: viewStudentsInCourse(); break;
                case 22: viewStudentsNotEnrolled(); break;

                case 15:
                    System.out.println("Thank you!");
                    System.exit(0);
                default: 
                    System.out.println("Invalid choice!");
            }
        }
    }

   

    private void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        int phone = sc.nextInt(); sc.nextLine();

        System.out.print("Enter DOB (yyyy-mm-dd): ");
        String dobString = sc.nextLine();
        Date dob = java.sql.Date.valueOf(dobString);

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        Student s = new Student(id, name, email, phone, dob, dept);

        if (sdao.addStudent(s))
            System.out.println("Student added successfully!");
        else
            System.out.println("Error adding student.");
    }

    private void updateStudent() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt(); sc.nextLine();

        Student old = sdao.getStudentById(id);
        if (old == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Phone: ");
        int phone = sc.nextInt(); sc.nextLine();

        System.out.print("Enter New DOB (yyyy-mm-dd): ");
        Date dob = java.sql.Date.valueOf(sc.nextLine());

        System.out.print("Enter New Department: ");
        String dept = sc.nextLine();

        Student s = new Student(id, name, email, phone, dob, dept);

        if (sdao.updateStudent(s))
            System.out.println("Updated successfully!");
        else
            System.out.println("Update failed!");
    }

    private void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        if (sdao.deleteStudent(id))
            System.out.println("Deleted successfully!");
        else
            System.out.println("Delete failed!");
    }

    private void getStudentById() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Student s = sdao.getStudentById(id);
        if (s == null)
            System.out.println("Not found!");
        else
            System.out.println(s);
    }

    private void getAllStudents() {
        List<Student> list = sdao.getAllStudent();
        list.forEach(System.out::println);
    }

    private void getStudentsByDepartment() {
        System.out.print("Enter department: ");
        String dept = sc.nextLine();

        sdao.getStudentsByDepartment(dept).forEach(System.out::println);
    }

    private void searchStudentsByName() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        sdao.searchStudentsByName(name).forEach(System.out::println);
    }


    

    private void addCourse() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Credits: ");
        int credits = sc.nextInt();
        sc.nextLine();

        Course c = new Course(id, name, credits);

        if (cdao.addCourse(c))
            System.out.println("Course added successfully!");
        else
            System.out.println("Error adding course.");
    }

    private void updateCourse() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt(); sc.nextLine();

        Course old = cdao.getCourseById(id);
        if (old == null) {
            System.out.println("Course not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Credits: ");
        int credits = sc.nextInt();
        sc.nextLine();

        Course c = new Course(id, name, credits);

        if (cdao.updateCourse(c))
            System.out.println("Updated successfully!");
        else
            System.out.println("Update failed!");
    }

    private void deleteCourse() {
        System.out.print("Enter Course ID to delete: ");
        int id = sc.nextInt();

        if (cdao.deleteCourse(id))
            System.out.println("Deleted successfully!");
        else
            System.out.println("Delete failed!");
    }

    private void viewCourseById() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        Course c = cdao.getCourseById(id);

        if (c == null)
            System.out.println("Course not found!");
        else
            System.out.println(c);
    }

    private void viewAllCourse() {
        List<Course> list = cdao.viewAllCourse();
        list.forEach(System.out::println);
    }

    private void getCoursesByCredits() {
        System.out.print("Enter Credits: ");
        int credits = sc.nextInt();

        cdao.getCoursesByCredits(credits).forEach(System.out::println);
    }
    private void getDepartmentWiseStudentCount(){
        Map<String,Long> result = sdao.getDepartmentWiseStudentCount();
        result.forEach((dept,count)->{
            System.out.println(dept+"="+count);
        });
    }
     private void enrollStudentMenu() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int cid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Enrollment Date (yyyy-mm-dd): ");
        Date d = java.sql.Date.valueOf(sc.nextLine());

        Enrollment e = new Enrollment(0, sid, cid, d);

        if (edao.enrollStudent(e))
            System.out.println("Student enrolled successfully!");
        else
            System.out.println("Enrollment failed!");
    }

    private void deleteEnrollmentMenu() {
        System.out.print("Enter Enrollment ID to delete: ");
        int id = sc.nextInt();

        if (edao.deleteEnrollment(id))
            System.out.println("Enrollment deleted!");
        else
            System.out.println("Failed to delete enrollment!");
    }

    private void viewEnrollmentsByStudent() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        List<Enrollment> list = edao.getEnrollmentsByStudent(sid);
        list.forEach(System.out::println);
    }

    private void viewEnrollmentsByCourse() {
        System.out.print("Enter Course ID: ");
        int cid = sc.nextInt();

        List<Enrollment> list = edao.getEnrollmentsByCourse(cid);
        list.forEach(System.out::println);
    }

    private void viewCoursesOfStudent() {
        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        List<Course> list = edao.getCoursesOfStudent(sid);
        list.forEach(System.out::println);
    }

    private void viewStudentsInCourse() {
        System.out.print("Enter Course ID: ");
        int cid = sc.nextInt();

        List<Student> list = edao.getStudentsInCourse(cid);
        list.forEach(System.out::println);
    }

    private void viewStudentsNotEnrolled() {
        List<Student> list = edao.getStudentnotEnrolledinanyCourse();
        list.forEach(System.out::println);
    }

}
