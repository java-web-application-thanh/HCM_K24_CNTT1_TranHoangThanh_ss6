package com.ss6.hcmk24cntt1tranhoangthanh.controller;

import com.ss6.hcmk24cntt1tranhoangthanh.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> bookList = Arrays.asList(
            new Book(1, "Java Core", "A", 250000),
            new Book(2, "Spring MVC", "B", 350000),
            new Book(3, "Hibernate", "C", 150000),
            new Book(4, "Docker", "D", 500000)
    );

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookList);
        model.addAttribute("title", "Danh sách sách");
        return "books/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        Book book = bookList.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        model.addAttribute("title", "Chi tiết sách");
        return "books/detail";
    }
}