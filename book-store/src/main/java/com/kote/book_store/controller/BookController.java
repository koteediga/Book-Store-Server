package com.kote.book_store.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kote.book_store.dto.BookDto;
import com.kote.book_store.service.BookService;

@RestController
@RequestMapping("/book-store")
public class BookController {
     
     BookService bookService;

     public BookController(BookService bookService){
        this.bookService=bookService;
     }

     @GetMapping("/welcome")
     public ResponseEntity<String> welcome() {
         return new ResponseEntity<>("Welcome to Book Store Application", HttpStatus.OK);
     }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookDto> getBook(@PathVariable String bookId) {
        BookDto bookDto=bookService.getBook(bookId);
        return new ResponseEntity<>(bookDto, HttpStatus.OK);
    }

    
    @GetMapping("/all")
    public ResponseEntity<List<BookDto>> getAllBooks() {
        List<BookDto> bookDtoList=bookService.getAllBooks();
       
        return new ResponseEntity<>(bookDtoList, HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<BookDto> createBooks(@RequestBody BookDto bookDto) {
        BookDto bookDto1=bookService.createBook(bookDto);
        return new ResponseEntity<>(bookDto1, HttpStatus.OK);
    }

    @PutMapping("/")
    public ResponseEntity<BookDto> updateBook(@RequestBody BookDto bookDto) {
       BookDto bookDto1= bookService.updateBookName(bookDto);
        return new ResponseEntity<>( bookDto1, HttpStatus.OK);
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable String bookId) {
        bookService.deleteBookById(bookId);
        return new ResponseEntity<>("Book Successfully Deleted :" + bookId, HttpStatus.OK);

    }
}