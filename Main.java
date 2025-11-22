import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    service.addStudent(new Student(id, name, course, age));
                    break;

                case 2:
                    service.showStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int sid = sc.nextInt();
                    Student s = service.searchStudent(sid);
                    if (s != null) System.out.println(s + "\n");
                    else System.out.println("Student Not Found!\n");
                    break;

                case 4:
                    System.out.print("Enter ID to Edit: ");
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String n = sc.nextLine();
                    System.out.print("New Course: ");
                    String c = sc.nextLine();
                    System.out.print("New Age: ");
                    int a = sc.nextInt();

                    service.editStudent(eid, n, c, a);
                    break;

                case 5:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    service.deleteStudent(did);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice!\n");
            }
        }
    }
}
