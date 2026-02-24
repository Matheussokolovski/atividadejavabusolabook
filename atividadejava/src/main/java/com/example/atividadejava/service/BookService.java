package com.example.atividadejava.service;

import com.example.atividadejava.model.Book;
import com.example.atividadejava.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/// /porteiro
@Service
public class BookService {

    private  final BookRepository BookRepository;
    public BookService(BookRepository BookRepository) {
        this.BookRepository = BookRepository;
    }


    /// LISTA
    public List<Book> getAll(){return  BookRepository.findAll();}
    /// CRIA
    public Book save(Book book) {return  BookRepository.save(book);}
    /// DELETA
    public  void  delete(Long id){
        BookRepository.deleteById(id);}

}
