package com.zsy.bookshelf.book;

import com.zsy.bookshelf.user.User;
import com.zsy.bookshelf.user.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    public BookService(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.restTemplate = new RestTemplate();
    }

    private User currentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username).orElseThrow();
    }

    public List<Map> searchBooks(String query) {
        if (query == null || query.trim().length() < 3) {
            return List.of();
        }
        String url = "https://openlibrary.org/search.json?q="
                + query +
                "&limit=10&fields=title,author_name,publisher,key";
        Map response = restTemplate.getForObject(url, Map.class);
        return (List<Map>) response.get("docs");
    }

    public boolean saveBook(Book book) {
        User user = currentUser();
        if (bookRepository.existsByTitleAndAuthorAndOwner(book.getTitle(), book.getAuthor(), user)) {
            return false;
        }
        book.setOwner(user);
        bookRepository.save(book);
        return true;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findByOwner(currentUser());
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }
}