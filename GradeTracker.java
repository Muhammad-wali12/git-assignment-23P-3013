public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "001", new int[]{80, 90, 85}),
            new Student("Sara", "002", new int[]{70, 75, 65}),
            new Student("Hamza", "003", new int[]{95, 92, 98})
        };
        for (Student s : students) {
            System.out.println(s.name + ": " + s.average());
        }
    }
}