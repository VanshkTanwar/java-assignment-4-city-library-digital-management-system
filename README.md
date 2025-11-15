# City Library Digital Management System (Java)

## Description
A console-based Java application that manages library records including books, members, and book transactions.  
The system uses File Handling for data storage and the Java Collections Framework for efficient searching, sorting, and management of records.

## Features
- Uses FileReader, FileWriter, BufferedReader, BufferedWriter for file handling.
- Stores book data in `books.txt` and member data in `members.txt`.
- Implements List, Set, Map for managing issued books, categories, books, and members.
- Uses Comparable (sort by title) and Comparator (sort by author/category).
- Supports adding books and members.
- Allows issuing and returning books with proper validation.
- Provides search functionality (title, author, category).
- Loads data from files on startup and saves updates before exit.
- Includes input validation and exception handling.

## How to run
1. Compile the program:
   `javac Book.java Member.java LibraryManager.java Main.java`

2. Run the application:
   `java Main`

## Files Created
- `books.txt` – Stores all book information.
- `members.txt` – Stores all member information.





