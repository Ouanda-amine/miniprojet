package com.example.miniprojet.Controller;

import com.example.miniprojet.Model.Author;
import com.example.miniprojet.service.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class AuthorController {

    public AuthorService authorService;

    @GetMapping("/AllAuthors")
    public List<Author> getAllAuthors(){
        return authorService.getAllAuthor();
    }

    @GetMapping("/author/{id}")
    public Author getAuthorById(@PathVariable Long id){
        return authorService.getauthorByid(id);
    }

    @PostMapping("/AddAuthor")
    public Author addAuthor(@RequestBody Author author){
        return authorService.AddAuthor(author);
    }

    @PutMapping("/Author/{id}")
    public Author updateAuthor(@RequestBody Author author ,@PathVariable Long id){
        return authorService.UpdateAuthor(author , id);
    }

    @DeleteMapping("/deleteAuthor/{id}")
    public void deleteAuthor(@PathVariable Long id){
        authorService.deleteauthor(id);
    }
}
