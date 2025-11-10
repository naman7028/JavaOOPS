class Professor {
    private String name;

    public Professor(String name) {
        this.name = name;
    }

    public void teachCourse(Course c) {
        System.out.println("Professor " + name + " is now teaching course: " + c.getCourseName());
    }

    public String getName() {
        return name;
    }
}

class Student {
    private String name;
    private Course[] enrolledCourses;
    private int count = 0;

    public Student(String name, int maxCourses) {
        this.name = name;
        enrolledCourses = new Course[maxCourses];
    }

    // Communication: Student enrolls in a Course
    public void enrollCourse(Course c) {
        enrolledCourses[count++] = c;
        System.out.println("Student " + name + " has enrolled in course: " + c.getCourseName());
    }

    public String getName() {
        return name;
    }

    public void showEnrolledCourses() {
        System.out.println("\nCourses enrolled by " + name + ":");
        for (int i = 0; i < count; i++) {
            System.out.println(" - " + enrolledCourses[i].getCourseName());
        }
    }
}

class Course {
    private String courseName;
    private Professor professor; // Aggregation
    private Student[] students;
    private int studentCount = 0;

    public Course(String courseName, int maxStudents) {
        this.courseName = courseName;
        this.students = new Student[maxStudents];
    }

    public String getCourseName() {
        return courseName;
    }

    // Communication: Professor assigned to course
    public void assignProfessor(Professor p) {
        this.professor = p;
        System.out.println("Course " + courseName + " now has professor: " + p.getName());
        p.teachCourse(this);
    }

    // Add student reference
    public void addStudent(Student s) {
        students[studentCount++] = s;
    }

    public void showCourseDetails() {
        System.out.println("\n===== Course Details: " + courseName + " =====");

        System.out.println("Professor teaching this course:");
        if (professor != null) {
            System.out.println(" - " + professor.getName());
        } else {
            System.out.println(" No professor assigned yet!");
        }

        System.out.println("Students enrolled:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println(" - " + students[i].getName());
        }
    }
}

public class CollageSystem {
    public static void main(String[] args) {

        // Create Professors
        Professor prof1 = new Professor("Dr. Neha");
        Professor prof2 = new Professor("Dr. Arjun");

        // Create Students
        Student st1 = new Student("Naman", 5);
        Student st2 = new Student("Priya", 5);
        Student st3 = new Student("Rahul", 5);

        // Create Courses
        Course c1 = new Course("Data Structures", 10);
        Course c2 = new Course("Machine Learning", 10);

        // Assign Professors to Courses
        c1.assignProfessor(prof1);
        c2.assignProfessor(prof2);

        // Students Enroll in Courses
        st1.enrollCourse(c1);
        c1.addStudent(st1);

        st2.enrollCourse(c1);
        c1.addStudent(st2);

        st2.enrollCourse(c2);
        c2.addStudent(st2);

        st3.enrollCourse(c2);
        c2.addStudent(st3);

        // Show enrolled courses for students
        st1.showEnrolledCourses();
        st2.showEnrolledCourses();
        st3.showEnrolledCourses();

        // Show course details
        c1.showCourseDetails();
        c2.showCourseDetails();
    }
}
