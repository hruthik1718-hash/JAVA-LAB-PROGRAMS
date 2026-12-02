import java.util.Scanner;

class EmailOperations
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student email:");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf("@");

        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if(domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        System.out.println("Lowercase: " + email.toLowerCase());

        System.out.println("Enter registration number:");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Email does not start with the given prefix");

        if(email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        String updated = email.replace("bmsce.ac.in",
                                        "cse.bmsce.ac.in");

        System.out.println("Updated email: " + updated);

        System.out.println("Enter character or sequence to search:");
        String search = sc.nextLine();

        if(email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        String trimmed = email.trim();
        System.out.println("Trimmed email: " + trimmed);

        System.out.println("Enter another email:");
        String email2 = sc.nextLine();

        if(email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Both emails are different");

        sc.close();
    }
}
