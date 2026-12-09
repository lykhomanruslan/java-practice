package main;

public class BookshelfCatalogApp {
    public static void main(String[] args) {
        Author orwell = new Author("George Orwell", "British");

        Book book1 = new Book("1984", "978-0451524935", orwell);
        Book book2 = new Book("Animal Farm", "978-0451526342", orwell);

        Bookshelf shelf = new Bookshelf();

        shelf.addBook(book1);
        shelf.addBook(book2);

        System.out.println("Initial bookshelf contents:");
        System.out.println("Books on the shelf:");
        shelf.displayBooks();

        System.out.println();

        System.out.println("Removing 1984...");
        shelf.removeBook(book1);

        System.out.println();

        System.out.println("Updated bookshelf contents:");
        System.out.println("Books on the shelf:");
        shelf.displayBooks();
    }
}