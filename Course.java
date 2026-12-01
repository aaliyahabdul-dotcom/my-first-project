public class Course {
    static String college = "Cambridge University";
    String courseCode = "CSC208";
    int points = 3;

    public static void main(String[] args) {
        Course course1 = new Course();
        System.out.println(college);
        System.out.println(course1.courseCode);
        System.out.println(course1.points);
        course1.displayCourseInfo();
    }

    void displayCourseInfo() {
        System.out.println("Non-static method");
    }
}