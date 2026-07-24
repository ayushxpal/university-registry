public class Student extends Person {
    private int id;
    private double cgpa;

    // Constructor
    public Student(int id, String name, String email, double cgpa) {
        super(name, email);
        this.id = id;
        setCgpa(cgpa); // Enforces validation on construction
    }

    // Getters and Setters with Encapsulation validation
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 10.0) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Warning: Invalid CGPA (" + cgpa + "). Set to default 0.0.");
            this.cgpa = 0.0;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id);
        super.displayInfo();
        System.out.println("CGPA: " + cgpa);
    }
}
