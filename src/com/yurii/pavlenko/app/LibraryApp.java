package com.yurii.pavlenko.app;

import com.yurii.pavlenko.library.models.Book;

/**
 * Main application class to demonstrate book record creation.
 */
public class LibraryApp {

    public static void main(String[] args) {
        // Create an instance of the record for the favorite book
        Book favoriteBook = new Book("Effective Java", "Joshua Bloch");

        // Print information using the record's accessor methods
        System.out.println("Title: " + favoriteBook.title());
        System.out.println("Author: " + favoriteBook.author());
    }
}