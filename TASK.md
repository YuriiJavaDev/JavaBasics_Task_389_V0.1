### You've decided to create a simple app to track your books. First, you need to determine how you'll store information about each book.

#### - Create a special record class that will contain the book's title and author.

#### - Then, in the main part of your program, create an instance of this record, for example, for your favorite book, specifying its title and author.

#### - Finally, print all the information about this book to the screen to verify that the record was created correctly.

```java
public class LibraryApp {
    public static void main(String[] args) {
        // Create an instance of the record for your favorite book
        Book favoriteBook = new Book("Effective Java", "Joshua Bloch");

        // Print all the information about the book: title and author
        System.out.println("Title: " + favoriteBook.title());
        System.out.println("Author: " + favoriteBook.author());
    }
}
```
