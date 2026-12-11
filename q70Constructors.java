class Student {
    String name;
    int marks;

    // Parameterized Constructor (runs automatically when 'new Student(...)' is called)
    Student(String name, int marks) {
        this.name = name;   // 'this.name' refers to the object's variable
        this.marks = marks; // 'marks' refers to the parameter passed in
    }

    void displayDetails() {
        System.out.println("Student Name: " + name + " | Marks: " + marks);
        
    }
    
}

public class q70Constructors {
    public static void main(String[] args) {
        // Create and initialize objects in a single line each
        Student s1 = new Student("Aarav", 92);
        Student s2 = new Student("Ananya", 88);

        s1.displayDetails();
        s2.displayDetails();
    }
}
/*
Student Name: Aarav | Marks: 92
Student Name: Ananya | Marks: 88

 */
