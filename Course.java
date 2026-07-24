public class Course {
    private String courseCode;
    private String courseName;
    private int maxSeats;
    private int filledSeats;

    public Course(String courseCode, String courseName, int maxSeats) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxSeats = maxSeats;
        this.filledSeats = 0;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getFilledSeats() {
        return filledSeats;
    }

    public void setFilledSeats(int filledSeats) {
        this.filledSeats = filledSeats;
    }

    // Thread-safe enrollment method (Puts a lock on the course seats)
    public synchronized boolean enroll(String studentName) {
        if (filledSeats < maxSeats) {
            // Simulate processing latency to show context switching / race condition safety
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
            filledSeats++;
            System.out.println("SUCCESS: " + studentName + " successfully enrolled in " + courseName + " (" + filledSeats + "/" + maxSeats + ")");
            return true;
        } else {
            System.out.println("FAILED: " + studentName + " could not enroll in " + courseName + ". Course is FULL!");
            return false;
        }
    }
}
