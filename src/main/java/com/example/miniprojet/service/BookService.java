package com.example.miniprojet.service;

import com.example.miniprojet.Model.Author;
import com.example.miniprojet.Model.Book;
import com.example.miniprojet.Repository.AuthorRepo;
import com.example.miniprojet.Repository.BookRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookService {
    private final BookRepo bookRepo;
    private final AuthorRepo authorRepo;

    public Book AddBook(Book book){

        var auth = authorRepo.findById(book.getAuthor().getId()).orElse(null);

        book.setAuthor(auth);

        return bookRepo.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepo.findAll();
    }

    public Book getbookByid(Long id){
        return bookRepo.findById(id).get();
    }

    public Book UpdateBook(Book book , Long id){
        Book book1 = bookRepo.findById(id).get();

        book1.setTitle(book.getTitle());
        book1.setIsbn(book.getIsbn());

        return bookRepo.save(book1);

    }

    public void deleteBook(Long id){
        bookRepo.deleteById(id);
    }
}
