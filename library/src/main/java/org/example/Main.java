package org.example;

import org.example.repository.BookRepository;

public class Main {
    public static void main(String[] args) {

        BookRepository repo = new BookRepository();

        repo.add(1, "Clean Code", "Robert C. Martin", "Prentice Hall");
        repo.add(2, "Effective Java", "Joshua Bloch", "Addison-Wesley");
        repo.add(3, "Spring in Action", "Craig Walls", "Manning");

        System.out.println("Все книги: " + repo.allBooks());


        System.out.println("Книга с id=2: " + repo.getBooksbyId(2).orElse(null));

        repo.deleteBookById(3);
        System.out.println("После удаления: " + repo.allBooks());
    }
}