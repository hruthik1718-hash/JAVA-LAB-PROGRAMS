class Book
{
    int bookid;
    String title;
    String author;
    int price;

    static int count = 0;

    Book(int id, String t, String a, int p)
    {
        bookid = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display()
    {
        System.out.println("Book ID: " + this.bookid);
        System.out.println("Author: " + this.author);
        System.out.println("Title: " + this.title);
        System.out.println("Price: " + this.price);
    }

    void search(int id)
    {
        if(this.bookid == id)
        {
            System.out.println("Book found");
            display();
        }
        else
        {
            System.out.println("Book not found");
        }
    }

    void search(String t)
    {
        if(this.title.equalsIgnoreCase(t))
        {
            System.out.println("Book found");
            display();
        }
        else
        {
            System.out.println("Book not found");
        }
    }

    Book costlier(Book b)
    {
        if(this.price > b.price)
        {
            return this;
        }
        else
        {
            return b;
        }
    }
}

public class Main
{
    public static void main(String args[])
    {
        Book b1 = new Book(101, "Harry Potter",
                           "JK Rowling", 1000);

        Book b2 = new Book(102, "Jungle Book",
                           "Rudyard Kipling", 800);

        Book b3 = new Book(103, "It",
                           "Stephen King", 700);

        System.out.println("Book 1:");
        b1.display();

        System.out.println("\nBook 2:");
        b2.display();

        System.out.println("\nBook 3:");
        b3.display();

        System.out.println("\nSearch by ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Jungle Book");

        System.out.println("\nCostlier Book:");
        Book b4 = b1.costlier(b2);
        b4.display();

        System.out.println("\nTotal Books Created: " + Book.count);
    }
}
