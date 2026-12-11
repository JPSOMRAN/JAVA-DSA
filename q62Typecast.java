import java.util.Scanner;

public class q62Typecast {
    
    public static void main(String[] args) {
        try (Scanner obj = new Scanner(System.in)) {
            char ch = 'b';
            System.out.println(ch);       // Prints: b
            
            int x = (int) ch;             // Explicit typecast ('b' -> 98)
            System.out.println(x);        // Prints: 98
            
            int y = obj.next().charAt(0); // Implicit typecast ('a' -> 97)
            System.out.println(y);        // Prints: 97
            
        } // obj.close() is called automatically here
    }
}
