public class Person {
    // 1. Common fields for all people
    protected String name;
    protected String email;

    // Note: "protected" means child classes can access these variables directly,
    // but classes outside the family tree cannot.

    // 2. Constructor for Parent
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // 3. Common behavior
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}
