public class College {
    // static Methods
    public static int add(int x, int y) {
        return x + y;
    } // Can call without objects

    // Instance Variables
    private String name;
    private int id;

    // Static Variable
    private static int studentCount = 0;
    private static String collegeName = "KTUN";

    public College(String name, int id) {
        this.name = name;
        this.id = id;
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void display() {
        System.out.println(name + " " + id);
        System.out.println("College: " + collegeName);
    }
}
