import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
        System.out.println("Student Added Successfully!\n");
    }

    public void showStudents() {
        if (list.isEmpty()) {
            System.out.println("No Students Found!\n");
            return;
        }
        for (Student s : list) {
            System.out.println(s);
        }
        System.out.println();
    }

    public Student searchStudent(int id) {
        for (Student s : list) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void deleteStudent(int id) {
        Student s = searchStudent(id);
        if (s != null) {
            list.remove(s);
            System.out.println("Student Deleted Successfully!\n");
        } else {
            System.out.println("Student Not Found!\n");
        }
    }

    public void editStudent(int id, String name, String course, int age) {
        Student s = searchStudent(id);
        if (s != null) {
            s.setName(name);
            s.setCourse(course);
            s.setAge(age);
            System.out.println("Student Updated Successfully!\n");
        } else {
            System.out.println("Student Not Found!\n");
        }
    }
}
