import java.util.ArrayList;

public class Student {

    int id;
    String name;

    ArrayList<Course> registeredCourses = new ArrayList<>();

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void register(Course c) {

        if (registeredCourses.contains(c)) {
            System.out.println("Already Registered for this Course.");
            return;
        }

        if (c.capacity > 0) {
            registeredCourses.add(c);
            c.capacity--;
            System.out.println("Registered Successfully.");
        } else {
            System.out.println("Course Full.");
        }

    }

    public void drop(Course c) {

        if (registeredCourses.remove(c)) {
            c.capacity++;
            System.out.println("Course Removed.");
        } else {
            System.out.println("Course Not Found.");
        }

    }

    public void showCourses() {

        System.out.println("Registered Courses:");

        for (Course c : registeredCourses)
            System.out.println(c.code + " " + c.title);

    }

}
