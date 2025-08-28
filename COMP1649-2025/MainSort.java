import java.util.Scanner;

public class MainSort {
    private static Scanner scanner;

    public static void main(String[] args) {
        // Create a new Library instance
        Library library = new Library();

        // Print the unsorted library books
        System.out.println("Unsorted Library Books:");
        library.printBookDetails();

        // Ask the user if they want to sort the data
        System.out.println("Do you want to sort the data? (yes/no)");

        // Declare and initialize the response variable
        scanner = new Scanner(System.in);
        String response = scanner.nextLine();

        if (response.equalsIgnoreCase("yes")) {
            System.out.println("What do you want to sort by?");
            System.out.println("1. Author Name");
            System.out.println("2. Book Name");
            System.out.println("3. BookPages");
            System.out.println("4. Genre Name");
            System.out.println("5. Quantity");

            int choice = scanner.nextInt();

            String sortBy = "";
            switch (choice) {
                case 1:
                    sortBy = "author";
                    break;
                case 2:
                    sortBy = "bookName";
                    break;
                case 3:
                    sortBy = "bookPages";
                    break;
                case 4:
                    sortBy = "genre";
                    break;
                case 5:
                    sortBy = "quantity";
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            // Sort the library books using merge sort
            sort(library, sortBy);

            // Print the sorted library books
            System.out.println("Sorted Library Books:");
            library.printBookDetails();
        }

        // Print the books on the LIFO stack
        System.out.println("\nBooks on LIFO stack:");
        library.printBookDetails();

        // Pop a book from the LIFO stack
        Book poppedBook = library.pop();
        System.out.println("\nPopped book: " + poppedBook);

        // Print the remaining books on the LIFO stack
        System.out.println("\nRemaining books on LIFO stack:");
        library.printBookDetails();

        // Create a new OrderQueue instance
        OrderQueue orderQueue = new OrderQueue();

        // Create three sample orders
        Book Orderbook1 = new Book(
                0,
                TestData.bookAuthors[0],
                TestData.bookTitles[0],
                TestData.bookGenres[0],
                String.valueOf(TestData.bookPages[0]),
                TestData.bookQuantities[0]);

        Book Orderbook2 = new Book(
                1,
                TestData.bookAuthors[1],
                TestData.bookTitles[1],
                TestData.bookGenres[1],
                String.valueOf(TestData.bookPages[1]),
                TestData.bookQuantities[1]);

        Book Orderbook3 = new Book(
                2,
                TestData.bookAuthors[2],
                TestData.bookTitles[2],
                TestData.bookGenres[2],
                String.valueOf(TestData.bookPages[2]),
                TestData.bookQuantities[2]);

        Order order1 = new Order(1, TestData.customerNames[0], TestData.customerAddresses[0], Orderbook1, 2);
        Order order2 = new Order(2, TestData.customerNames[1], TestData.customerAddresses[1], Orderbook2, 1);
        Order order3 = new Order(3, TestData.customerNames[2], TestData.customerAddresses[2], Orderbook3, 1);

        // Add orders to the order queue
        orderQueue.addOrder(order1);
        orderQueue.addOrder(order2);
        orderQueue.addOrder(order3);

        // Print the orders in the queue
        System.out.println("\nAll Orders in Queue:");
        orderQueue.printOrders();

        // Demonstrate FIFO behavior using peek()
        System.out.println("\nNext order in queue (using peek()):");
        Order nextOrder = orderQueue.peek();
        System.out.println(nextOrder);

        // Process the orders in the queue (FIFO)
        while (!orderQueue.orders.isEmpty()) {
            Order processed = orderQueue.processOrder();
            System.out.println("\nProcessing order: " + processed);
            System.out.println("Remaining Orders in Queue:");
            orderQueue.printOrders();
        }

        scanner.close();
    }

    public static void sort(Library library, String sortBy) {
        library.sortBooks(sortBy);
    }
}