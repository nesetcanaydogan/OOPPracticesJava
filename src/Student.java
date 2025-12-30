public class Student {
    String name;
    int grade;
    double gpa;

    public Student(String name, int grade, double gpa) {
        this.name = name;
        this.grade = grade;
        this.gpa = gpa;
    }

    // this() ile diğer constructor'ı çağır
    public Student(String name, int grade) {
        this(name, grade, 0.0);  // Üstteki constructor'ı çağırır
    }

    public Student(String name) {
        this(name, 0, 0.0);
    }

    public Student() {
        this("Bilinmiyor", 0, 0.0);
    }

    void displayInfo () {
        System.out.println(name + " " + grade + " " + gpa);
    }
}
