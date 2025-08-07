package com.example.miniprojet.Repository;

import com.example.miniprojet.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book , Long> {
}
