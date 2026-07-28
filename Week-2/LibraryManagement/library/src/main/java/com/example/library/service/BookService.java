package com.example.library.service;
import com.example.library.repository.BookRepository;
public class BookService {

    private BookRepository repository;

    public void setRepository(BookRepository repository) {
        this.repository = repository;
    }

    public void displayService() {
        System.out.println("BookService Bean Created");
        repository.displayRepository();
    }
}