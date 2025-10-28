package com.example.library.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "books", indexes = {@Index(columnList = "isbn")})
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    private String author;

    @Column(nullable = false)
    private String isbn;

    public Book() {}
    public Book(String title, String author, String isbn) {
        this.title = title; this.author = author; this.isbn = isbn;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    @Override public boolean equals(Object o){ return o instanceof Book && Objects.equals(id, ((Book)o).id);}
    @Override public int hashCode(){ return Objects.hash(id);}
}