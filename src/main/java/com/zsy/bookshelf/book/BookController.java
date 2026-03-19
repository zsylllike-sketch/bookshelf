package com.zsy.bookshelf.book;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
public class BookController {
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Search page
    @GetMapping("/search")
    public String searchPage() {
        return "search";
    }

    @GetMapping("/search/results")
    public String searchResults(@RequestParam String q, Model model) {
        List<Map> results = bookService.searchBooks(q);
        model.addAttribute("results", results);
        model.addAttribute("query", q);
        return "search";
    }

    // Save book
    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book, RedirectAttributes
            redirectAttributes) {
        boolean saved = bookService.saveBook(book);
        if (!saved) {
            redirectAttributes.addFlashAttribute("error", "This book is already in your collection.");
            return "redirect:/search";
        }
        return "redirect:/books";
    }


    // My booklist
    @GetMapping("/books")
    public String myBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books";
    }

    // Delete a book
    @PostMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // Edit
    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "edit";
    }
    @PostMapping("/books/edit/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        book.setId(id);
        bookService.saveBook(book);
        return "redirect:/books";
    }

    // Main page redirect
    @GetMapping("/")
    public String home() {
        return "redirect:/search";
    }


}
