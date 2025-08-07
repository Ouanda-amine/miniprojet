package com.example.miniprojet.Repository;

import com.example.miniprojet.Model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepo extends JpaRepository<Author , Long> {
}
