public class Course {

    String code;
    String title;
    String description;
    int capacity;

    public Course(String code, String title, String description, int capacity) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
    }

    public void display() {
        System.out.println(code + " - " + title);
        System.out.println(description);
        System.out.println("Available Seats: " + capacity);
    }
}