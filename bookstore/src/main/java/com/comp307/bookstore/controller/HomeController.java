package com.comp307.bookstore.controller;

import com.comp307.bookstore.model.Book;
import com.comp307.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    // 1. List Books (Home Page)
    @GetMapping("/")
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        model.addAttribute("totalBooks", books.size());
        return "book/list";
    }

    // 2. Show Add Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "book/add";
    }

    // 3. Save New Book (With Error Handling)
    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book, BindingResult result, Model model) {
        // Check for format errors (like invalid ISBN regex)
        if (result.hasErrors()) {
            return "book/add";
        }

        try {
            bookService.createBook(book);
        } catch (IllegalArgumentException e) {
            // Check for business errors (like duplicate ISBN)
            result.rejectValue("isbn", "duplicate", e.getMessage());
            return "book/add";
        }

        return "redirect:/";
    }

    // 4. Show Edit Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        model.addAttribute("book", book);
        return "book/edit";
    }

    // 5. Update Existing Book (With Error Handling)
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "book/edit";
        }
        try {
            bookService.updateBook(id, book);
        } catch (IllegalArgumentException e) {
            result.rejectValue("isbn", "duplicate", e.getMessage());
            return "book/edit";
        }
        return "redirect:/";
    }

    // 6. Delete Book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return "redirect:/";
    }
}