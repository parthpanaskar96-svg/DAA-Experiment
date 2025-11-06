public class Addition {

    // Method to add 2 numbers
    int add(int a, int b) {
        return a + b;
    }

    // Method to add 3 numbers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method to add 4 numbers
    int add(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    // Method to add 5 numbers
    int add(int a, int b, int c, int d, int e) {
        return a + b + c + d + e;
    }

    public static void main(String[] args) {
        Addition addition = new Addition();

        System.out.println("Sum of 2 numbers: " + addition.add(10, 20));
        System.out.println("Sum of 3 numbers: " + addition.add(10, 20, 30));
        System.out.println("Sum of 4 numbers: " + addition.add(10, 20, 30, 40));
        System.out.println("Sum of 5 numbers: " + addition.add(10, 20, 30, 40, 50));
    }
}
