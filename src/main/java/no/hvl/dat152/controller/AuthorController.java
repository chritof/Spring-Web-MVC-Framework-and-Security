/**
 * 
 */
package no.hvl.dat152.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import no.hvl.dat152.model.Author;
import no.hvl.dat152.service.AuthorService;

/**
 * 
 */
@Controller
public class AuthorController {

// TODO

    @Autowired
    private AuthorService authorService;

    @GetMapping("/addauthor")
    public String create(){
        return "addauthor";
    }

    @PostMapping("/addauthor")
    public String create(@RequestParam String firstname, @RequestParam String lastname){
        Author author = new Author(firstname, lastname);
        authorService.saveAuthor(author);
        return "redirect:/";
    }
}
