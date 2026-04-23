package com.book_store.controller;

import com.book_store.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final List<Book> bookList;

    public BookController() {
        bookList = new ArrayList<>();
        bookList.add(new Book(1,"Lap trinh Java Core","Huy",250000));
        bookList.add(new Book(2,"Spring MVC Co Ban","Tung",320000));
        bookList.add(new Book(3,"Cau truc du lieu va Giai thuat","Kien",150000));
        bookList.add(new Book(4,"Thiet ke he thong System Design","Dinh",450000));
    }

    @GetMapping
    public String showBookList(Model model){
        model.addAttribute("books",bookList);
        return "books/list";
    }

    @GetMapping("/{id}")
    public String showBookDetail(@PathVariable("id") int id, Model model) {
        Book foundBook = bookList.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", foundBook);
        return "books/detail";
    }
}
