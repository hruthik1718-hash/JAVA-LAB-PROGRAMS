
import java.util.*;

class BusRoute {
    public static void main(String args[]) {

        LinkedList<String> stops = new LinkedList<>();

        stops.addFirst("Majestic");
        stops.addLast("Vijayanagar");
        stops.addLast("Rajajinagar");
        stops.add(1, "Malleshwaram");

        System.out.println("Bus Route: " + stops);

        stops.remove("Majestic");
        System.out.println("After removing Majestic: " + stops);

        stops.remove(1);
        System.out.println("After removing position 1: " + stops);

        if(stops.contains("Rajajinagar"))
            System.out.println("Rajajinagar found");
        else
            System.out.println("Stop not found");

        System.out.println("Complete Route: " + stops);
    }
}
