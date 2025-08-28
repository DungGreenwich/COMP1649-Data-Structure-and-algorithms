import java.util.Scanner;

public class MainSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("\nDo you want to search for something? (yes/no)");
            String response = scanner.nextLine();

            if (response.equalsIgnoreCase("yes")) {
                System.out.println("What do you want to search for?");
                System.out.println("1. Book List");
                System.out.println("2. Order List");

                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline left-over

                OrderQueue orderQueue = new OrderQueue();
                orderQueue.addAllOrders();

                switch (choice) {
                    case 1:
                        System.out.println("Enter the book title or author name:");
                        String bookSearch = scanner.nextLine();
                        Library library = new Library();
                        int bookIndex = Searching.linearSearch(library, bookSearch);
                        if (bookIndex != -1) {
                            System.out.println("Book found at index " + bookIndex);
                        } else {
                            System.out.println("Book not found");
                        }
                        break;
                    case 2:
                        System.out.println("Enter the order ID:");
                        int orderId = scanner.nextInt();
                        scanner.nextLine(); // consume newline left-over
                        int[] orderIds = orderQueue.getOrderIds();
                        int orderIndex = Searching.binarySearch(orderIds, orderId);
                        if (orderIndex != -1) {
                            System.out.println("Order found: " + orderId);
                            System.out.println("Order found at index " + orderIndex);
                            Order foundOrder = orderQueue.get(orderIndex); // retrieve the order from the queue
                            System.out.println("Order details: " + foundOrder.toString()); // print the order details
                        } else {
                            System.out.println("Order not found");
                        }
                        break;
                }
            } else if (response.equalsIgnoreCase("no")) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid response. Please enter 'yes' or 'no'.");
            }
        } finally {
            scanner.close();
        }
    }
}