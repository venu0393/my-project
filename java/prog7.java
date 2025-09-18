class Student {
    String name;
    Student(String n){ name = n; }
}
public class prog7 {
    public static void main(String[] args) {
        Student s = new Student("Ravi");
        System.out.println("Student: " + s.name);
    }
}
