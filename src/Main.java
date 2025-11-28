import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDao dao = new StudentDao();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Update 5.Delete 6.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Name: "); String name = sc.next();
                    System.out.print("Age: "); int age = sc.nextInt();
                    System.out.print("Course: "); String course = sc.next();
                    dao.add(new Student(0, name, age, course));
                    break;

                case 2:
                    dao.getAll().forEach(s ->
                            System.out.println(s.getId()+" "+s.getName()+" "+s.getAge()+" "+s.getCourse()));
                    break;

                case 3:
                    System.out.print("ID: ");
                    Student s = dao.getById(sc.nextInt());
                    if (s != null) System.out.println(s.getName());
                    else System.out.println("Not Found");
                    break;

                case 4:
                    System.out.print("ID: "); int id = sc.nextInt();
                    System.out.print("Name: "); String n = sc.next();
                    System.out.print("Age: "); int a = sc.nextInt();
                    System.out.print("Course: "); String c = sc.next();
                    dao.update(new Student(id, n, a, c));
                    break;

                case 5:
                    System.out.print("ID: ");
                    dao.delete(sc.nextInt());
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
