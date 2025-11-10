class Faculty {
    private String name;

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Department {
    private String deptName;

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }
}

class University {
    private String universityName;

    // Composition: Departments belong strictly to the University
    private Department[] departments;
    private int deptCount = 0;

    // Aggregation: Faculty can exist independently, just referenced by University
    private Faculty[] facultyMembers;
    private int facCount = 0;

    public University(String universityName, int maxDepts, int maxFaculty) {
        this.universityName = universityName;
        departments = new Department[maxDepts];   // University owns these departments
        facultyMembers = new Faculty[maxFaculty]; // Just references
    }

    public void addDepartment(String name) {
        departments[deptCount++] = new Department(name);
    }

    public void addFaculty(Faculty f) {
        facultyMembers[facCount++] = f;  // Aggregation
    }

    // Show departments and faculty
    public void showDetails() {
        System.out.println("University: " + universityName);
        System.out.println("\nDepartments (Composition):");
        for (int i = 0; i < deptCount; i++) {
            System.out.println(" - " + departments[i].getDeptName());
        }

        System.out.println("\nFaculty Members (Aggregation):");
        for (int i = 0; i < facCount; i++) {
            System.out.println(" - " + facultyMembers[i].getName());
        }
    }

    // Simulate deleting a University and all its departments
    public void deleteUniversity() {
        System.out.println("\nDeleting University: " + universityName);

        // Composition: departments get deleted automatically
        for (int i = 0; i < deptCount; i++) {
            departments[i] = null;
        }
        deptCount = 0;

        // faculty remain independent
        System.out.println("University deleted - Departments removed");
    }
}

public class UniversityFacalty {
    public static void main(String[] args) {

        // Creating Faculty objects (Aggregation)
        Faculty f1 = new Faculty("Dr. Sharma");
        Faculty f2 = new Faculty("Prof. Mehta");

        // Creating University
        University u = new University("Tech University", 5, 5);

        // Adding Departments (Composition)
        u.addDepartment("Computer Science");
        u.addDepartment("Mechanical Engineering");

        // Adding Faculty to University (Aggregation)
        u.addFaculty(f1);
        u.addFaculty(f2);

        System.out.println("=== Before Deleting University ===");
        u.showDetails();

        // Deleting university
        u.deleteUniversity();

        System.out.println("\n=== After Deleting University ===");
        u.showDetails();

        // Faculty still exists independently
        System.out.println("\nFaculty still exists outside University:");
        System.out.println(f1.getName());
        System.out.println(f2.getName());
    }
}
