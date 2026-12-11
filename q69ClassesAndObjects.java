// 1. Blueprint (Class) for a Student
class Student {
    // Attributes (Instance Variables)
    String name;
    int marks;

    // Behavior (Method)
    void displayDetails() {
        System.out.println("Student Name: " + name + " | Marks: " + marks);
    }
}

// 2. Main class where the program starts
public class q69ClassesAndObjects {
    public static void main(String[] args) {
        // Create first object (s1)
        Student s1 = new Student();
        s1.name = "Aarav";
        s1.marks = 92;

        // Create second object (s2)
        Student s2 = new Student();
        s2.name = "Ananya";
        s2.marks = 88;

        // Call the method on each object
        s1.displayDetails();
        s2.displayDetails();
        
    }
}

/*
Student Name: Aarav | Marks: 92
Student Name: Ananya | Marks: 88

 */