
import java.util.ArrayList;
import java.util.List;

public class CourseManagementApp {

    public static void main(String[] args) {
        List<Course> courses = new ArrayList<>();

        courses.add(new PracticalCourse("CS201", "Data Structures Lab", 4,
                "Computer Science", "Lab B-102", 3));
        courses.add(new TheoreticalCourse("MATH101", "Calculus I", 3,
                "Mathematics", 3, true));

        // Polymorphic call: invokes each subclass's overridden getCourseDetails()
        for (Course course : courses) {
            System.out.println(course.getCourseDetails());
        }
    }
}

class Course {

    private String courseCode;
    private String title;
    private int creditHours;
    private String department;

    public Course(String courseCode, String title, int creditHours, String department) {
        this.courseCode = courseCode;
        this.title = title;
        setCreditHours(creditHours);
        this.department = department;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be greater than zero.");
        }
        this.creditHours = creditHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Method designed to be overridden by subclasses for polymorphism
    public String getCourseDetails() {
        return String.format("[%s] %s (%d credits) - Dept: %s",
                courseCode, title, creditHours, department);
    }

    @Override
    public String toString() {
        return getCourseDetails();
    }
}

class PracticalCourse extends Course {

    private String labLocation;
    private int labHoursPerWeek;

    public PracticalCourse(String courseCode, String title, int creditHours,
            String department, String labLocation, int labHoursPerWeek) {
        super(courseCode, title, creditHours, department);
        this.labLocation = labLocation;
        this.labHoursPerWeek = labHoursPerWeek;
    }

    public String getLabLocation() {
        return labLocation;
    }

    public void setLabLocation(String labLocation) {
        this.labLocation = labLocation;
    }

    public int getLabHoursPerWeek() {
        return labHoursPerWeek;
    }

    public void setLabHoursPerWeek(int labHoursPerWeek) {
        this.labHoursPerWeek = labHoursPerWeek;
    }

    @Override
    public String getCourseDetails() {
        return super.getCourseDetails() + String.format(" | Practical Lab: %s (%d hrs/wk)",
                labLocation, labHoursPerWeek);
    }
}

class TheoreticalCourse extends Course {

    private int lectureHoursPerWeek;
    private boolean hasFinalExam;

    public TheoreticalCourse(String courseCode, String title, int creditHours,
            String department, int lectureHoursPerWeek, boolean hasFinalExam) {
        super(courseCode, title, creditHours, department);
        this.lectureHoursPerWeek = lectureHoursPerWeek;
        this.hasFinalExam = hasFinalExam;
    }

    public int getLectureHoursPerWeek() {
        return lectureHoursPerWeek;
    }

    public void setLectureHoursPerWeek(int lectureHoursPerWeek) {
        this.lectureHoursPerWeek = lectureHoursPerWeek;
    }

    public boolean isHasFinalExam() {
        return hasFinalExam;
    }

    public void setHasFinalExam(boolean hasFinalExam) {
        this.hasFinalExam = hasFinalExam;
    }

    @Override
    public String getCourseDetails() {
        return super.getCourseDetails() + String.format(" | Lecture: %d hrs/wk, Final Exam: %s",
                lectureHoursPerWeek, hasFinalExam ? "Yes" : "No");
    }
}
