class std {
    int id;
    String name;
    int age;
    int fees;
    char grade;

    std(String n) {
        name = n;
    }

    std(int i, String n) {
        id = i;
        name = n;
    }

    std(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    std(int i, String n, int a, int f) {
        id = i;
        name = n;
        age = a;
        fees = f;
    }

    std(int i, String n, int a, int f, char c) {
        id = i;
        name = n;
        age = a;
        fees = f;
        grade = c;
    }

    void display() {
        System.out.println("ID: " + id + " Name: " + name + " Age: " + age + " Fees Paid: " + fees + " Grade: " + grade);
    }

    public static void main(String args[]) {
        std s1 = new std("Parth");
        std s2 = new std(1, "Abhijeet");
        std s3 = new std(2, "Samarth", 57);                 // Corrected – 3 arguments matching the constructor with 3 params
        std s4 = new std(3, "Ayush", 77, 500000, 'A');

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
