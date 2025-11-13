package app;

import model.Student;
import service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService svc = new StudentService();
        System.out.println("Loaded students: " + svc.getAllStudents().size());

        // Add a sample student
        Student s = new Student(1, "Alice", 20, "Mathematics");
        svc.addStudent(s);
        System.out.println("After adding:");
        for (Student st : svc.getAllStudents()) {
            System.out.println(st);
        }

        // Find the student
        Student found = svc.findStudentById(1);
        System.out.println("Found: " + (found != null ? found : "not found"));

        // Delete the student
        svc.deleteStudent(1);
        System.out.println("After deleting:");
        for (Student st : svc.getAllStudents()) {
            System.out.println(st);
        }
    }
}
