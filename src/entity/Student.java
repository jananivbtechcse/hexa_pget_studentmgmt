package src.entity;

import java.util.Date;

public class Student {
    private int sid;
    private String sname;
    private String email;
    private int phone;
    private Date dob;
    private String department;

    public Student() {}

    public Student(int sid, String sname, String email, int phone, Date dob, String department) {
        this.sid = sid;
        this.sname = sname;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
        this.department = department;
    }

    public int getStudentId() { return sid; }
    public void setStudentId(int sid) { this.sid = sid; }

    public String getSname() { return sname; }
    public void setSname(String sname) { this.sname = sname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getPhone() { return phone; }
    public void setPhone(int phone) { this.phone = phone; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return "{" + sid + "|" + sname + "|" + email + "|" + phone + "|" + dob + "|" + department + "}";
    }
}
