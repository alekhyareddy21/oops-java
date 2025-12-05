package oops;

class Student {
    private String name; // private data

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Getter method
    public String getName() {
        return name;
    }
}

public class encaptulation{
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Alekhya");
        System.out.println("Student name: " + s.getName());
    }
}
