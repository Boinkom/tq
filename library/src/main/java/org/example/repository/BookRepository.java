package org.example.repository;


import org.example.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookRepository {

    private final List<Book> books = new ArrayList<>();


    public Book add(int id,String title, String author, String publisher) {
        Book book = new Book(id, title, author, publisher);
        books.add(book);
        return book;
    }

    public Optional<Book> getBooksbyId(long id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }

    public List<Book> allBooks() {
        return new ArrayList<>(books);
    }

    public void deleteBookById(long id) {
        books.removeIf(b -> b.getId() == id);
    }
}
