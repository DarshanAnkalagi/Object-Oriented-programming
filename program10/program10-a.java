import java.util.LinkedList;

public class BusRouteSystem {
    private LinkedList<String> route = new LinkedList<>();

    // Add stop at the beginning
    public void addAtBeginning(String stop) {
        route.addFirst(stop);
        System.out.println("Added '" + stop + "' at beginning.");
    }

    // Add stop at the end
    public void addAtEnd(String stop) {
        route.addLast(stop);
        System.out.println("Added '" + stop + "' at end.");
    }

    // Add stop at a specified 1-based position
    public void addAtPosition(int pos, String stop) {
        if (pos < 1 || pos > route.size() + 1) {
            System.out.println("Invalid position: " + pos);
            return;
        }
        route.add(pos - 1, stop);
        System.out.println("Added '" + stop + "' at position " + pos + ".");
    }

    // Remove stop by name
    public void removeByName(String stop) {
        if (route.remove(stop)) {
            System.out.println("Removed stop '" + stop + "' by name.");
        } else {
            System.out.println("Bus stop '" + stop + "' not found for removal.");
        }
    }

    // Remove stop by 1-based position
    public void removeByPosition(int pos) {
        if (pos < 1 || pos > route.size()) {
            System.out.println("Invalid position: " + pos);
            return;
        }
        String removed = route.remove(pos - 1);
        System.out.println("Removed stop '" + removed + "' at position " + pos + ".");
    }

    // Search for a bus stop
    public void searchStop(String stop) {
        int index = route.indexOf(stop);
        if (index != -1) {
            System.out.println("Search '" + stop + "': Found at stop #" + (index + 1) + "!");
        } else {
            System.out.println("Search '" + stop + "': Bus stop not found in route.");
        }
    }

    public static void main(String[] args) {
        BusRouteSystem bus = new BusRouteSystem();
        System.out.println("===== BUS ROUTE MANAGEMENT SYSTEM =====");

        bus.route.add("Majestic");
        bus.route.add("KR Market");
        bus.route.add("Lalbagh");
        System.out.println("Initial Route: " + bus.route);

        bus.addAtBeginning("Yeshwanthpur");
        bus.addAtEnd("Banashankari");
        bus.addAtPosition(3, "Basavanagudi");
        System.out.println("Current Route: " + bus.route);

        bus.removeByName("KR Market");
        bus.removeByPosition(4);

        bus.searchStop("Basavanagudi");
        bus.searchStop("Indiranagar");

        System.out.println("Final Route Order: " + bus.route);
    }
}

