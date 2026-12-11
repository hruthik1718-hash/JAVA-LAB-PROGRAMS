import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println(usn + " " + name + " " + branch + " " + cgpa);
    }
}

public class Placement {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        // Register students
        Student s1 = new Student("1BM23CS001", "Rahul", "CSE", 8.5);
        Student s2 = new Student("1BM23CS002", "Arun", "ISE", 9.0);

        list.add(s1);
        list.add(s2);

        map.put(s1.usn, s1);
        map.put(s2.usn, s2);

        // Search student by USN
        String key = "1BM23CS001";

        if (map.containsKey(key))
            map.get(key).display();
        else
            System.out.println("Student not found");

        // Remove student
        String removeUSN = "1BM23CS002";

        if (map.containsKey(removeUSN)) {
            map.remove(removeUSN);
            list.removeIf(s -> s.usn.equals(removeUSN));
            System.out.println("Student removed");
        }

        // Display all students using Iterator
        System.out.println("\nRegistered Students:");

        Iterator<Student> it = list.iterator();

        while (it.hasNext()) {
            it.next().display();
        }
    }
}
