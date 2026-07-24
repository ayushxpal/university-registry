import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String STUDENT_FILE = "students.csv";
    private static final String COURSE_FILE = "courses.csv";

    // 1. Save all students to CSV
    public static void saveStudents(List<Student> students) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STUDENT_FILE))) {
            for (Student s : students) {
                writer.println(s.getId() + "," + s.getName() + "," + s.getEmail() + "," + s.getCgpa());
            }
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // 2. Load all students from CSV
    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(STUDENT_FILE);
        if (!file.exists()) {
            return students; // Return empty list if no file exists yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String email = parts[2].trim();
                    double cgpa = Double.parseDouble(parts[3].trim());
                    students.add(new Student(id, name, email, cgpa));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
        return students;
    }

    // 3. Save all courses to CSV
    public static void saveCourses(List<Course> courses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(COURSE_FILE))) {
            for (Course c : courses) {
                writer.println(c.getCourseCode() + "," + c.getCourseName() + "," + c.getMaxSeats() + "," + c.getFilledSeats());
            }
        } catch (IOException e) {
            System.out.println("Error saving courses: " + e.getMessage());
        }
    }

    // 4. Load all courses from CSV
    public static List<Course> loadCourses() {
        List<Course> courses = new ArrayList<>();
        File file = new File(COURSE_FILE);
        if (!file.exists()) {
            return courses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String code = parts[0].trim();
                    String name = parts[1].trim();
                    int maxSeats = Integer.parseInt(parts[2].trim());
                    int filledSeats = Integer.parseInt(parts[3].trim());
                    
                    Course course = new Course(code, name, maxSeats);
                    course.setFilledSeats(filledSeats);
                    courses.add(course);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading courses: " + e.getMessage());
        }
        return courses;
    }
}
