package com.niitlab.assessments

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val year: Int,
    var isBorrowed: Boolean = false
)

data class Member(
    val id: Int,
    val name: String
)

class Library {

    private val books = mutableListOf<Book>()
    private val members = mutableListOf<Member>()

    // Add a new book
    fun addBook(book: Book) {
        if (books.any { it.id == book.id }) {
            println("Error: Book ID already exists!")
        } else {
            books.add(book)
            println("Book added successfully!")
        }
    }

    // Register a member
    fun addMember(member: Member) {
        if (members.any { it.id == member.id }) {
            println("Error: Member ID already exists!")
        } else {
            members.add(member)
            println("Member registered successfully!")
        }
    }

    // Borrow a book
    fun borrowBook(bookId: Int, memberId: Int) {
        val book = books.find { it.id == bookId }
        val member = members.find { it.id == memberId }

        if (book == null) {
            println("Error: Book does not exist!")
        } else if (member == null) {
            println("Error: Member does not exist!")
        } else if (book.isBorrowed) {
            println("Sorry, this book is already borrowed.")
        } else {
            book.isBorrowed = true
            println("${book.title} borrowed successfully by ${member.name}.")
        }
    }

    // Return a book
    fun returnBook(bookId: Int) {
        val book = books.find { it.id == bookId }

        if (book == null) {
            println("Error: Book does not exist!")
        } else if (!book.isBorrowed) {
            println("Error: This book was not borrowed.")
        } else {
            book.isBorrowed = false
            println("${book.title} returned successfully!")
        }
    }

    // Display all books
    fun displayBooks() {
        if (books.isEmpty()) {
            println("No books available in the library.")
        } else {
            println("\n--- LIBRARY BOOKS ---")
            for (book in books) {
                println(
                    "ID: ${book.id} | Title: ${book.title} | " +
                            "Author: ${book.author} | Year: ${book.year} | " +
                            "Status: ${if (book.isBorrowed) "Borrowed" else "Available"}"
                )
            }
        }
    }

    // Display library summary
    fun displaySummary() {
        val totalBooks = books.size
        val borrowedBooks = books.count { it.isBorrowed }
        val availableBooks = totalBooks - borrowedBooks

        println("\n--- PORT HARCOURT LIBRARY SUMMARY ---")
        println("Total Books: $totalBooks")
        println("Borrowed Books: $borrowedBooks")
        println("Available Books: $availableBooks")
        println("Registered Members: ${members.size}")
    }
}

// Main program
fun main() {

    val library = Library()

    var choice: Int

    do {
        println("\n===== PORT HARCOURT LIBRARY =====")
        println("1. Add Book")
        println("2. Register Member")
        println("3. Borrow Book")
        println("4. Return Book")
        println("5. Display All Books")
        println("6. Library Summary")
        println("7. Exit")
        print("Enter your choice: ")

        choice = readlnOrNull()?.toIntOrNull() ?: 0

        when (choice) {

            1 -> {
                print("Enter Book ID: ")
                val id = readlnOrNull()?.toIntOrNull()

                print("Enter Book Title: ")
                val title = readlnOrNull()?.trim()

                print("Enter Author: ")
                val author = readlnOrNull()?.trim()

                print("Enter Publication Year: ")
                val year = readlnOrNull()?.toIntOrNull()

                if (id != null && id > 0 &&
                    !title.isNullOrBlank() &&
                    !author.isNullOrBlank() &&
                    year != null && year in 1..2026
                ) {
                    library.addBook(Book(id, title, author, year))
                } else {
                    println("Invalid input! Please enter valid book details.")
                }
            }

            2 -> {
                print("Enter Member ID: ")
                val id = readlnOrNull()?.toIntOrNull()

                print("Enter Member Name: ")
                val name = readlnOrNull()?.trim()

                if (id != null && id > 0 && !name.isNullOrBlank()) {
                    library.addMember(Member(id, name))
                } else {
                    println("Invalid member details!")
                }
            }

            3 -> {
                print("Enter Book ID: ")
                val bookId = readlnOrNull()?.toIntOrNull()

                print("Enter Member ID: ")
                val memberId = readlnOrNull()?.toIntOrNull()

                if (bookId != null && memberId != null) {
                    library.borrowBook(bookId, memberId)
                } else {
                    println("Invalid ID! Enter numbers only.")
                }
            }

            4 -> {
                print("Enter Book ID to return: ")
                val bookId = readlnOrNull()?.toIntOrNull()

                if (bookId != null) {
                    library.returnBook(bookId)
                } else {
                    println("Invalid Book ID!")
                }
            }

            5 -> library.displayBooks()

            6 -> library.displaySummary()

            7 -> println("Thank you for using Port Harcourt Library System!")

            else -> println("Invalid choice! Please select between 1 and 7.")
        }

    } while (choice != 7)
}