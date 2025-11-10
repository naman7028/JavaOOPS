import java.util.ArrayList;
import java.util.List;

// ------------------- Course Class -------------------
class Course {
    private String courseName;
    private List<Student> enrolledStudents;

    public Course(String courseName) {
        this.courseName = courseName;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    // Association: student enrolls in course
    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    public void showEnrolledStudents() {
        System.out.println("Students enrolled in " + courseName + ":");
        for (Student student : enrolledStudents) {
            System.out.println("- " + student.getName());
        }
        System.out.println();
    }
}

// ------------------- Student Class -------------------
class Student {
    private String name;
    private List<Course> courses;

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Association: student enrolls in multiple courses
    public void enrollInCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.enrollStudent(this);  // link both sides
        }
    }

    public void showCourses() {
        System.out.println(name + " is enrolled in:");
        for (Course course : courses) {
            System.out.println("- " + course.getCourseName());
        }
        System.out.println();
    }
}

// ------------------- School Class -------------------
class School {
    private String schoolName;
    private List<Student> students;  // Aggregation: school HAS students (but students can exist independently)

    public School(String schoolName) {
        this.schoolName = schoolName;
        this.students = new ArrayList<>();
    }

    // Aggregation: add student to school
    public void addStudent(Student student) {
        students.add(student);
    }

    public void showAllStudents() {
        System.out.println("Students at " + schoolName + ":");
        for (Student student : students) {
            System.out.println("- " + student.getName());
        }
        System.out.println();
    }
}

// ------------------- Main Class -------------------
public class SchoolSystemDemo {
    public static void main(String[] args) {

        // Create School
        School school = new School("Green Valley School");

        // Create Students
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");

        // Create Courses
        Course c1 = new Course("Mathematics");
        Course c2 = new Course("Science");
        Course c3 = new Course("History");

        // Aggregation: adding students to school
        school.addStudent(s1);
        school.addStudent(s2);

        // Association: enroll students in courses
        s1.enrollInCourse(c1);
        s1.enrollInCourse(c2);

        s2.enrollInCourse(c2);
        s2.enrollInCourse(c3);

        // Display info
        school.showAllStudents();

        s1.showCourses();
        s2.showCourses();

        c1.showEnrolledStudents();
        c2.showEnrolledStudents();
        c3.showEnrolledStudents();
    }
}
