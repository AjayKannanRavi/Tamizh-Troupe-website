package com.example.BackendForTTS.controller;

import com.example.BackendForTTS.model.Contact;
import com.example.BackendForTTS.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactService service;

    @PostMapping("/contact")
    public Contact submitContact(@RequestBody Contact contact) {
        return service.save(contact);
    }

    @GetMapping("/contact")
    public List<Contact> getAllContacts() {
        return service.getAllContacts(); // ✅ uses the autowired 'service' object
    }
}
