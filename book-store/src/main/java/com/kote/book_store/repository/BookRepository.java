package com.kote.book_store.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import com.kote.book_store.entity.Book;

public interface BookRepository  extends MongoRepository<Book, String> {
      
    @Query("{bookId:'?0'}")
    Book findBookById(String bookId);

    @Query(value="{'bookId':{$eq:?0}}")
    @Update(pipeline={"{$set:{'name':?1}}"})
    void updateBookNameById(String bookId, String name);

    
    void deleteBookByBookId(String bookId);
}
