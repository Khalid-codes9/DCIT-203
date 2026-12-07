public class Course {
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private String department;

    public Course(String courseCode, String courseTitle, int creditHours, String department) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be greater than zero.");
        }
        this.creditHours = creditHours;
        this.department = department;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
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

    public String getCourseDetails() {
        return String.format("[%s] %s (%d credit hours) - %s",
                courseCode, courseTitle, creditHours, department);
    }

    @Override
    public String toString() {
        return getCourseDetails();
    }
}
public class Course {
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private String department;

    public Course(String courseCode, String courseTitle, int creditHours, String department) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be greater than zero.");
        }
        this.creditHours = creditHours;
        this.department = department;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getDepartment() {
        return department;
    }

    public void displayCourseDetails() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Title: " + courseTitle);
        System.out.println("Credit Hours: " + creditHours);
        System.out.println("Department: " + department);
    }

    public int calculateCourseLoad() {
        return creditHours * 2;
    }
}
public class PracticalCourse extends Course {
    private int laboratoryHours;
    private String equipmentRequired;

    public PracticalCourse(String courseCode, String courseTitle, int creditHours,
                           String department, int laboratoryHours, String equipmentRequired) {
        super(courseCode, courseTitle, creditHours, department);
        if (laboratoryHours < 0) {
            throw new IllegalArgumentException("Laboratory hours cannot be negative.");
        }
        this.laboratoryHours = laboratoryHours;
        this.equipmentRequired = equipmentRequired;
    }

    public int getLaboratoryHours() {
        return laboratoryHours;
    }

    public String getEquipmentRequired() {
        return equipmentRequired;
    }

    public int calculateTotalWeeklyHours() {
        return calculateCourseLoad() + laboratoryHours;
    }

    @Override
    public void displayCourseDetails() {
        super.displayCourseDetails();
        System.out.println("Laboratory Hours: " + laboratoryHours);
        System.out.println("Equipment Required: " + equipmentRequired);
        System.out.println("Total Weekly Hours: " + calculateTotalWeeklyHours());
    }
}
public class TheoreticalCourse extends Course {
    private int lectureSessions;
    private String assessmentType;

    public TheoreticalCourse(String courseCode, String courseTitle, int creditHours,
                             String department, int lectureSessions, String assessmentType) {
        super(courseCode, courseTitle, creditHours, department);
        if (lectureSessions < 0) {
            throw new IllegalArgumentException("Lecture sessions cannot be negative.");
        }
        this.lectureSessions = lectureSessions;
        this.assessmentType = assessmentType;
    }

    public int getLectureSessions() {
        return lectureSessions;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    @Override
    public void displayCourseDetails() {
        super.displayCourseDetails();
        System.out.println("Lecture Sessions per Week: " + lectureSessions);
        System.out.println("Assessment Type: " + assessmentType);
    }
}
import java.util.ArrayList;
import java.util.List;

public class CourseManagementApp {
    public static void main(String[] args) {
        // 1. Create at least two practical courses and two theoretical courses
        PracticalCourse practical1 = new PracticalCourse(
                "DCIT204", "Data Structures and Algorithms Lab", 3,
                "Computer Science", 4, "Workstations and Java IDE");
        PracticalCourse practical2 = new PracticalCourse(
                "DCIT206", "Digital Electronics Lab", 3,
                "Computer Science", 3, "Oscilloscopes, Breadboards, Logic Gates");

        TheoreticalCourse theoretical1 = new TheoreticalCourse(
                "DCIT201", "Programming II", 3,
                "Computer Science", 2, "Examination");
        TheoreticalCourse theoretical2 = new TheoreticalCourse(
                "MATH223", "Linear Algebra", 3,
                "Mathematics", 3, "Continuous Assessment");

        List<Course> courses = new ArrayList<>();
        courses.add(practical1);
        courses.add(practical2);
        courses.add(theoretical1);
        courses.add(theoretical2);

        // 2. Display the details of all courses
        System.out.println("=== ALL COURSE DETAILS ===");
        for (Course course : courses) {
            course.displayCourseDetails();
            System.out.println("----------------------------------------");
        }

        // 3. Calculate and display the total weekly hours for each practical course
        System.out.println("\n=== TOTAL WEEKLY HOURS (PRACTICAL COURSES) ===");
        for (Course course : courses) {
            if (course instanceof PracticalCourse) {
                PracticalCourse pc = (PracticalCourse) course;
                System.out.println(pc.getCourseCode() + " (" + pc.getCourseTitle() + "): "
                        + pc.calculateTotalWeeklyHours() + " total weekly hours");
            }
        }

        // 4. Display the course load for all courses
        System.out.println("\n=== COURSE LOAD (ALL COURSES) ===");
        for (Course course : courses) {
            System.out.println(course.getCourseCode() + " (" + course.getCourseTitle() + "): "
                    + course.calculateCourseLoad() + " contact hours");
        }

        // 5. Test the system with invalid credit hours and verify constructor validation
        System.out.println("\n=== INVALID CREDIT HOURS VALIDATION TEST ===");
        try {
            Course invalidCourse = new TheoreticalCourse(
                    "DCIT299", "Invalid Credit Course", 0,
                    "Computer Science", 2, "Examination");
            invalidCourse.displayCourseDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught invalid credit hours as expected: " + e.getMessage());
        }
    }
}
public abstract class Assessment {
    protected String assessmentId;
    protected String studentName;
    protected String studentId;

    public Assessment(String assessmentId, String studentName, String studentId) {
        if (assessmentId == null || assessmentId.isBlank()) {
            throw new IllegalArgumentException("Assessment ID cannot be blank.");
        }
        if (studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be blank.");
        }
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("Student ID cannot be blank.");
        }
        this.assessmentId = assessmentId;
        this.studentName = studentName;
        this.studentId = studentId;
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void displayAssessmentInfo() {
        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Student Name:  " + studentName);
        System.out.println("Student ID:    " + studentId);
    }

    // Polymorphic method to be implemented by each assessment programme subclass
    public abstract double calculateFinalScore();
}
public class ProjectAssessment extends Assessment {
    private double projectScore;
    private double presentationScore;

    public ProjectAssessment(String assessmentId, String studentName, String studentId,
                             double projectScore, double presentationScore) {
        super(assessmentId, studentName, studentId);
        if (projectScore < 0 || projectScore > 50) {
            throw new IllegalArgumentException("Project score must be between 0 and 50.");
        }
        if (presentationScore < 0 || presentationScore > 50) {
            throw new IllegalArgumentException("Presentation score must be between 0 and 50.");
        }
        this.projectScore = projectScore;
        this.presentationScore = presentationScore;
    }

    public double getProjectScore() {
        return projectScore;
    }

    public double getPresentationScore() {
        return presentationScore;
    }

    @Override
    public double calculateFinalScore() {
        return projectScore + presentationScore;
    }

    @Override
    public void displayAssessmentDetails() {
        super.displayAssessmentDetails();
        System.out.println("Assessment Type:    Project Assessment");
        System.out.println("Project Score:      " + projectScore + " / 50");
        System.out.println("Presentation Score: " + presentationScore + " / 50");
        System.out.println("Final Score:        " + calculateFinalScore());
    }
}
import java.util.ArrayList;
import java.util.List;

public class AssessmentManager {
    public static void main(String[] args) {
        List<Assessment> assessments = new ArrayList<>();

        // Add at least two students for each assessment category
        assessments.add(new ExaminationAssessment("ASS-101", "Kwame Mensah", "STU-001", 24.0, 58.0));
        assessments.add(new ExaminationAssessment("ASS-102", "Ama Boateng", "STU-002", 18.5, 42.0));

        assessments.add(new ProjectAssessment("ASS-201", "Kofi Asare", "STU-003", 42.0, 36.0));
        assessments.add(new ProjectAssessment("ASS-202", "Esi Owusu", "STU-004", 30.0, 28.5));

        assessments.add(new PracticalAssessment("ASS-301", "Yaw Darko", "STU-005", 50.0, 32.0));
        assessments.add(new PracticalAssessment("ASS-302", "Abena Appiah", "STU-006", 44.0, 22.0));

        // Display each student's assessment details
        System.out.println("=== ALL STUDENT ASSESSMENT DETAILS ===");
        for (Assessment assessment : assessments) {
            assessment.displayAssessmentDetails();
            System.out.println("----------------------------------------");
        }

        // Calculate and display final score for each student through an Assessment reference
        System.out.println("\n=== FINAL SCORES BY STUDENT ===");
        double totalScore = 0.0;
        for (Assessment ref : assessments) {
            double finalScore = ref.calculateFinalScore();
            totalScore += finalScore;
            System.out.printf("%s (%s) - Assessment %s: %.2f%n",
                    ref.studentName, ref.studentId, ref.assessmentId, finalScore);
        }

        // Display average final score for all students
        double averageScore = assessments.isEmpty() ? 0.0 : totalScore / assessments.size();
        System.out.printf("%nAverage Final Score (All Students): %.2f%n", averageScore);

        // Identify and display students whose final scores are at least 70
        System.out.println("\n=== STUDENTS WITH FINAL SCORE >= 70 ===");
        boolean foundQualifyingStudent = false;
        for (Assessment ref : assessments) {
            double finalScore = ref.calculateFinalScore();
            if (finalScore >= 70.0) {
                foundQualifyingStudent = true;
                System.out.printf("%s (%s) - Final Score: %.2f%n",
                        ref.studentName, ref.studentId, finalScore);
            }
        }
        if (!foundQualifyingStudent) {
            System.out.println("No students scored 70 or above.");
        }
    }
}