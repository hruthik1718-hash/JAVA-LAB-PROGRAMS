import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {

    int USN;
    String Name;
    Integer Marks;
    Result status;

    void accept() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextInt();

        System.out.print("Enter Name: ");
        Name = sc.next();

        System.out.print("Enter Marks: ");
        Marks = sc.nextInt();  // Autoboxing

        if (Marks == -1) {
            status = Result.ABSENT;
        }
        else if (Marks >= 40) {
            status = Result.PASS;
        }
        else {
            status = Result.FAIL;
        }
    }

    void display() {

        int m = Marks;  // Unboxing

        System.out.println("\nUSN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}

public class ExamResult {

    public static void main(String[] args) {

        Student s = new Student();

        s.accept();

        s.display();
    }
}
