public class Main {

    // Book data model
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Singly linked-list node (catalog and stack)
    static class BookNode {
        Book data;
        BookNode next;

        BookNode(Book data) {
            this.data = data;
        }
    }

    // Doubly linked-list node (reading history)
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        HistoryNode(Book data) {
            this.data = data;
        }
    }

    // TASK 1: Remove duplicates from a sorted singly linked list.
    // The existing links are updated; no new list or extra data structure is used.
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    // TASK 2: Recursively search titles (case-insensitive).
    // No loops are used in this method.
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0; // Base case
        }

        int currentMatch = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            currentMatch = 1;
        }

        return currentMatch + searchByTitleRecursive(head.next, query);
    }

    public static void displayCatalog(BookNode head) {
        BookNode current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // TASK 3: Doubly linked-list browsing history.
    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        // O(1): insert at the tail.
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // O(n): search by ID, then unlink the matching node.
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    } else {
                        head = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    } else {
                        tail = current.prev;
                    }

                    return true;
                }

                current = current.next;
            }

            return false;
        }

        public void displayForward() {
            HistoryNode current = head;

            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }

            System.out.println();
        }

        public void displayBackward() {
            HistoryNode current = tail;

            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }

            System.out.println();
        }
    }

    // TASK 4: Stack implemented using a linked list (not java.util.Stack).
    static class ReturnStack {
        private BookNode top;

        // Push: O(1)
        public void returnBook(Book book) {
            BookNode newNode = new BookNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop: O(1)
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book returnedBook = top.data;
            top = top.next;
            return returnedBook;
        }

        // Peek: O(1)
        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }

            return top.data;
        }
    }

    // TASK 5: Queue implemented using a linked list (not java.util.Queue).
    static class ReservationQueue {
        private static class QueueNode {
            String studentName;
            QueueNode next;

            QueueNode(String studentName) {
                this.studentName = studentName;
            }
        }

        private QueueNode front;
        private QueueNode rear;

        // Enqueue: O(1)
        public void joinWaitlist(String studentName) {
            QueueNode newNode = new QueueNode(studentName);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // Dequeue: O(1)
        public String allocateBook() {
            if (front == null) {
                return null;
            }

            String allocatedStudent = front.studentName;
            front = front.next;

            // If the last student was removed, both pointers must be reset.
            if (front == null) {
                rear = null;
            }

            return allocatedStudent;
        }

        public void displayWaitlist() {
            QueueNode current = front;

            if (current == null) {
                System.out.println("Waitlist is empty");
                return;
            }

            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b3 = new Book(102, "Java Basics", "James", 300.0);
        Book b4 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700.0);

        // Build the sorted catalog containing one duplicate record.
        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        // TASK 1
        System.out.println("TASK 1: REMOVE DUPLICATES");
        head = removeDuplicates(head);
        System.out.print("Unique Catalog: ");
        displayCatalog(head);

        // TASK 2
        System.out.println("\nTASK 2: RECURSIVE TITLE SEARCH");
        System.out.println("Recursive Search Results for 'data':");
        int matches = searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches);

        // TASK 3
        System.out.println("\nTASK 3: BROWSING HISTORY");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);
        System.out.println("Removed book ID 102: " + history.removeHistory(102));
        System.out.print("History (Forward): ");
        history.displayForward();
        System.out.print("History (Backward): ");
        history.displayBackward();

        // TASK 4
        System.out.println("\nTASK 4: BOOK RETURN DROP-BOX");
        ReturnStack returnStack = new ReturnStack();
        returnStack.returnBook(b1);
        returnStack.returnBook(b4);
        returnStack.returnBook(b6);
        System.out.println("Top of Drop-Box: " + returnStack.peekTopReturn());
        System.out.println("Processed Return: " + returnStack.processReturn());
        System.out.println("Next Top of Drop-Box: " + returnStack.peekTopReturn());

        // TASK 5
        System.out.println("\nTASK 5: RESERVATION WAITLIST");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        System.out.print("Current Waitlist: ");
        waitlist.displayWaitlist();
    }
}
