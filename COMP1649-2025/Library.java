public class Library {
    private Node head; // top of the stack (linked list)

    public Library() {
        initializeLibrary();
    }

    // Push a book onto the stack
    public void push(Book book) {
        Node newNode = new Node(book);
        newNode.next = head;
        head = newNode;
    }

    // Pop a book from the stack
    public Book pop() {
        if (head == null) {
            System.out.println("Library is empty!");
            return null;
        }
        Book book = head.book;
        head = head.next;
        return book;
    }

    // Peek at the top book
    public Book peek() {
        if (head == null) {
            System.out.println("Library is empty!");
            return null;
        }
        return head.book;
    }

    // Print all books
    public void printBookDetails() {
        Node current = head;
        while (current != null) {
            System.out.println(current.book);
            current = current.next;
        }
    }

    // Get all books
    public Book[] getBooks() {
        // Create an array to store the books
        Book[] books = new Book[size()];
        // Iterate through the linked list and add each book to the array
        Node current = head;
        int i = 0;
        while (current != null) {
            books[i] = current.book;
            current = current.next;
            i++;
        }
        return books;
    }

    // Get the size of the library
    public int size() {
        int size = 0;
        Node current = head;
        while (current != null) {
            size++;
            current = current.next;
        }
        return size;
    }

    // Initialize library with test data
    public void initializeLibrary() {
        for (int i = 0; i < TestData.bookTitles.length; i++) {
            Book book = new Book(
                    i,
                    TestData.bookAuthors[i],
                    TestData.bookTitles[i],
                    TestData.bookGenres[i],
                    String.valueOf(TestData.bookPages[i]), // Convert int to String
                    TestData.bookQuantities[i]);
            push(book);
        }
    }

    // Node class to represent each element in the stack
    public static class Node {
        Book book;
        Node next;

        public Node(Book book) {
            this.book = book;
            this.next = null;
        }
    }

    // Add a new method to convert Library.Node to Sorting.ListNode
    private Sorting.ListNode convertNode(Library.Node node) {
        if (node == null) {
            return null;
        }
        Sorting.ListNode listNode = new Sorting.ListNode(node.book);
        if (node.next != null) {
            listNode.next = convertNode(node.next);
        }
        return listNode;
    }

    // Add a new method to convert Sorting.ListNode to Library.Node
    private Library.Node convertListNode(Sorting.ListNode node) {
        if (node == null) {
            return null;
        }
        Library.Node libraryNode = new Library.Node(node.book);
        if (node.next != null) {
            libraryNode.next = convertListNode(node.next);
        }
        return libraryNode;
    }

    // Sort books based on a specific field
    public void sortBooks(String field) {
        head = convertListNode(Sorting.mergeSort(convertNode(head), field));
    }
}