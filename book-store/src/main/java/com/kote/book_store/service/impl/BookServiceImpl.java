package com.kote.book_store.service.impl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kote.book_store.dto.BookDto;
import com.kote.book_store.entity.Book;
import com.kote.book_store.mapper.BookMapper;
import com.kote.book_store.repository.BookRepository;
import com.kote.book_store.service.BookService;

@Service
public class BookServiceImpl implements BookService{
      
    @Autowired
    BookRepository bookRepository;

    public  BookServiceImpl(BookRepository bookRepository){
            this.bookRepository=bookRepository;
        }
    
    @Override
    public BookDto getBook(String bookId){
        Book book = bookRepository.findBookById(bookId);
        BookDto bookDto=BookMapper.toDto(book);
        return bookDto;
    }

    @Override
    public List<BookDto> getAllBooks(){
        List<Book> books=bookRepository.findAll();
        List<BookDto> bookDtos=books.stream().map(BookMapper::toDto).toList();
        return bookDtos;       
    }

    @Override
    public BookDto createBook(BookDto bookDto){
        Book book=bookRepository.insert(BookMapper.toEntity(bookDto));
        return  BookMapper.toDto(book);
    }

    @Override
    public BookDto updateBookName(BookDto bookDto){
        bookRepository.updateBookNameById(bookDto.bookId(),bookDto.name());
        Book book=bookRepository.findBookById(bookDto.bookId());
        return BookMapper.toDto(book);
    }

    @Override
    public void deleteBookById(String bookId){
        bookRepository.deleteBookByBookId(bookId);       
    }
    
}