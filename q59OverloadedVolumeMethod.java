public class q59OverloadedVolumeMethod {
    public static void main(String[] args) {
        System.out.println("Cube Volume (side = 4): " + volume(4));
        System.out.printf("Cylinder Volume (r = 3.0, h = 5.0): %.2f\n", volume(3.0, 5.0));
        System.out.println("Cuboid Volume (2 x 3 x 4): " + volume(2, 3, 4));
    }

    // Overload 1: Cube (1 int)
    public static int volume(int side) {
        return side * side * side;
    }

    // Overload 2: Cylinder (2 doubles)
    public static double volume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    // Overload 3: Cuboid (3 ints)
    public static int volume(int length, int breadth, int height) {
        return length * breadth * height;
    }
}


// Cube Volume (side = 4): 64
// Cylinder Volume (r = 3.0, h = 5.0): 141.37
// Cuboid Volume (2 x 3 x 4): 24