package src.entity;

import java.util.Date;

public class Enrollment {

    private int enrollmentId;
    private int sid;
    private int courseId;
    private Date enrollDate;

    public Enrollment() {}

    public Enrollment(int enrollmentId, int sid, int courseId, Date enrollDate) {
        this.enrollmentId = enrollmentId;
        this.sid = sid;
        this.courseId = courseId;
        this.enrollDate = enrollDate;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public int getSid() {
        return sid;
    }

    public int getCourseId() {
        return courseId;
    }

    public Date getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setEnrollDate(Date enrollDate) {
        this.enrollDate = enrollDate;
    }


    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId=" + enrollmentId +
                ", sid=" + sid +
                ", courseId=" + courseId +
                ", enrollDate=" + enrollDate +
                '}';
    }
}
