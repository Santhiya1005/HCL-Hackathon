package com.day38.auth.repository;

import com.day38.auth.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByOwnerUsername(String ownerUsername);
}
