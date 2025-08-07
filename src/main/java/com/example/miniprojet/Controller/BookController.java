package com.example.miniprojet.Controller;

import com.example.miniprojet.Model.Book;
import com.example.miniprojet.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class BookController {

    public BookService bookService;



    @GetMapping("/AllBooks")
    public List<Book> getallbooks(){
        return bookService.getAllBooks();
    }

    @PostMapping("/AddBook")
    public Book AddBook(@RequestBody Book book){
        return bookService.AddBook(book);
    }

    @GetMapping("/book/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookService.getbookByid(id);
    }

    @PutMapping("/Book/{id}")
    public Book updateBook(@RequestBody Book book , @PathVariable long id){
        return bookService.UpdateBook(book , id);
    }
}
