import java.util.Scanner;
import java.util.InputMismatchException;

class SeatAlreadyBookedException extends Exception
{
    public SeatAlreadyBookedException(String msg)
    {
        super(msg);
    }
}

class Reservation
{
    private boolean seats[] = new boolean[5];

    public void reserveSeat(int seatNo)
            throws SeatAlreadyBookedException
    {
        if(seatNo < 1 || seatNo > seats.length)
        {
            throw new IllegalArgumentException("Invalid seat number");
        }

        if(seats[seatNo - 1])
        {
            throw new SeatAlreadyBookedException("Seat already booked");
        }

        seats[seatNo - 1] = true;

        System.out.println("Seat booked successfully!");
    }
}

public class RailwaySystem
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Reservation r = new Reservation();

        try
        {
            System.out.println("Enter seat number (1-5):");

            int n = sc.nextInt();

            r.reserveSeat(n);
        }

        catch(SeatAlreadyBookedException e)
        {
            System.out.println(e.getMessage());
        }

        catch(IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }

        catch(InputMismatchException e)
        {
            System.out.println("Incorrect input");
        }

        finally
        {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
