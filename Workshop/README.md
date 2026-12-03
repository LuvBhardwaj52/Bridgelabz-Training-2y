# Smart Library Management System

**Course:** Data Structures & Algorithms (DSA)  
**Language:** Java  
**Assignment:** Post-Midterm Practical

## Project overview

This console-based Java program demonstrates five data-structure topics through a Smart Library Management System scenario.

## Modules implemented

1. **Singly Linked List:** Removes duplicate book records from a catalog sorted by `bookId`, by changing existing `next` pointers in place.
2. **Recursion:** Searches book titles using a partial keyword, ignores letter case, prints every match, and returns the match count. The search method uses recursion and no loops.
3. **Doubly Linked List:** Maintains browsing history with `head` and `tail` pointers; supports insertion at the end, deletion by book ID, and forward/backward display.
4. **Stack (LIFO):** Implements the return drop-box using a linked list with push, pop, and peek operations.
5. **Queue (FIFO):** Implements the reservation waitlist using a linked list with front/rear pointers, enqueue, dequeue, and display operations.

## Project structure

```text
Smart-Library-Management-System/
├── src/
│   └── Main.java
├── README.md
├── OUTPUT.txt
└── .gitignore
```

## Requirements

- Java JDK 8 or later
- Terminal / Command Prompt, or an IDE such as IntelliJ IDEA, Eclipse, or VS Code with Java support

## How to compile and run

Open a terminal in the project folder and run:

```bash
javac -d out src/Main.java
java -cp out Main
```

If you are using an IDE, open the project folder and run the `main` method in `Main.java`.

## Sample scenario

The program creates six book records, including a duplicate book ID (101). It then:

- Removes the duplicate catalog entry.
- Recursively searches the cleaned catalog for the keyword `data`.
- Adds three books to browsing history and removes book ID 102.
- Pushes three returned books onto the stack, then peeks and pops once.
- Adds three students to the reservation queue and allocates the book to the first student.

The expected console output is in [OUTPUT.txt](OUTPUT.txt).

## Time and space complexity

| Operation | Time complexity | Extra space |
|---|---:|---:|
| Remove duplicates from sorted SLL | O(n) | O(1) |
| Recursive title search | O(n) | O(n) call stack |
| Add browsing history | O(1) | O(1) per insertion |
| Remove browsing history by ID | O(n) | O(1) |
| Display browsing history | O(n) | O(1) |
| Stack push / pop / peek | O(1) | O(1) per pushed node |
| Queue enqueue / dequeue | O(1) | O(1) per enqueued node |
| Display waitlist | O(n) | O(1) |

## Important assumptions

- Task 1 assumes the singly linked list is already sorted by `bookId`, as stated in the assignment.
- Duplicate records are identified by equal `bookId` values.
- The recursive search checks whether the title contains the query, without regard to case.
- The stack and queue are custom linked-list implementations; `java.util.Stack` and `java.util.Queue` are not used.
- This is a DSA demonstration program using the assignment's sample data, not a database-backed library application.

## GitHub upload

1. Create a new repository on GitHub, for example `Smart-Library-Management-System`.
2. Keep it **Public** if you want it visible on your profile, unless your faculty requires a private repository.
3. Upload the project files/folders, or use the Git commands below from this project folder:

```bash
git init
git add .
git commit -m "Add Smart Library Management System DSA project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/Smart-Library-Management-System.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. Do not upload compiled `.class` files or personal credentials.

## Author

Add your name, college, class/section, and roll number here before submission if your faculty requires them.
