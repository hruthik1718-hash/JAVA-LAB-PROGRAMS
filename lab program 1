import java.util.Scanner;

class Student
{
    int USN;
    String Name;

    Scanner sc = new Scanner(System.in);

    void accept()
    {
        System.out.println("Enter student USN");
        USN = sc.nextInt();

        System.out.println("Enter student Name");
        Name = sc.next();
    }

    void display()
    {
        System.out.println("Student USN " + USN);
        System.out.println("Student Name " + Name);
    }
}

public class Student_Info
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        s1.accept();

        Student s2 = new Student();
        s2.accept();

        Student s3 = new Student();
        s3.accept();

        System.out.println("Display student details");

        s1.display();
        s2.display();
        s3.display();
    }
}
