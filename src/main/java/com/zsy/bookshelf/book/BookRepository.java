package com.zsy.bookshelf.book;

import com.zsy.bookshelf.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByOwner(User owner);
    boolean existsByTitleAndAuthorAndOwner(String title, String author, User owner);
}
