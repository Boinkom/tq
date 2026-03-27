package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@AllArgsConstructor
public class Book {

    private int id;

    private String title;

    private String author;

    private String publisher;

    @Override
    public String toString() {
        return id + ": " + title + " (" + author + ")";
    }
}
