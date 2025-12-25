package controller;

import model.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * BookController manages book operations using ArrayList
 * @author uSer
 */
public class BookController {
    private static BookController instance;
    private ArrayList<Book> books;
    private int nextId;
    
    private BookController() {
        this.books = new ArrayList<>();
        this.nextId = 1;
    }
    
    /**
     * Get the singleton instance of BookController
     * @return The shared BookController instance
     */
    public static BookController getInstance() {
        if (instance == null) {
            instance = new BookController();
        }
        return instance;
    }
    
    /**
     * Add a new book to the collection
     * @param book The book to add
     * @return true if added successfully, false if duplicate title exists
     */
    public boolean addBook(Book book) {
        // Check for duplicate title
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(book.getTitle())) {
                return false; // Duplicate title found
            }
        }
        book.setId(nextId++);
        books.add(book);
        return true;
    }
    
    /**
     * Get all books
     * @return List of all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books); // Return a copy to prevent external modification
    }
    
    /**
     * Update an existing book
     * @param book The book with updated information
     * @return true if updated successfully, false if book not found
     */
    public boolean updateBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == book.getId()) {
                // Check for duplicate title (excluding current book)
                for (Book b : books) {
                    if (b.getId() != book.getId() && b.getTitle().equalsIgnoreCase(book.getTitle())) {
                        return false; // Duplicate title found
                    }
                }
                books.set(i, book);
                return true;
            }
        }
        return false; // Book not found
    }
    
    /**
     * Delete a book by ID
     * @param id The ID of the book to delete
     * @return true if deleted successfully, false if book not found
     */
    public boolean deleteBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                return true;
            }
        }
        return false; // Book not found
    }
    
    /**
     * Find a book by ID
     * @param id The ID of the book to find
     * @return The book if found, null otherwise
     */
    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}

