package com.example.miniprojet.service;

import com.example.miniprojet.Model.Author;
import com.example.miniprojet.Repository.AuthorRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AuthorService {

    private final AuthorRepo authorRepo ;


    public Author AddAuthor(Author author){
        return authorRepo.save(author);
    }

    public List<Author> getAllAuthor(){
        return authorRepo.findAll();
    }

    public Author getauthorByid(Long id){
        return authorRepo.findById(id).get();
    }

    public Author UpdateAuthor(Author author , Long id){
        Author author1 = authorRepo.findById(id).get();

        author1.setName(author.getName());
        author1.setBiography(author.getBiography());

        return authorRepo.save(author1);

    }

    public void deleteauthor(Long id){
        authorRepo.deleteById(id);
    }
}
