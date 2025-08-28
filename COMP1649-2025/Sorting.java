public class Sorting {
    // Define the ListNode class
    public static class ListNode {
        Book book;
        ListNode next;
        ListNode(Book book) { this.book = book; }
    }

    // Update the mergeSort method to sort based on a specific field
public static ListNode mergeSort(ListNode head, String field) {
    if (head == null || head.next == null) {
        return head;
    }

    ListNode mid = getMiddle(head);
    ListNode midNext = mid.next;

    mid.next = null;

    ListNode left = mergeSort(head, field);
    ListNode right = mergeSort(midNext, field);

    return merge(left, right, field);
}

    // Define the getMiddle method
    public static ListNode getMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Define the merge method
    public static ListNode merge(ListNode left, ListNode right, String field) {
        ListNode dummy = new ListNode(null);
        ListNode current = dummy;

        while (left != null && right != null) {
            if (compare(left.book, right.book, field) <= 0) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }
            current = current.next;
        }

        if (left != null) {
            current.next = left;
        } else if (right != null) {
            current.next = right;
        }

        return dummy.next;
    }

    // Define the compare method
    public static int compare(Book bookA, Book bookB, String field) {
    if (field.equals("author")) {
        return bookA.getAuthor().compareToIgnoreCase(bookB.getAuthor());
    } else if (field.equals("bookName")) {
        return bookA.getBookName().compareToIgnoreCase(bookB.getBookName());
    } else if (field.equals("bookPages")) {
        try {
            int pagesA = Integer.parseInt(bookA.getBookPages());
            int pagesB = Integer.parseInt(bookB.getBookPages());
            return Integer.compare(pagesA, pagesB);
        } catch (NumberFormatException e) {
            System.out.println("Error: unable to parse book pages as integers.");
            return 0; // or some other default value
        }
    } else if (field.equals("genre")) {
        return bookA.getGenre().compareToIgnoreCase(bookB.getGenre());
    } else if (field.equals("quantity")) {
        return Integer.compare(bookA.getQuantity(), bookB.getQuantity());
    } else {
        throw new UnsupportedOperationException("Unsupported field");
    }
}
}