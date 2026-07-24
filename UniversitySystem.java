import java.util.List;
import java.util.Scanner;

public class UniversitySystem {
    private static List<Student> students;
    private static List<Course> courses;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Load data from files upon startup
        students = DatabaseManager.loadStudents();
        courses = DatabaseManager.loadCourses();

        System.out.println("=========================================");
        System.out.println("   UNIVERSITY REGISTRY SYSTEM STARTUP    ");
        System.out.println("=========================================");
        System.out.println("Loaded " + students.size() + " students and " + courses.size() + " courses from database.");

        boolean running = true;
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register a New Student");
            System.out.println("2. Create a New Course");
            System.out.println("3. Enroll Student in a Course");
            System.out.println("4. View All Students");
            System.out.println("5. View All Courses");
            System.out.println("6. Run Concurrent Enrollment Simulation");
            System.out.println("7. Exit");
            System.out.print("Select an option (1-7): ");

            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    registerStudent();
                    break;
                case "2":
                    createCourse();
                    break;
                case "3":
                    enrollStudent();
                    break;
                case "4":
                    viewAllStudents();
                    break;
                case "5":
                    viewAllCourses();
                    break;
                case "6":
                    runConcurrentSimulation();
                    break;
                case "7":
                    running = false;
                    System.out.println("Shutting down University Registry. Data saved successfully.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 7.");
            }
        }
    }

    // 1. Register a New Student
    private static void registerStudent() {
        System.out.println("\n--- Register Student ---");
        System.out.print("Enter Student ID (Integer): ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        // Check if ID is unique
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("ERROR: Student with ID " + id + " already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter CGPA: ");
        double cgpa = Double.parseDouble(scanner.nextLine().trim());

        Student student = new Student(id, name, email, cgpa);
        students.add(student);
        DatabaseManager.saveStudents(students); // Persist immediately
        System.out.println("SUCCESS: Student " + name + " registered and saved to database.");
    }

    // 2. Create a New Course
    private static void createCourse() {
        System.out.println("\n--- Create Course ---");
        System.out.print("Enter Course Code (e.g. CS101): ");
        String code = scanner.nextLine().trim();

        // Check if code is unique
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) {
                System.out.println("ERROR: Course with code " + code + " already exists!");
                return;
            }
        }

        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Max Capacity/Seats: ");
        int maxSeats = Integer.parseInt(scanner.nextLine().trim());

        Course course = new Course(code, name, maxSeats);
        courses.add(course);
        DatabaseManager.saveCourses(courses); // Persist immediately
        System.out.println("SUCCESS: Course " + name + " created and saved to database.");
    }

    // 3. Enroll Student in a Course
    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student ---");
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        Student student = null;
        for (Student s : students) {
            if (s.getId() == id) {
                student = s;
                break;
            }
        }

        if (student == null) {
            System.out.println("ERROR: Student with ID " + id + " not found!");
            return;
        }

        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine().trim();

        Course course = null;
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) {
                course = c;
                break;
            }
        }

        if (course == null) {
            System.out.println("ERROR: Course " + code + " not found!");
            return;
        }

        // Enroll (thread-safe method)
        boolean success = course.enroll(student.getName());
        if (success) {
            DatabaseManager.saveCourses(courses); // Save updated filled seats to file
        }
    }

    // 4. View All Students
    private static void viewAllStudents() {
        System.out.println("\n--- Registered Students ---");
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : students) {
            System.out.println("---------------------------------");
            s.displayInfo();
        }
        System.out.println("---------------------------------");
    }

    // 5. View All Courses
    private static void viewAllCourses() {
        System.out.println("\n--- Available Courses ---");
        if (courses.isEmpty()) {
            System.out.println("No courses created yet.");
            return;
        }
        for (Course c : courses) {
            System.out.println("Code: " + c.getCourseCode() + " | Name: " + c.getCourseName() + " | Seats: " + c.getFilledSeats() + "/" + c.getMaxSeats());
        }
    }

    // 6. Run Concurrent Enrollment Simulation (Concurrency test)
    private static void runConcurrentSimulation() {
        System.out.println("\n--- Starting Concurrent Enrollment Simulation ---");
        System.out.println("Creating a target course: CS-501 (Advanced Algorithms) with Max 2 seats.");
        
        // Target course with only 2 seats
        Course simCourse = new Course("CS-501", "Advanced Algorithms", 2);

        // We create 5 threads representing 5 different students trying to enroll at the same millisecond
        String[] applicants = {"Alice", "Bob", "Charlie", "David", "Ethan"};
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            final String name = applicants[i];
            threads[i] = new Thread(() -> {
                System.out.println(name + " is sending enrollment request...");
                simCourse.enroll(name);
            });
        }

        System.out.println("Launching 5 enrollment requests simultaneously...\n");
        // Start all threads simultaneously
        for (Thread t : threads) {
            t.start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Simulation interrupted: " + e.getMessage());
            }
        }

        System.out.println("\n--- Simulation Complete ---");
        System.out.println("Final Seats Filled in CS-501: " + simCourse.getFilledSeats() + "/" + simCourse.getMaxSeats());
        System.out.println("Because the enroll() method is synchronized, exactly 2 students succeeded, and 3 failed.");
        System.out.println("If it weren't synchronized, overbooking or seat corruption would occur.");
    }
}
