import java.util.*;

class Course {
    String courseCode;
    int capacity;

    HashSet<String> enrolledStudents = new HashSet<>();
    ArrayList<String> prerequisites = new ArrayList<>();
    LinkedList<String> waitlist = new LinkedList<>();

    Course(String courseCode, int capacity) {
        this.courseCode = courseCode;
        this.capacity = capacity;
    }

    void addPrerequisite(String code) {
        prerequisites.add(code);
    }

    void registerStudent(String studentID) {
        if (enrolledStudents.contains(studentID) || waitlist.contains(studentID)) {
            System.out.println(studentID + " already registered.");
            return;
        }

        if (enrolledStudents.size() < capacity) {
            enrolledStudents.add(studentID);
            System.out.println(studentID + " enrolled successfully.");
        } else {
            waitlist.addLast(studentID);
            System.out.println(studentID + " added to waitlist.");
        }
    }

    void dropStudent(String studentID) {
        if (enrolledStudents.remove(studentID)) {
            System.out.println(studentID + " dropped the course.");

            if (!waitlist.isEmpty()) {
                String nextStudent = waitlist.removeFirst();
                enrolledStudents.add(nextStudent);
                System.out.println(nextStudent + " promoted from waitlist.");
            }
        } else if (waitlist.remove(studentID)) {
            System.out.println(studentID + " removed from waitlist.");
        } else {
            System.out.println("Student not found.");
        }
    }

    void displayCourse() {
        System.out.println("\nCourse: " + courseCode);
        System.out.println("Enrolled Students: " + enrolledStudents);
        System.out.println("Prerequisites: " + prerequisites);
        System.out.println("Waitlist: " + waitlist);
    }
}

public class CourseRegistrationPortal {
    public static void main(String[] args) {
        HashMap<String, Course> courses = new HashMap<>();

        Course c1 = new Course("UCS503", 2);
        c1.addPrerequisite("UCS201");
        c1.addPrerequisite("UCS301");

        courses.put(c1.courseCode, c1);

        Course c2 = new Course("UCS615", 3);
        c2.addPrerequisite("UCS210");

        courses.put(c2.courseCode, c2);

        courses.get("UCS503").registerStudent("ST101");
        courses.get("UCS503").registerStudent("ST102");
        courses.get("UCS503").registerStudent("ST103");

        courses.get("UCS503").dropStudent("ST101");

        courses.get("UCS503").displayCourse();
    }
}
