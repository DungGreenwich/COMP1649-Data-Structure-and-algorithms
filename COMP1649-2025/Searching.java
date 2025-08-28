public class Searching {
    public static int linearSearch(Library library, String searchQuery) {
        Book[] books = library.getBooks();
        for (int i = 0; i < books.length; i++) {
            if (books[i].getBookName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                    books[i].getAuthor().toLowerCase().contains(searchQuery.toLowerCase())) {
                System.out.println("Book found: " + books[i].getBookName() + " by " + books[i].getAuthor());
                return i;
            }
        }
        System.out.println("Book not found");
        return -1;
    }

    public static int binarySearch(int[] orderIds, int orderId) {
        int low = 0, high = orderIds.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (orderIds[mid] == orderId) {
                System.out.println("Order found: " + orderId);
                return mid;
            }

            if (orderIds[mid] < orderId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Order not found");
        return -1;
    }
}