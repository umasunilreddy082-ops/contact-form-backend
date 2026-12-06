package com.portfolio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactRepository repository;

    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return repository.save(contact);
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }
}