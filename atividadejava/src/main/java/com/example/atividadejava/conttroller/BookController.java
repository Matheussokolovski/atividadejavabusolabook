package com.example.atividadejava.conttroller;

import com.example.atividadejava.model.Book;
import com.example.atividadejava.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;


    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


   @GetMapping
    public List<Book> getAll(){ return bookService.getAll();}

    @PostMapping
    public  Book create(@RequestBody Book book){return bookService.save(book); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
